package BackTracking;

import java.util.ArrayList;
import java.util.List;

public class nQueens {

    static boolean check (char chessBoard [][], int row, int col) {
        int n = chessBoard.length;
        int def_row = row;
        int def_col = col;

        // check column -> north + south
        for (int i = 0; i < n; i++) {
            if (chessBoard[i][col] == 'Q') return false;
        }

        // check row -> east + west
        for (int j = 0; j < n; j++) {
            if (chessBoard[row][j] == 'Q') return false;
        }

        // check north-east
        while (row >= 0 && col < n) {
            if (chessBoard[row][col] == 'Q') return false;
            row--;
            col++;
        }
        row = def_row;
        col = def_col;

        // check south-east
        while (row < n && col < n) {
            if (chessBoard[row][col] == 'Q') return false;
            row++;
            col++;
        }
        row = def_row;
        col = def_col;

        // check south-west
        while (row < n && col >= 0) {
            if (chessBoard[row][col] == 'Q') return false;
            row++;
            col--;
        }
        row = def_row;
        col = def_col;

        // check north-west
        while (row >= 0 && col >= 0) {
            if (chessBoard[row][col] == 'Q') return false;
            row--;
            col--;
        }

        return true;
    }

    static void solve (char chessBoard [][], int i) {
        int n = chessBoard.length;
        if (i >= n) { // base case
            for (int x = 0; x < n; x++) {
                for (int j = 0; j < n; j++) {
                    System.out.print(chessBoard[x][j]);
                }
                System.out.print(", ");
            }
            System.out.println();
        }

        for (int j = 0; j < chessBoard[0].length; j++) { // work and call
            if (check(chessBoard, i, j)) {
                chessBoard[i][j] = 'Q';
                solve(chessBoard, i+1); // recursion
                chessBoard[i][j] = 'X'; // backtracking
            }
        }
    }

    static void nQueens(int n) {
        char chessBoard [][] = new char[n][n];

        for (int i= 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                chessBoard[i][j] = 'X';
            }
        }

        solve(chessBoard, 0);
    }


    // LeetCode question no. 51. N-Queens
    static boolean check2(char board[][], int row, int col) {
        int n = board.length;
        int def_row = row;
        int def_col = col;

        for (int i = 0; i < n; i++) {
            if (board[i][col] == 'Q') return false;
        }

        for (int j = 0; j < n; j++) {
            if (board[row][j] == 'Q') return false;
        }

        while (row >= 0 && col >= 0) {
            if (board[row][col] == 'Q') return false;
            row--;
            col--;
        }
        row = def_row;
        col = def_col;

        while (row >= 0 && col < n) {
            if (board[row][col] == 'Q') return false;
            row--;
            col++;
        }
        row = def_row;
        col = def_col;

        while (row < n && col < n) {
            if (board[row][col] == 'Q') return false;
            row++;
            col++;
        }
        row = def_row;
        col = def_col;

        while (row < n && col >= 0) {
            if (board[row][col] == 'Q') return false;
            row++;
            col--;
        }

        return true;
    }

    static void solve(char board[][], int i, List<List<String>> ans) {
        int n = board.length;
        if (i >= n) { // base case
            // Copy 2d char array into list of string
            List<String> temp = new ArrayList<>();
            for (int y = 0; y < n; y++) {
                String st = "";
                for (int z = 0; z < n; z++) {
                    st += board[y][z];
                }
                temp.add(st);
            }
            ans.add(temp);
            return;
        }

        for (int j = 0; j < board[0].length; j++) { // work and call
            if (check2(board, i, j)) {
                board[i][j] = 'Q';
                solve(board, i+1, ans); // recursion
                board[i][j] = '.'; // backtracking
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char board[][] = new char[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }

        solve(board, 0, ans);
        return ans;
    }


    // LeetCode question no. 52. N-Queens II
    public int totalNQueens(int n) {
        int count[] = new int [1];
        char board[][] = new char[n][n];
        solve(board, 0, count);
        return count[0];
    }

    static boolean check3(char board[][], int row, int col) {
        int n = board.length;
        int def_row = row;
        int def_col = col;

        for (int i = 0; i < n; i++) {
            if (board[i][col] == 'Q') return false;
        }

        for (int j = 0; j < n; j++) {
            if (board[row][j] == 'Q') return false;
        }

        while (row >= 0 && col >= 0) {
            if (board[row][col] == 'Q') return false;
            row--;
            col--;
        }
        row = def_row;
        col = def_col;

        while (row >= 0 && col < n) {
            if (board[row][col] == 'Q') return false;
            row--;
            col++;
        }
        row = def_row;
        col = def_col;

        while (row < n && col < n) {
            if (board[row][col] == 'Q') return false;
            row++;
            col++;
        }
        row = def_row;
        col = def_col;

        while (row < n && col >= 0) {
            if (board[row][col] == 'Q') return false;
            row++;
            col--;
        }

        return true;
    }

    static void solve(char board[][], int i, int count[]) {
        if (i >= board.length) { // base case
            count[0]++;
            return;
        }

        for (int j = 0; j < board[0].length; j++) {
            if (check3(board, i, j)) {
                board[i][j] = 'Q';
                solve(board, i+1, count);
                board[i][j] = ' ';
            }
        }
    }

    static void main(String[] args) {
        int n = 4;
        nQueens(n); // XQXX, XXXQ, QXXX, XXQX,     // XXQX, QXXX, XXXQ, XQXX,

        nQueens obj1 = new nQueens();
        List<List<String>> ans = obj1.solveNQueens(n);
        System.out.println(ans); // [[.Q.., ...Q, Q..., ..Q.], [..Q., Q..., ...Q, .Q..]]

        int count = obj1.totalNQueens(n);
        System.out.println(count); // 2
    }
}
