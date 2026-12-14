package TWODarray;

import java.util.*;

public class spiralmatrix {

    static void printArray(int arr[][]){
        for (int i = 0; i< arr.length;i++){
            for (int j = 0; j< arr[i].length;j++){
                System.out.print(" "+arr[i][j]);
            }
            System.out.println();
        }
    }

    static void spiral(int arr[][]){
        int n = arr.length; // row length
        int m = arr[0].length; // column length
        int topRow = 0, bottomRow = n-1, leftCol = 0, rightCol = m-1;
        int totalelements = 0;

        while (totalelements < n*m){
            for (int i = leftCol; i <= rightCol && totalelements < n*m; i++){
                System.out.print(" "+arr[topRow][i]);
                totalelements++;
            }
            for (int j = topRow+1; j <= bottomRow && totalelements < n*m; j++){
                System.out.print(" "+arr[j][rightCol]);
                totalelements++;
            }
            for (int k = rightCol-1; k >= leftCol && totalelements < n*m; k-- ){
                System.out.print(" "+arr[bottomRow][k]);
                totalelements++;
            }
            for (int l = bottomRow-1; l>topRow && totalelements < n*m; l-- ){
                System.out.print(" "+arr[l][leftCol]);
                totalelements++;
            }

            topRow++;
            bottomRow--;
            leftCol++;
            rightCol--;

        }
    }

    static void anticlockspiral(int arr[][]){

        int n = arr.length; // row length
        int m = arr[0].length; // column length
        int topRow = 0, bottomRow = n-1, leftCol = 0, rightCol = m-1;
        int totalelements = 0;

        while (totalelements < n*m){
            for (int j = topRow; j <= bottomRow && totalelements < n*m; j++){
            System.out.print(" "+arr[j][leftCol]);
            totalelements++;
            }
            for (int i = leftCol+1; i <= rightCol && totalelements < n*m; i++){
                System.out.print(" "+arr[bottomRow][i]);
                totalelements++;
            }
            for (int l = bottomRow-1; l>=topRow && totalelements < n*m; l-- ){
                System.out.print(" "+arr[l][rightCol]);
                totalelements++;
            }
            for (int k = rightCol-1; k > leftCol && totalelements < n*m; k-- ){
                System.out.print(" "+arr[topRow][k]);
                totalelements++;
            }


            topRow++;
            bottomRow--;
            leftCol++;
            rightCol--;

        }

    }


    static void spiralmatrixcreate(int n){
        int arr[][] = new int[n][n];

        int topRow = 0, bottomRow = n-1, leftCol = 0, rightCol = n-1;
        int totalelements = 0;
        int count = 1;

        while (totalelements < n*n && count <= n*n){
            for (int i = leftCol; i <= rightCol && totalelements < n*n; i++){
                arr[topRow][i] = count;
                totalelements++;
                count++;
            }
            for (int j = topRow+1; j <= bottomRow && totalelements < n*n; j++){
                arr[j][rightCol] = count;
                totalelements++;
                count++;
            }
            for (int k = rightCol-1; k >= leftCol && totalelements < n*n; k-- ){
                arr[bottomRow][k] = count;
                totalelements++;
                count++;
            }
            for (int l = bottomRow-1; l>topRow && totalelements < n*n; l-- ){
                arr[l][leftCol] = count;
                totalelements++;
                count++;
            }

            topRow++;
            bottomRow--;
            leftCol++;
            rightCol--;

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

//        spiral(arr); // it prints every value in spiraal order of a predefined matrix

//        int n = sc.nextInt(); // it gives a matrix of n size in spiral order
//        spiralmatrixcreate(n);

        printArray(arr);
        anticlockspiral(arr);

    }
}
