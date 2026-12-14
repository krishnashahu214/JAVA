package Sorting;

import java.util.Random;

public class Lec44Problems {

    static void printArray(int arr[]){
        for (int val : arr) System.out.print(val + " ");
    }

    static void question1(int arr[]){ // Given a sorted array but two elements are swapped before giving, sort the array in time O(n)
        int n = arr.length;
        int pivot_index = -1;

        for (int i = 0; i < n-1; i++){
            if (arr[i] > arr[i+1]){
                pivot_index = i;
                break;
            }
        }
        if (pivot_index == -1) {
            System.out.println("Data Error");
            return;
        }
        int pivot = arr[pivot_index];
        int count = 0;
        for (int i = 0; i < n; i++){
            if (arr[i] < pivot) count++;
        }

        arr[pivot_index] = arr[count];
        arr[count] = pivot;

    }

    static void Question1MAM(int arr[]){
        int n = arr.length;
        int x = -1;
        int y = -1;
        if (n <= 1) return;

        for (int i = 1; i < n; i++){
            if (arr[i-1] > arr[i]){
                if (x == -1 && y == -1){
                    x = i-1;
                    y = i;
                }
                else y = i;
            }
        }
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;

    }


    static void swap(int arr[], int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void question2(int arr[]){
        int n = arr.length;

        int i = 0;
        int j = n-1;

        while(i < j){
            if (arr[i] >= 0 && arr[j] < 0) swap(arr, i, j);
            if (arr[i] < 0) i++;
            if (arr[j] >= 0) j--;
        }
    }

    static void Question2MAM(int arr[]){
        int n = arr.length;
        int l = 0;
        int r = n-1;

        while(l < r){
            while (arr[l] < 0) l++;
            while (arr[r] >= 0) r--;
            if (l < r){
                swap(arr, l, r);
                l++;
                r--;
            }
        }
    }


    static void question3(int arr[]){ // This solution needs 2 pass i.e., 1 for loop and 1 while loop
        int n = arr.length;
        int max = 2 + 1;

        // Create a count array
//        int count[] = new int[max]; // We cannot create an array as there is restriction of space complexity to be constant i.e O(1)

        int count0 = 0;
        int count1 = 0;
        int count2 = 0;

        // Enter count of every number in count array
        for (int i = 0; i < n; i++){
            if (arr[i] == 0) count0++;
            if (arr[i] == 1) count1++;
            if (arr[i] == 2) count2++;
        }

        // Overwrite the "arr" array
        int index = 0;
        while (count0 > 0){
            arr[index++] = 0;
            count0--;
        }
        while (count1 > 0){
            arr[index++] = 1;
            count1--;
        }
        while (count2 > 0){
            arr[index++] = 2;
            count2--;
        }

    }

    static void Question3MAM(int arr[]){ // This method needs only 1 pass i.e., 1 while loop
        int n = arr.length;
        int lo = 0;
        int mid = 0;
        int hi = n-1;

        while (mid <= hi){
            if (arr[mid] == 0){
                swap(arr, lo, mid);
                mid++;
                lo++;
            }
            else if (arr[mid] == 1) {
                mid++;
            }
            else {
                swap(arr, mid, hi);
                hi--;
            }
        }
    }

    static void main(String[] args) {
        int arr[] = {0, 19, -20, 7, -4, -13, 11, -5, 3};
//        question1(arr); // Given a sorted array but two elements are swapped before giving, sort the array in time O(n)
//        Question1MAM(arr);  // This logic contains direct comparison whereas question1(arr) uses pivot point approach which finds the actual position of intruder number and swap the number with it.
//        printArray(arr);

//        question2(arr); // Make all negative integers to settle on the left side of the array and positive integers to settle on the right side of the array, whereas 0 also to the right side
//        Question2MAM(arr); // Same approach but written different code
//        printArray(arr);

        int arr12[] = {0,2,1,1,2,0,2,1,0,1,2,0};
//        question3(arr12); // Given an array containing 0's, 1's, 2's sort the array in ascending order TC = O(n), SC = O(1) // This method needs 2 passes i.e., 1 for loop and 1 while loop
        Question3MAM(arr12); // This method needs only 1 pass i.e., only 1 while loop
        printArray(arr12);


     }
}
