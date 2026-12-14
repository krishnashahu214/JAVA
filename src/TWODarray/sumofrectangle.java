package TWODarray;

import java.util.Scanner;

public class sumofrectangle {

    static void printArray(int arr[][]){
        for (int i = 0; i< arr.length;i++){
            for (int j = 0; j< arr[i].length;j++){
                System.out.print(" "+arr[i][j]);
            }
            System.out.println();
        }
    }

    static int Bruteforce(int arr[][], int r1, int c1, int r2, int c2){
        int sum = 0;
        for (int i = r1; i <= r2; i++){
            for (int j = c1; j <= c2; j++){
                sum += arr[i][j];
            }
        }
        return sum;
    }

    static int[][] prefixsum(int arr[][]){ // row wise
        int col = arr[0].length;
        int row = arr.length;
        for (int i = 0; i < row; i++){
            for (int j = 1; j < col; j++){
                arr[i][j] += arr[i][j-1];
            }
        }
        return arr;
    }

    static int[][] prefixsum2(int arr[][]){ // column wise
        int col = arr[0].length;
        int row = arr.length;
//        for (int i = 1; i < row; i++){
//            for (int j = 0; j < col; j++){
//                arr[i][j] += arr[i-1][j];
//            }
//        }
        for (int j = 0; j < col; j++){
            for (int i = 1; i < row; i++){
                arr[i][j] += arr[i-1][j];
            }
        }
        return arr;
    }

    static int secondmethod(int arr [][], int l1, int r1, int l2, int r2){
        int row = arr.length;
        int col = arr[0].length;
        int ans[][] = prefixsum(arr);
        int max = 0;
        int count = l2 - l1;
        if (r1 == 0){
            for (int i = 0; i <= count; i++){
                max += ans[i+l1][r2];
            }
        }
        else {
            for (int i = 0; i <= count; i++) {
                max += ans[i + l1][r2] - ans[i + l1][r1 - 1];
            }
        }
        return max;
    }

    static int thirdmethod(int arr [][], int l1, int r1, int l2, int r2){
        int ans[][] = prefixsum(arr);
        int ans2[][] = prefixsum2(ans);
        printArray(ans);
        printArray(ans2);
        int result = 0, sum = 0, up = 0, left = 0, leftUp = 0;

        sum = ans2[l2][r2];
        if (l1 >= 1){
            up = ans2[l1-1][r2];
        }
        if (r1 >= 1){
            left = ans2[l2][r1-1];
        }
        if (l1 >= 1 && r1 >= 1){
            leftUp = ans2[l1-1][r1-1];
        }

        result = sum - left - up + leftUp;

        return result;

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

        System.out.println("Enter values");
        int l1 = sc.nextInt();
        int z1 = sc.nextInt();
        int l2 = sc.nextInt();
        int z2 = sc.nextInt();

        printArray(arr);

//        int ans[][] = prefixsum(arr);
//        printArray(ans);
//
//        int ans2[][] = prefixsum2(ans);
//        printArray(ans2);

//        System.out.println(Bruteforce(arr, l1, z1, l2, z2));

//        System.out.println(secondmethod(arr, l1, z1, l2, z2));

        System.out.println(thirdmethod(arr, l1, z1, l2, z2));

        float i = 0.95F;
        System.out.println(i);
    }
}
