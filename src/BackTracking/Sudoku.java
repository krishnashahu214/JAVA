package BackTracking;

public class Sudoku {
    // Both approaches are same just little bit of change in code
    // T.C. = 1ms Beats 99.92%
    // S.C. = 46.39MB Beats 70.89%
    static boolean checkSir (char[][] board, int row, int col, char num) {
        int n = board.length;
        // checking through column
        for (int i = 0; i < n; i++) {
            if (board[i][col] == num) return false;
        }
        // checking through row
        for (int j = 0; j < n; j++) {
            if (board[row][j] == num) return false;
        }
        // checking through the smaller matrix of 3x3
        int cr = row/3;
        int cc = col/3;
        cr *= 3;
        cc *= 3;
        int er = cr+3;
        int ec = cc+3;
        for (int i = cr; i < er; i++) {
            for (int j = cc; j < ec; j++) {
                if (board[i][j] == num) return false;
            }
        }
        return true;
    }

    public boolean isValidSudokuSir(char[][] board) {
        int n = board.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] != '.') {
                    char num = board[i][j];
                    board[i][j] = '.';
                    if (checkSir(board, i, j, num)==false) return false;
                    board[i][j] = num;
                }
            }
        }
        return true;
    }

    // T.C. = 1ms Beats 99.92%
    // S.C. = 46.15MB Beats 93.27%
    static boolean check (char[][] board, int row, int col) {
        int n = board.length;
        // checking through column
        for (int i = 0; i < n; i++) {
            if (i == row) continue;
            if (board[i][col] == board[row][col]) return false;
        }
        // checking through row
        for (int j = 0; j < n; j++) {
            if (j == col) continue;
            if (board[row][j] == board[row][col]) return false;
        }
        // checking through the smaller matrix of 3x3
        int cr = row/3; // starting row of current small matrix of size 3*3
        int cc = col/3; // starting column of current small matrix of size 3*3
        cr *= 3;
        cc *= 3;
        int er = cr+3; // ending row of current small matrix of size 3*3
        int ec = cc+3; // ending column of current small matrix of size 3*3
        for (int i = cr; i < er; i++) {
            for (int j = cc; j < ec; j++) {
                if (i == row && j == col) continue;
                if (board[i][j] == board[row][col]) return false;
            }
        }
        return true;
    } // checks if the current index contains valid number

    public boolean isValidSudoku(char[][] board) {
        int n = board.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] != '.') {
                    if (check(board, i, j)==false) return false;
                }
            }
        }
        return true;
    } // LeetCode question no. 36. Valid Sudoku




    // T.C. = 209ms Beats 72.96%
    // S.C. = 42.65MB Beats 87.69%
    static int check = 0;

    static void solveSir (char[][] board, int row, int col) {
        int n = board.length;
        if (row == 9) {
            check = 1;
            return;
        }
        else if (board[row][col] != '.') {
            if (col!=8) solveSir(board, row, col+1);
            else solveSir(board, row+1, 0);
            return;
        }
        else {
            for (char i = '1'; i <= '9'; i++) {
                if (checkSir(board, row, col, i)) {
                    board[row][col] = i;
                    if (col !=8) solveSir(board, row, col+1);
                    else solveSir(board, row+1, 0);
                    if (check == 1) return;
                    board[row][col] = '.';
                }
            }
        }
    }

    public void solveSudokuSir(char[][] board) {
        solveSir (board, 0, 0);
        check = 0;
    }


    // T.C. = 690ms Beats 5.27%
    // S.C. = 42.64MB Beats 87.69%
    static char ans[][] = new char [9][9];

    static void solve (char[][] board, int row, int col) {
        int n = board.length;
        if (col >= n) {
            solve(board, row+1, 0);
            return;
        }
        if (row >= n) {
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    ans[i][j] = board[i][j];
                }
            }
            return;
        }
        if (board[row][col] != '.') {
            solve(board, row, col+1);
            return;
        }
        else if (board[row][col] == '.') {
            for (int i = 1; i < 10; i++) {
                int sum = i+48;
                char num = (char)sum;
                if (checkSir(board, row, col, num)) {
                    board[row][col] = num;
                    solve(board, row, col+1);
                    board[row][col] = '.';
                }
            }
        }

    }

    public void solveSudoku(char[][] board) {
        solve (board, 0, 0);
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                board[i][j] = ans[i][j];
            }
        }
    }


    static void main(String[] args) {

    }
}
