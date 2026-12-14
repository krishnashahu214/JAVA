package BackTracking;

import java.util.ArrayList;

public class RatInAMaze {

    static int CountOfWays (int sr, int sc, int er, int ec) {
        if (sr > er || sc > ec) return 0;
        if (sr == er && sc == ec) return 1;
        int downWays = CountOfWays(sr+1, sc, er, ec);
        int rightWays = CountOfWays(sr, sc+1, er, ec);
        int totalWays = downWays + rightWays;
        return totalWays;
    } // Going only in 2 direction is allowed (right, down)

    static void printWays2 (int sr, int sc, int er, int ec, String s){
        if (sr == er && sc == ec) {
            System.out.println(s);
            return;
        }
        if (sr > er || sc > ec) return;

        // Going down
        printWays2(sr+1, sc, er, ec, s+"D");
        // Going right
        printWays2(sr, sc+1, er, ec, s+"R");
    } // Going only in 2 direction is allowed (right, down)

    static int CountOfWays4 (int sr, int sc, int er, int ec, boolean isValid[][]){
        if (sr == er && sc == ec) {
            return 1;
        }
        if (sr > er || sc > ec || sr < 0 || sc < 0) return 0;
        if (isValid[sr][sc] == true) return 0;

        isValid[sr][sc] = true;

        // Going down
        int down = CountOfWays4(sr+1, sc, er, ec, isValid);
        // Going right
        int right = CountOfWays4(sr, sc+1, er, ec, isValid);
        // Going up
        int up = CountOfWays4(sr-1, sc, er, ec, isValid);
        // Going left
        int left = CountOfWays4(sr, sc-1, er, ec, isValid);

        isValid[sr][sc] = false;

        return down + right + up + left;
    }

    static void printWays4 (int sr, int sc, int er, int ec, String s, boolean isValid[][]){
        if (sr == er && sc == ec) {
            System.out.println(s);
            return;
        }
        if (sr > er || sc > ec || sc < 0 || sr < 0) return;
        if (isValid[sr][sc] == true) return;;

        isValid[sr][sc] = true;

        // Going down
        printWays4(sr+1, sc, er, ec, s+"D", isValid);
        // Going right
        printWays4(sr, sc+1, er, ec, s+"R", isValid);
        // Going up
        printWays4(sr-1, sc, er, ec, s+"U", isValid);
        // Going left
        printWays4(sr, sc-1, er, ec, s+"L", isValid);

        isValid[sr][sc] = false; // Without of this output will be "DDRR, DDRURD" because all the indexes of the array will be marked true

    } // Going in all direction is allowed (right, down, left, up)


    static void solveMaze(int sr, int sc, int er, int ec, String s, int[][] maze, ArrayList<String> ans, boolean isValid[][]) {

        if (sr == er && sc == ec) {
            ans.add(s);
            return;
        }
        if (sr > er || sc > ec || sr < 0 || sc < 0) return;
        if (maze[sr][sc] == 0 || isValid[sr][sc] == true) return;

        isValid[sr][sc] = true;

        solveMaze(sr+1, sc, er, ec, s+"D", maze, ans, isValid);
        solveMaze(sr, sc-1, er, ec, s+"L", maze, ans, isValid);
        solveMaze(sr, sc+1, er, ec, s+"R", maze, ans, isValid);
        solveMaze(sr-1, sc, er, ec, s+"U", maze, ans, isValid);
        isValid[sr][sc] = false;

    }

    static ArrayList<String> ratInMaze(int[][] maze) {
        // code here
        int n = maze.length;
        int m = maze[0].length;
        boolean isValid[][] = new boolean [n][m];
        ArrayList<String> ans = new ArrayList<>();
        solveMaze (0,0,n-1,m-1,"", maze, ans, isValid);
        return ans;
    } // GFG Rat in a Maze

    static void solveMazeApp2(int sr, int sc, int er, int ec, String s, int[][] maze, ArrayList<String> ans) {

        if (sr == er && sc == ec) {
            ans.add(s);
            return;
        }
        if (sr > er || sc > ec || sr < 0 || sc < 0) return;
        if (maze[sr][sc] == 0 || maze[sr][sc] == -1) return;

        maze[sr][sc] = -1;

        solveMazeApp2(sr+1, sc, er, ec, s+"D", maze, ans);
        solveMazeApp2(sr, sc-1, er, ec, s+"L", maze, ans);
        solveMazeApp2(sr, sc+1, er, ec, s+"R", maze, ans);
        solveMazeApp2(sr-1, sc, er, ec, s+"U", maze, ans);
        maze[sr][sc] = 1;

    }

    static ArrayList<String> ratInMazeApp2(int[][] maze) {
        // code here
        int n = maze.length;
        int m = maze[0].length;
        ArrayList<String> ans = new ArrayList<>();
        solveMazeApp2(0,0,n-1,m-1,"", maze, ans);
        return ans;
    } // GFG Rat in a Maze optimal approach


    static void main(String[] args) {
        int columns = 3;
        int rows = 3;
//        int ans = CountOfWays(0,0,rows-1,columns-1);
//        System.out.println(ans); // 6

//        printWays2(0, 0,rows-1, columns-1, ""); // DDRR, DRDR, DRRD, RDDR, RDRD, RRDD

//        boolean isValid[][] = new boolean[rows][columns];
//        printWays4(0,0,rows-1,columns-1,"", isValid); // DDRR, DDRURD, DDRUURDD, DRDR, DRRD, DRURDD, RDDR, RDRD, RDLDRR, RRDD, RRDLDR, RRDLLDRR,

//        int ans2 = CountOfWays4(0, 0, rows-1, columns-1, isValid);
//        System.out.println(ans2); // 12

        int maze[][] = {
                {1, 1, 0, 0, 1},
                {1, 1, 1, 1, 0},
                {1, 1, 1, 0, 1},
                {0, 0, 1, 0, 0},
                {1, 1, 1, 1, 1}
        };
        ArrayList<String> ans3 = ratInMaze(maze);
        System.out.println(ans3); // [DDRRDDRR, DDRURDDDRR, DRDRDDRR, DRRDDDRR, RDDRDDRR, RDLDRRDDRR, RDRDDDRR]

        ArrayList<String> ans4 = ratInMazeApp2(maze); // We are saving O(n^2) space complexity by eliminating is valid[][] 2D array
        System.out.println(ans4); // [DDRRDDRR, DDRURDDDRR, DRDRDDRR, DRRDDDRR, RDDRDDRR, RDLDRRDDRR, RDRDDDRR]
    }
}
