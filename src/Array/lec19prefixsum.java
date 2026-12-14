package Array;

import java.util.Scanner;
import Array.lec18twopointer;

public class lec19prefixsum {

    static void printArray(int arr[][]){
        for (int i = 0; i< arr.length;i++){
            for (int j = 0; j< arr[i].length;j++){
                System.out.print(" "+arr[i][j]);
            }
            System.out.println();
        }
    }

    static void prefix(int arr[]){
        int n = arr.length;
        for (int i = 1; i< n; i++){
            arr[i] = arr[i] + arr[i-1];
        }
    }

    static int[] prefixsum(int arr[]){
        int n = arr.length;
        int pref[] = new int[n];
        pref[0] = arr[0];

        for (int i = 1; i < n; i++){
            pref[i] = arr[i] + pref[i-1];
        }
        return pref;
    }

    static  int querysum(int arr[], int l, int r){

        int n = arr.length;
        int sum = 0;
//        int ans[] = new int[n]; // time complexity is more not the best approach
//        for (int i = l; i<=r; i++){
//            sum = sum + arr[i];
//        }
        int pref[] = prefixsum(arr); // optimal solution
        sum = pref[r] - pref[l-1];
        return sum;
    }

    static int[] suffixsum(int arr[]){
        int n = arr.length;
        int suff[] = new int[n];
        suff[n-1] = arr[n-1];
        for (int i = n-2;i>=0;i--){
            suff[i] = arr[i] + suff[i+1];
        }
        return suff;
    }

    static boolean checkpartition(int arr[]){ // not optimal
        int pref[] = prefixsum(arr);
        int suff[] = suffixsum(arr);

        for (int i = 0; i<arr.length-1;i++){
            if (pref[i]==suff[i+1]){
                return true;
            }
        }
        return false;
    }

    static int findArraySum(int arr[]){
        int totalsum = 0;
        for (int i = 0; i<arr.length;i++){
            totalsum += arr[i];
        }
        return totalsum;
    }

    static boolean checkpartition2(int arr[]){ // optimal approach
        int sum = findArraySum(arr);
        int pref = 0;
        int suff = 0;

        for (int i = 0; i<arr.length-1;i++){
            pref = arr[i] + pref;
            suff = sum - pref;
            if (pref==suff){
                return true;
            }
        }
        return false;
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements in the array ");
        int x = sc.nextInt();

        System.out.println("Enter the "+x+" elements");
        int arr[] = new int[x];
        for (int i =0; i< x; i++){
            arr[i] = sc.nextInt();
        }

//        prefix(arr); // ye direct solution hai without using another array
//        lec18twopointer.printArray(arr);

//        int pref[] = prefixsum(arr); // ye method wise solution hai with using another array
//        lec18twopointer.printArray(pref);

//        System.out.println("Enter the "+x+" elements");
//        int arr[] = new int[x+1];
//        for (int i =1; i<= x; i++){
//            arr[i] = sc.nextInt();
//        }
//        System.out.print("Enter the number of queries :");
//        int m = sc.nextInt();
//        while (m != 0){
//            System.out.println("Enter the start point :");
//            int l = sc.nextInt();
//            System.out.println("Enter the end point :");
//            int r = sc.nextInt();
//            int ans = querysum(arr, l, r);
//            System.out.println(ans);
//            m--;
//        }

//        boolean ans = checkpartition(arr); // not optimal
//        System.out.println(ans);

        boolean ans = checkpartition2(arr); // optimal approach
        System.out.println(ans);
    }
}
