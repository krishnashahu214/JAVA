package TWODarray;

import java.util.Scanner;

public class matrixmultiplication {
    static void printArray(int arr[][]){
        for (int i = 0; i< arr.length;i++){
            for (int j = 0; j< arr[i].length;j++){
                System.out.print(" "+arr[i][j]);
            }
            System.out.println();
        }
    }

    static void multiply(int arr1[][], int arr2[][]){
        int row1 = arr1.length;
        int column1 = arr1[0].length;
        int row2 = arr2.length;
        int column2 = arr2[0].length;

        if (column1 != row2){
            System.out.println("Wrong Inputs");
            return;
        }

        int ans[][] = new int[row1][column2];
        int mul = 0;
        for (int i = 0; i < row1; i++){
            for (int j = 0; j < column2; j++){
                for (int k = 0; k < column1; k++){
                    // ith row of arr1 * jth column of arr2
                    mul = arr1[i][k] * arr2[k][j];
                    ans[i][j] += mul;
                }
            }
        }
        printArray(ans);
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows for  matrix 1 ");
        int r1 = sc.nextInt();
        System.out.println("Enter the number of columns for  matrix 1 ");
        int c1 = sc.nextInt();

        int arr[][] = new int[r1][c1];
        for (int i = 0; i < r1; i++){
            System.out.println("Enter values for row : "+i);
            for (int j = 0; j < c1; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter the number of rows for  matrix 2 ");
        int r2 = sc.nextInt();
        System.out.println("Enter the number of columns for  matrix 2 ");
        int c2 = sc.nextInt();

        int arr2[][] = new int[r2][c2];
        for (int i = 0; i < r2; i++){
            System.out.println("Enter values for row : "+i);
            for (int j = 0; j < c2; j++){
                arr2[i][j] = sc.nextInt();
            }
        }
        System.out.println("Matrix 1");
        printArray(arr);
        System.out.println("Matrix 2");
        printArray(arr2);
        System.out.println("Ans Matrix");

        multiply(arr,arr2);

    }
}
