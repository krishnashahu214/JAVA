package Array;

import java.util.Scanner;

public class lec18twopointer {

    static void printArray(int arr[]){
        for (int i = 0;i<arr.length;i++){
            System.out.print(" "+arr[i]);
        }
    }

    static void swap(int arr [], int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void arrtobinary2(int arr[]){
        int n = arr.length;
        int left = 0, right = n-1;

        while(left<right){
            if (arr[left] == 1 && arr[right] == 0){
                swap(arr, left, right);
                left++;
                right--;
            } else if (arr[left]==0) {
                left++;
            } else if (arr[right]==1) {
                right--;
            }
        }
    }

    static int[] arraysortbinary(int arr[]){
        int n = arr.length;
        int count = 0;
        for (int i = 0; i<n;i++){
            if (arr[i]==0){
                count++;
            }
        }

        int one = n - count;
        for (int i = 0; i<n;i++){
            if (count != 0){
                arr[i] = 0;
                count --;
            }
            else {
                arr[i] = 1;
            }
        }
        return arr;
    }

    static void evenoddsort(int arr[]){
        int n = arr.length;
        int left = 0, right = n - 1;

        while(left < right){
            if(arr[left] % 2 == 1 && arr[right] % 2 == 0){
                swap(arr, left, right);
                left++;
                right--;
            }
            if (arr[left] % 2 == 0) {
                left++;
            }
            if (arr[right] % 2 == 1) {
                right--;
            }
        }
    }

    static int[] squaresort(int arr[]){
        int n = arr.length;
        int left = 0, right = n - 1;
        int ans[] = new int[n];
        int m = n - 1;

        while (left <= right){

//            if (Math.abs(arr[left]) > Math.abs(arr[right]) ){ // using Math.abs to calculate absolute value
//                ans[m] = (arr[left]*arr[left]);
//                left++;
//            }
//            else {
//                ans[m] = (arr[right]*arr[right]);
//                right--;
//            }


            if (arr[left]*arr[left] > arr[right]*arr[right]){ // directly checking with squares
                ans[m] = (arr[left]*arr[left]);
                left++;
            }
            else {
                ans[m] = (arr[right]*arr[right]);
                right--;
            }
            m--;
        }
        return ans;
    }


    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements in the array ");
        int x = sc.nextInt();

        System.out.println("Enter the "+x+" elements");
        int arr[] = new int[x];
        for (int i =0; i<x; i++){
            arr[i] = sc.nextInt();
        }

//        int ans[] = arraysortbinary(arr); // isme 2 loops lage
//        printArray(ans);

//        arrtobinary2(arr); // isme 1 loop laga
//        printArray(arr);

//        evenoddsort(arr); // it sorts an array from even to odd
//        printArray(arr);

        int ans[] = squaresort(arr);
        printArray(ans);
    }
}
