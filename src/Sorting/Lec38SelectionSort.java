package Sorting;
import java.lang.reflect.Array;
import java.util.*;

public class Lec38SelectionSort {

    static void printArray (int arr[]){
        for (int i : arr){
            System.out.print(i+" ");
        }
    }

    public void SelectionSort(int arr[]){
        int n = arr.length;
        int k = 0;

        for (int i = 0; i < n-1; i++){
            int min = Integer.MAX_VALUE;
            for (int j = i+1; j < n; j++){
                if (arr[j] < min){
                    min = arr[j];
                    k = j;
                }
            }
            int temp = arr[i];
            arr[i] = min;
            arr[k] = temp;
        }
    }

    static void SelectionSortMAM(int arr[]){
        int n = arr.length;

        for (int i = 0; i < n-1; i++){ // i represent the current index

            // Find the minimum element in unsorted part of array
            int min_idx = i;
            for (int j = i+1; j < n; j++){
                if (arr[j] < arr[min_idx]){
                    min_idx = j;
                }
            }

            // swap current element and minimum element -> current index i will have correct element
            // arr[min_index], arr[i]
            if (min_idx != i){
                int temp = arr[i];
                arr[i] = arr[min_idx];
                arr[min_idx] = temp;
            }
        }
    }

    static void SelectionSortByMax(int arr[]){
        int n = arr.length;

        for (int i = n-1; i > 0; i--){
            int max_idx = i;
            for (int j = i-1; j >= 0; j--){
                if (arr[j] > arr[max_idx]){
                    max_idx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[max_idx];
            arr[max_idx] = temp;
        }
    }

    static void main(String[] args) {
        Lec38SelectionSort obj1 = new Lec38SelectionSort();
        int arr[] = {7,6,5,4,3};
//        obj1.SelectionSort(arr); // written by me
//        printArray(arr);

//        SelectionSortMAM(arr); // written by mam
//        printArray(arr);

        SelectionSortByMax(arr);
        printArray(arr);
    }
}
