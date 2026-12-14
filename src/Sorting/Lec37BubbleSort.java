package Sorting;

public class Lec37BubbleSort {

    static void BubbleSort(int arr[]){
        int n = arr.length;
        for (int i = 0; i < n-1; i++){
            boolean flag = false; // has any swapping happened
            for (int j = 0; j < n-i-1; j++){
                /*
                * Last i elements are already at correct sorted positions,
                * so no need to check them
                */
                if (arr[j]>arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    flag = true;
                }
            }
            if (!flag ) { // flag == false
                return;
            }
        }
    }

    static void main(String[] args) {
        int arr[] = {6,9,0,1,9};

        BubbleSort(arr); // sorting array with time complexity O(n^2) and space complexity O(1).
        for (int value: arr){
            System.out.print(value);
        }
    }
}
