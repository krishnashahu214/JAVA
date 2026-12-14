package Sorting;

import Sorting.Lec38SelectionSort.*;

public class Lec39InsertionSort {

    static void swap(int arr[], int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void InsertionSort(int arr[]){
        int n = arr.length;

        for (int i = 1; i < n; i++){
            int k = i;
            for (int j = i-1; j >=0; j--){
                if (arr[k] < arr[j]){
                    swap(arr, k, j);
                    k--;
                }
                else break;
            }
        }
    }

    static void InsertionSortMAM(int arr[]){
        int n = arr.length;

        for (int i = 1; i < n; i++){
            int j = i;
            while(j > 0 && arr[j] < arr[j-1]){
                swap(arr, j, j-1);
                j--;
            }
        }
    }

    static void InsertionSortMAX(int arr[]){
        int n = arr.length;

        for (int i = 1; i < n; i++){
            int k = i;
            while (k > 0 && arr[k] > arr[k-1]){
                swap(arr, k, k-1);
                k--;
            }
        }
    }

    static void InsertionSortFrom0(int arr[]){
        int n = arr.length;

        for (int i = 1; i < n; i++){
            int k = i;
            for (int j = 0; j <= i; j++){
                if (arr[k] < arr[j]){
                    swap(arr, k, j);
                }
            }
        }
    }

    static void main(String[] args) {
        int arr[] = {7,4,5,6,2};
//        InsertionSort(arr);
//        Lec38SelectionSort.printArray(arr); // This method of insertion sort is written by me
//
//        InsertionSortMAM(arr);
//        Lec38SelectionSort.printArray(arr); // This method of insertion sort is written by MAM
//
//        InsertionSortMAX(arr);
//        Lec38SelectionSort.printArray(arr); // This method prints the descending order sorted array

        InsertionSortFrom0(arr);
        Lec38SelectionSort.printArray(arr); // This method works the po
    }
}
