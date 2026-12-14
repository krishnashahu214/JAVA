package Recursion;

import java.util.ArrayList;

public class Lec33Problems {

    static String arrayexistence(int n, int x, int arr[]){ // if 'x' exists in array return 'Yes' else 'No'
        n=n-1;
        // base case
        if (n==-1) return "No";
        // self work
        if (arr[n]==x){
            return "Yes";
        }
        // recursive work
        return arrayexistence(n, x, arr);
    }

    static int returnNoIndex(int i, int x, int arr[]){ // it prints the first index of the existence of the number of the array
        // base case
        if(i == arr.length) return -1;
        // self work
        if(arr[i] == x) return i;
        // recursive work
        return returnNoIndex(i+1, x, arr);
    }

    static void returnAllIndicesOfAnArray(int i, int x, int arr[]){ // it prints all the indices of the array that contains 'x'
        // base case
        if(i == arr.length) return;
        // self work
        if(arr[i] == x) System.out.print(i+" ");
        // recursive work
        returnAllIndicesOfAnArray(i+1, x, arr);
    }

    static int[] returnArray(int i, int x, int arr[], int j, int ans[]){ // it returns the array containing the indices of the 'arr' array that has 'x'
        if(i == arr.length) return ans;
        if(arr[i] == x) {
            ans[j]=i;
            j=j+1;
        }
        return returnArray(i+1, x, arr, j, ans);
    }

    static ArrayList<Integer> callArrayList(int x, int arr[]){ // connected to 👇 method 'returnArrayList', works as an api
        ArrayList<Integer> result = new ArrayList<>();
        return returnArrayList(0, x, arr, result);
    }

    static ArrayList<Integer> returnArrayList(int i , int x, int arr[], ArrayList<Integer> result){ // It returns the ArrayList containing all the indices of the array having 'x'
        if(i == arr.length) return result;
        if(arr[i] == x) {
            result.add(i);
        }
        return returnArrayList(i+1, x, arr, result);
    }

    static ArrayList<Integer> returnArrayListMAM(int i, int x, int arr[]){
        if (i >= arr.length){
            return new ArrayList<Integer>();
        }
        ArrayList<Integer> ans = new ArrayList<>();
        if (arr[i] == x){
            ans.add(i);
        }
        ArrayList<Integer> smallAns = returnArrayListMAM(i+1, x, arr);
        ans.addAll(smallAns);
        return ans;
    }

    static String isSorted(int i, int arr[]){
        if (i >= arr.length-1) return "Yes";
        if (arr[i] <= arr[i+1]) return isSorted(i+1, arr);
        return "No";
    }

    static int lastIndexOfArrayContainingX(int i, int x, int arr[]){
        if (i == -1) return -1;
        if (arr[i] == x) return i;
        return lastIndexOfArrayContainingX(i-1, x, arr);
    }

    static int LastIndexOfArrayContainingXMethod2(int i, int x, int arr[], int j){
        if (i == arr.length) return j;
        if (arr[i] == x) j = i;
        return LastIndexOfArrayContainingXMethod2(i+1, x, arr, j);
    }

    static void main(String[] args) {
        int arr[] = {1,2,4,2,3};
        int n = 10;
        int x = 3;
        int ans[] = new int[arr.length];
        ArrayList<Integer> result = new ArrayList<>();

//        System.out.println(arrayexistence(n, x, arr)); // if 'x' exists in array return 'Yes' else 'No'

//        System.out.println(returnNoIndex(0, x, arr)); // it prints the first index of the existence of the number of the array

//        returnAllIndicesOfAnArray(0, x, arr); // it prints all the indices of the array that contains 'x'

//        int res[] = returnArray(0, x, arr, 0, ans); // it gives an array containing the indices of the 'arr' array as 'ans' array.
//        for (int i = 0; i < res.length; i++){
//            System.out.print(res[i]);
//        }

//        ArrayList<Integer> finalAns = callArrayList(x, arr); // It returns the ArrayList containing all the indices of the array having 'x'
//        System.out.println(finalAns);
//
//        ArrayList<Integer> finalAns2 = returnArrayListMAM(0, x, arr); // same method as the above but developed by mam.
//        System.out.println(finalAns2);

//        String str = isSorted(0, arr); // tells whether the array is sorted or not
//        System.out.println(str);

        System.out.println(lastIndexOfArrayContainingX(arr.length-1, x, arr)); // this method traverse from last value in array

        System.out.println(LastIndexOfArrayContainingXMethod2(0, x, arr, -1)); // this method traverse form first value in array
    }
}
