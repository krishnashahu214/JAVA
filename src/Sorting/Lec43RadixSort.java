package Sorting;

public class Lec43RadixSort {

    static void printArray(int arr[]){
        for (int val: arr){
            System.out.print(val + " ");
        }
    }

    static int findMaxMAM(int arr[]){
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++){
            if (max < arr[i]) max = arr[i];
        }
        return max;
    }

    static void StabilizedCountSort(int arr[], int place){
        int count[] = new int [10];
        int ans[] = new int [arr.length];

        for (int i = 0; i < arr.length; i++){ // make frequency array
            count[(arr[i]/place)%10]++;
        } // TC -> n
        for (int i = 1; i < count.length; i++){ // make prefix sum array of count array
            count[i] += count[i-1];
        } // TC -> max
        for (int i = arr.length-1; i >= 0; i--){ // find the index of each element in the original array and put it in the output array
            int index = count[(arr[i]/place)%10] - 1; // --count[arr[i]] <- we can directly write this replacing 74th and 75th line
            count[(arr[i]/place)%10]--;
            ans[index] = arr[i];
        } // TC -> n
        for (int i = 0; i < ans.length; i++){
            arr[i] = ans[i];
        } // TC -> n

    }

    static void RadixSort(int arr[]){
        int max = findMaxMAM(arr); //  get maximum element
        // apply counting sort to sort elements based upon place value
        for (int i = 1; max/i > 0; i *= 10){ // the middle condition can also be written as "i < max;"
            StabilizedCountSort(arr, i);
        }
    }

    static void main(String[] args) {
        int arr[] = {10, 20, 900, 67, 8990};
        RadixSort(arr); // It is similar to count sor just the difference is, it uses place value of number of the array to sort and pickup the index
        printArray(arr);
    }
}
