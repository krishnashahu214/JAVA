package TWODarray;

import java.util.Scanner;

public class Transposematrix {

    static void printArray(int arr[][]){
        for (int i = 0; i< arr.length;i++){
            for (int j = 0; j< arr[i].length;j++){
                System.out.print(" "+arr[i][j]);
            }
            System.out.println();
        }
    }

    static int[][] transpose(int arr[][]){
        int n = arr.length;    // no. of rows
        int m = arr[0].length; // no. of columns
        int ans[][] = new int[m][n];

        for (int i = 0; i < m; i++){
            for (int j = 0; j < n; j++){
                ans[i][j] = arr[j][i];
            }
        }
//        printArray(ans);
        return ans;
    }

    static void inplacetranspose(int arr[][]){
        for (int i = 0; i < arr.length; i++){
            for (int j = i; j < arr.length; j++){
                int temp = arr[j][i];
                arr[j][i] = arr[i][j];
                arr[i][j] = temp;
            }
        }
        printArray(arr);
    }

    static void MatrixRotation(int arr[][]){ // my solution
        int ans[][] = transpose(arr);
        int n = ans.length;

        for(int i = 0; i < n; i++) {
            int left = 0;
            int right = ans[0].length - 1;
            while (left < right) {
                int temp = ans[i][left];
                ans[i][left] = ans[i][right];
                ans[i][right] = temp;
                left++;
                right--;
            }
        }
        printArray(ans);
    }



    static void ReversArray(int arr[]){
        int i = 0, j = arr.length - 1;

        while (i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    static void MatricRoatation2(int arr[][]){ // mam solution
        inplacetranspose(arr);
        for (int i = 0; i < arr.length; i++){
            ReversArray(arr[i]);
        }
        printArray(arr);
    }

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows ");
        int r1 = sc.nextInt();
        System.out.println("Enter the number of columns ");
        int c1 = sc.nextInt();

        int arr[][] = new int[r1][c1];
        for (int i = 0; i < r1; i++){
            System.out.println("Enter values for row : "+i);
            for (int j = 0; j < c1; j++){
                arr[i][j] = sc.nextInt();
            }
        }

//        transpose(arr); // by creating a different array for answer.

//        inplacetranspose(arr); // by making changes on the same array.

//        MatrixRotation(arr); // my solution for rotating an array.

        MatricRoatation2(arr); // mam's solution for rotating an array.
    }
}
