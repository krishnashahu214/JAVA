package Sorting;

import java.sql.Array;
import java.util.Arrays;

public class Lec43AdvancedSortingAlgorithms {

    static void printArray(int arr[]){
        for (int val: arr){
            System.out.print(val + " ");
        }
    }

    static void BasicCountSort(int arr[]){
        // Find the largest element of the array
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++){
            if (max < arr[i]) max = arr[i];
        }
        int count[] = new int [max+1];
        int frequency = 0;
        for (int i = 0; i < count.length; i++){
            for (int j = 0; j < arr.length; j++){
                if (i == arr[j]) frequency++;
            }
            count[i] = frequency;
            frequency = 0;
        }
        int k = 0;
        for (int i = 0; i < count.length; i++) {
            int number = count[i];
            while (number > 0){
                arr[k++] = i;
                number--;
            }
        }

    }


    static int findMaxMAM(int arr[]){
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++){
            if (max < arr[i]) max = arr[i];
        }
        return max;
    }

    static void BasicCountSortMAM(int arr[]){
        int max = findMaxMAM(arr);
        int count[] = new int [max+1];

        for (int i = 0; i < arr.length; i++){
            count[arr[i]]++;
        }
        int k = 0;
        for (int i = 0; i < count.length; i++){
            for (int j = 0; j < count[i]; j++){
                arr[k++] = i;
            }
        }
    }


    static void StabilizedCountSort(int arr[]){
        int max = findMaxMAM(arr); // find the largest element of array
        int count[] = new int [max+1];
        int ans[] = new int [arr.length];

        for (int i = 0; i < arr.length; i++){ // make frequency array
            count[arr[i]]++;
        } // TC -> n
        for (int i = 1; i < count.length; i++){ // make prefix sum array of count array
            count[i] += count[i-1];
        } // TC -> max
        for (int i = arr.length-1; i >= 0; i--){ // find the index of each element in the original array and put it in the output array
            int index = count[arr[i]] - 1; // --count[arr[i]] <- we can directly write this replacing 74th and 75th line
            count[arr[i]]--;
            ans[index] = arr[i];
        } // TC -> n
        for (int i = 0; i < ans.length; i++){
            arr[i] = ans[i];
        } // TC -> n

    }



    static void main(String[] args) {
        int arr[] = {1,4,5,2,2,9,8,9,8,9,0};
//        BasicCountSort(arr); // This is not a stabilized approach
//        printArray(arr);

//        BasicCountSortMAM(arr); // Less time complexity code, better than above code
//        printArray(arr);

//        StabilizedCountSort(arr); // Count sort with stabilized approach
//        printArray(arr);



    }
}
