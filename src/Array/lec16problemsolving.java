package Array;

import java.util.Scanner;

public class lec16problemsolving {

    static int targetsum(int arr[], int x){
        int pair = 0;
        for(int i = 0; i<arr.length;i++){
            for(int j = i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==x){
                    pair++;
                }
            }

        }
        return pair;
    }


    static int triplets(int arr[], int x){
        int pair = 0;
        int n = arr.length;
        for(int i = 0; i<n;i++){
            for(int j = i+1;j<n;j++){
                for (int k = j+1; k<n;k++) {
                    if (arr[i] + arr[j] + arr[k] == x) {
                        pair++;
                    }
                }
            }

        }
        return pair;
    }


    static int uniquenumber(int arr[]){
        int unique = 0;
        int n = arr.length;
        for(int i = 0; i<n;i++){
            for (int j = i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    arr[j] = 0;
                    arr[i] = 0;
                }
            }
        }
        for (int i = 0; i<arr.length;i++){
            if(arr[i]!=0){
                unique = arr[i];
            }
        }
        return unique;
    }

    static int secondlargest(int arr[]){
        int max = Integer.MIN_VALUE;
        for (int i = 0; i<arr.length;i++){
            if(arr[i]>=max){
                max = arr[i];
            }
        }
        for (int i = 0; i<arr.length;i++){
            if (arr[i]==max){
                arr[i] = 0;
            }
        }
        int newmax = Integer.MIN_VALUE+1;
        for (int i = 0; i<arr.length;i++){
            if(arr[i]>=newmax){
                newmax = arr[i];
            }
        }
        return newmax;
    }


    static int largest(int arr[]){
        int max = Integer.MIN_VALUE;
        for (int i = 0; i<arr.length;i++){
            if(arr[i]>=max){
                max = arr[i];
            }
        }
        return max;
    }
    static int seclargest(int arr[]){
        int max = largest(arr);

        for (int i = 0; i<arr.length;i++){
            if (arr[i]==max){
                arr[i] = Integer.MIN_VALUE;
            }
        }

        int secmax = largest(arr);
        return secmax;
    }


    static int repeatingvalue(int arr[]){
        int value = -1;
        for (int i = 0; i<arr.length;i++){
            for (int j = i+1; i<arr.length-1;i++){
                if (arr[i]==arr[j]){
                    value = arr[i];
                    break;
                }
            }
        }
        return value;
    }



    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements :");
        int n = sc.nextInt();

        System.out.println("Enter the target :");
        int x = sc.nextInt();

        System.out.println("Enter "+n+" elements");
        int arr[] = new int[n];
        for (int i = 0; i<n; i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("The answer is ");

//        System.out.println(targetsum(arr, x)); // ye targetsum k liye

//        System.out.println(triplets(arr,x)); // ye triplets k liye

//        System.out.println(uniquenumber(arr)); // ye unique number k liye

//        System.out.println(seclargest(arr)); //ye second largest 1st method k liye

//        System.out.println(seclargest(arr)); // ye second largest 2nd method k liye

        System.out.println(repeatingvalue(arr));
    }
}
