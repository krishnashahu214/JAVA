package BackTracking;

public class CheckKnightTourConfiguration {

    // T.C. = 1ms Beats 95.88%
    // S.C. = 46.20MB Beats 71.04%
    static boolean solve (int[][] grid, int search, int cr, int cc){
        int n = grid.length;
        if (cr < 0 || cr > grid.length-1 || cc < 0 || cc > grid.length-1) return false;
        if (grid[cr][cc] != search) return false;
        if (grid[cr][cc] ==(n*n)-1) return true;

        boolean rd = solve (grid, search+1, cr+1, cc+2);
        boolean ru = solve (grid, search+1, cr-1, cc+2);

        boolean ur = solve (grid, search+1, cr-2, cc+1);
        boolean ul = solve (grid, search+1, cr-2, cc-1);

        boolean lu = solve (grid, search+1, cr-1, cc-2);
        boolean ld = solve (grid, search+1, cr+1, cc-2);

        boolean dr = solve (grid, search+1, cr+2, cc+1);
        boolean dl = solve (grid, search+1, cr+2, cc-1);

        if (rd == true || ru == true || ur == true || ul == true || lu == true || ld == true || dr == true || dl == true) return true;
        return false;
    }

    public boolean checkValidGrid(int[][] grid) {
        return solve(grid, 0, 0, 0);
    } // LeetCode question no. 2596. Check Knight Tour Configuration


    // T.C. = 1ms Beats 95.88%
    // S.C. = 46.54MB Beats 12.63%
    static boolean solveSir (int[][] grid, int row, int col, int search) {
        int n = grid.length;
        int i, j;

        if (grid[row][col] == n*n-1) return true;

        // go up right
        i = row - 2;
        j = col + 1;
        if (i >= 0 && j < n && grid[i][j] == search+1) return solveSir (grid, i, j, search+1);

        // go up left
        i = row - 2;
        j = col - 1;
        if (i >= 0 && j >= 0 && grid[i][j] == search+1) return solveSir (grid, i, j, search+1);


        // go right down
        i = row + 1;
        j = col + 2;
        if (i < n && j < n && grid[i][j] == search+1) return solveSir (grid, i, j, search+1);

        // go right up
        i = row - 1;
        j = col + 2;
        if (i >= 0 && j < n && grid[i][j] == search+1) return solveSir (grid, i, j, search+1);


        // go down right
        i = row + 2;
        j = col + 1;
        if (i < n && j < n && grid[i][j] == search+1) return solveSir (grid, i, j, search+1);

        // go down left
        i = row + 2;
        j = col - 1;
        if (i < n && j >= 0 && grid[i][j] == search+1) return solveSir (grid, i, j, search+1);


        // go left down
        i = row + 1;
        j = col - 2;
        if (i < n && j >= 0 && grid[i][j] == search+1) return solveSir (grid, i, j, search+1);

        // go left up
        i = row - 1;
        j = col - 2;
        if (i >= 0 && j >= 0 && grid[i][j] == search+1) return solveSir (grid, i, j, search+1);

        return false;

    }

    public boolean checkValidGridSir(int[][] grid) {
        if (grid[0][0] != 0) return false;
        return solveSir(grid, 0, 0, 0);
    } // LeetCode question no. 2596. Check Knight Tour Configuration


    static int maxKnights = 0;

    static boolean check (boolean board [][], int row, int col) {
        int n = board.length;
        int m = board[0].length;
        int i, j;

        // go up right
        i = row - 2;
        j = col + 1;
        if (i >= 0 && j < m && board[i][j]) return false;

        // go up left
        i = row - 2;
        j = col - 1;
        if (i >= 0 && j >= 0 && board[i][j]) return false;


        // go right down
        i = row + 1;
        j = col + 2;
        if (i < n && j < m && board[i][j]) return false;

        // go right up
        i = row - 1;
        j = col + 2;
        if (i >= 0 && j < m && board[i][j]) return false;

        // go down right
        i = row + 2;
        j = col + 1;
        if (i < n && j < m && board[i][j]) return false;

        // go down left
        i = row + 2;
        j = col - 1;
        if (i < n && j >= 0 && board[i][j]) return false;


        // go left down
        i = row + 1;
        j = col - 2;
        if (i < n && j >= 0 && board[i][j]) return false;

        // go left up
        i = row - 1;
        j = col - 2;
        if (i >= 0 && j >= 0 && board[i][j]) return false;

        return true;
    }

    static void findCount (boolean board [][], int row, int col, int count) {
        int n = board.length;
        if (row >= n) {
            maxKnights = Math.max(count, maxKnights);
            return;
        }
        if (col >= n) {
            findCount(board, row+1, 0, count);
            return;
        }

        if (check(board, row, col)) {
            board[row][col] = true;
            findCount(board, row, col+1, count+1);
            board[row][col] = false;
        }
        findCount(board, row, col+1, count);
    }

    static void findCountSir (boolean board [][], int row, int col, int count) {
        int n = board.length;

        if (row == n) {
            for (var i : board) {
                for (var j : i) {
                    if (j) System.out.print('K');
                    else System.out.print('X');
                }
                System.out.println();
            }
            System.out.println();
            maxKnights =  Math.max(maxKnights, count);
            return;
        }
        else if (check(board, row, col)) {
            board[row][col] = true;
            if (col < n-1) findCountSir(board, row, col+1, count+1);
            else findCountSir(board, row+1, 0, count+1);
            board[row][col] = false;
        }
        if (col < n-1) findCountSir(board, row, col+1, count);
        else findCountSir(board, row+1, 0, count);
    }

    static int noOfKnightsThatCanBePlaced (int n){
        maxKnights = 0;
        boolean board [][] = new boolean[n][n];
//        findCount (board, 0, 0, 0);
        findCountSir (board, 0, 0, 0);
        return maxKnights;
    } // It finds the max number of knights that can be placed in a chessboard of size n*n


    static int getMaxKnights (int n) {
        if (n == 1 || n == 0 || n == 2) return n;
        if (n == 3) return 5;
        int count = n * n;
        count = count/2;
        return count;
    } // best approach to find max no. of knights in the chessboard of n size


    static int number = -1;
    static boolean ans = false;

    static void placeKnight (boolean board [][], int row, int col, int count) {
        int n = board.length;;
        int m = board[0].length;
        if (row == n) {
            if (count == number) {
                for (var i : board) {
                    for (var j : i) {
                        if (j) System.out.print('K');
                        else System.out.print('X');
                    }
                    System.out.println();
                }
                System.out.println();
                ans = true;
            }
            return;
        } else if (check(board, row, col)) {
            board[row][col] = true;
            if (col < m-1) placeKnight(board, row, col+1, count+1);
            else placeKnight(board, row+1, 0, count+1);
            board[row][col] = false;
        }
        if (col < m-1) placeKnight(board, row, col+1, count);
        else placeKnight(board, row+1, 0, count);
    }

    static boolean placeKKnights (int n, int m, int k) {
        ans = false;
        number = k;
        boolean board [][] = new boolean[n][m];
        placeKnight(board, 0, 0, 0);
        return ans;
    } // place k knights in the board of size n*m

    static void main(String[] args) {
//        int grid [][]= {
//                {0,3,6},
//                {5,8,1},
//                {2,7,4}
//        };
//
//        CheckKnightTourConfiguration obj1 = new CheckKnightTourConfiguration();
//        boolean ans = obj1.checkValidGrid(grid);
//        System.out.println(ans); // false
//
//        int grid2[][] = {
//                {0,11,16,5,20},
//                {17,4,19,10,15},
//                {12,1,8,21,6},
//                {3,18,23,14,9},
//                {24,13,2,7,22}
//        };
//        CheckKnightTourConfiguration obj2 = new CheckKnightTourConfiguration();
//        boolean ansSir = obj2.checkValidGridSir(grid2);
//        System.out.println(ansSir); // true
//
//        int ans3 = noOfKnightsThatCanBePlaced(3);
//        System.out.println(ans3); // 8
//
//        int ans4 = getMaxKnights(4);
//        System.out.println(ans4); // 8

        boolean ans5 = placeKKnights(2,3,4);
        System.out.println(ans5);
    }


}
