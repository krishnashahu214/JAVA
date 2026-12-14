package TWODarray;

import java.util.Scanner;

public class Pascalstriangle {
    static void printArray(int arr[][]){
        for (int i = 0; i< arr.length;i++){
            for (int j = 0; j< arr[i].length;j++){
                System.out.print(" "+arr[i][j]);
            }
            System.out.println();
        }
    }

    static void triangle (int m){
        int arr[][] = new int[m][m];
        arr[m-1][0] = 1;
        for (int i = 0; i < arr.length - 1; i++){
            arr[i][0] = 1;
            arr[i][i] = 1;
            for (int j = 0; j < i+1 ; j++){
                arr[i+1][j+1] = arr[i][j] + arr[i][j+1];
            }
        }
        printArray(arr);
    }

    static void triangle2(int m){
        int arr[][] = new int[m][];

        for (int i = 0; i < m; i++){
            arr[i] = new int[i+1]; // if u have to put a value in array
                                    // u write it directly, similarly by using
                                    //"new int [i+1]" we put an array of i+1 size in ith row.

            arr[i][0] = arr[i][i] = 1;

            for (int j = 1; j < i; j++){
                arr[i][j] = arr[i-1][j] + arr[i-1][j-1];
            }
        }
        printArray(arr);
    }




    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();

//        triangle(m); // my method

        triangle2(m); // mam's method
    }
}
