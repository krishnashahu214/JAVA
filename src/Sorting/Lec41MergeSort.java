package Sorting;

public class Lec41MergeSort {

    static void MergeMAM(int arr[], int l, int mid, int r){
        int left[] = new int[mid+1-l];
        int right[] = new int[r-mid];
        int i, j, k;
        for (i = 0; i < left.length; i++) left[i] = arr[i+l];
        for (j = 0; j < right.length; j++) right[j] = arr[mid+1+j];
        i = 0;
        j = 0;
        k = l;
        while (i < left.length && j < right.length){
            if (left[i] <= right[j]){
                arr[k++] = left[i++];
            }
            else {
                arr[k++] = right[j++];
            }
        }
        while (i < left.length){
            arr[k++] = left[i++];
        }
        while (j < right.length){
            arr[k++] = right[j++];
        }
    }

    static void MergeSortMAM(int arr[], int l, int r){
        if (l >= r) return;

        int mid = (l + r) / 2;
        MergeSortMAM(arr, l, mid);
        MergeSortMAM(arr, mid+1, r);
        MergeMAM(arr, l, mid, r);
    }

    static void MergeSort(int arr[], int left, int right){ // Partially right but not gives the correct answer
        if (left >= right) return;
        int mid = (left + right)/2;
        MergeSort(arr, left, mid);
        MergeSort(arr, mid+1, right);
        int ans[] =  new int [right+1];
        int k = left;
        int i = left;
        int j = mid+1;
        while (i <= mid && j <= right){
            if (arr[i] < arr[j]){
//                int temp = arr[i];
//                arr[i] = arr[j];
//                arr[j] = temp;
                ans[k++] = arr[i++];
            }
            else {
                ans[k++] = arr[j++];
            }
        }
        while (i < mid+1){
            ans[k++] = arr[i++];
        }
        while (j <= right){
            ans[k++] = arr[j++];
        }
//        int k  = right;
//
//        while (j <= k){
//            if (arr[j] >= arr[k]){
//                int temp = arr[j];
//                arr[j] = arr[k];
//                arr[k] = temp;
//            }
//            k--;
//        }
    }


    static void main(String[] args) {
        int arr[] = {7, 20, 4, 11, 8 ,2, 9, 100};
        MergeSortMAM(arr, 0, arr.length-1);
        Lec38SelectionSort.printArray(arr);
    }
}
