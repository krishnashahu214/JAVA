package Sorting;
import java.util.Random;
import java.util.Random.*;
import java.util.Scanner;
import java.util.random.RandomGenerator;

public class Lec42QuickSort {

    static int partition(int arr[], int st, int end){

        Random rand = new Random();
        int rd = rand.nextInt(st, end);

        int pivot = arr[rd];
        int n = arr.length;
        int pivot_index = st;

        for (int i = st; i <= end; i++){
            if (pivot > arr[i]) pivot_index++;
        }

        arr[rd] = arr[pivot_index];
        arr[pivot_index] = pivot;

        int l = st;
        int k = pivot_index+1;
        while (l < pivot_index && k <= end){
            if (arr[l] > pivot){
                int temp = arr[l];
                arr[l] = arr[k];
                arr[k] = temp;
                k++;
            }
            else l++;
        }
        return pivot_index;
    }

    static void QuickSort(int arr[], int st, int end){
        if (st >= end) return;
        int pi = partition(arr, st, end);
        QuickSort(arr, st, pi-1);
        QuickSort(arr, pi+1, end);
    }



    static void swapMAM(int arr[], int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static int partitionMAM(int arr[], int st, int end){

        Random rand = new Random();
        int rd = rand.nextInt(st, end);

        int pivot = arr[rd];
        int cnt = 0;
        for (int i = st; i <= end; i++){
            if (arr[i] < pivot) cnt++;
        }
        int pivotIdx = st + cnt;
        swapMAM(arr, rd, pivotIdx);
        int i = st, j = end;

        while (i < pivotIdx && j > pivotIdx){
            while (arr[i] <= pivot) i++;
            while (arr[j] > pivot) j--;
            if (i < pivotIdx && j > pivotIdx){
                swapMAM(arr, i, j);
            }
        }
        return pivotIdx;
    }

    static void QuickSortMAM(int arr[], int st, int end){
        if (st >= end) return;
        int pi = partitionMAM(arr, st, end);
        QuickSortMAM(arr, st, pi-1);
        QuickSortMAM(arr, pi+1, end);
    }

    static void main(String[] args) {
        int arr[] = {7,13,8,5,10,2,100,0,0};
        Lec38SelectionSort.printArray(arr);
        System.out.println();
//        QuickSort(arr, 0, arr.length-1); // In this, the partition method has used only 1 while loop
//        partition(arr, 0, arr.length-1);
//        Lec38SelectionSort.printArray(arr);

//        QuickSortMAM(arr, 0, arr.length-1); // In this partition method has used nested while loop
//        partitionMAM(arr, 0 , arr.length-1);
//        Lec38SelectionSort.printArray(arr);




    }
}
