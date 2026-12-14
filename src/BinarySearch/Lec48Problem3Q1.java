package BinarySearch;

public class Lec48Problem3Q1 {

    static boolean isDivPossible(int chocBoxes[], int m, int maxNoOfChoc){
        int n = chocBoxes.length;
        int choc = 0;
        int noOfStudents = 1;

        for (int i = 0; i < n; i++){
            if (chocBoxes[i] > maxNoOfChoc) return false; // {5, 6, 2, 3, 4};
            if (choc + chocBoxes[i] <= maxNoOfChoc){
                choc += chocBoxes[i];
            }
            else {
                noOfStudents++;
                choc = chocBoxes[i];
            }
        }
        return noOfStudents <= m;
        // if (noOfStudents > m) return false;
        //        return true;
    }

    static int problem1(int chocBoxes[], int m){
        if (m > chocBoxes.length) return -1;
        int st = 1, mid, end = (int) 1e9; // 1e9 stands for 1000000000
        int ans = 0;

        while (st <= end){
            mid = st + (end-st)/2;
            if (isDivPossible(chocBoxes, m, mid)){
                ans = mid;
                end = mid - 1;
            }
            else {
                st = mid + 1;
            }
        }
        return ans;
    }

    static void main(String[] args) {
        int arr[] = {5, 3, 1, 4, 2};
        int m = 3; // 'm' is the number of students in which the chocolate is to be distributed.
        int ans = problem1(arr, m);
        /*
        There are n number of boxes which contains 'x' no. of chocolates, we have to
        find the minimum of maxima chocolates that each student can have. More detailed question
        leetCode
        */
        System.out.println(ans); // 6

        int arr2[][][][] = new int[8][8][8][9];

    }
}
