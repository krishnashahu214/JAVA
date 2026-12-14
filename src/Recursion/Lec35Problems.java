package Recursion;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Lec35Problems {

    static ArrayList<String> getSubsequences(String s){
        ArrayList<String> ans = new ArrayList<>();
        if (s.isEmpty()) {
            ans.add("");
            return ans;
        }
        char curr = s.charAt(0);
        ArrayList<String> smallAns = getSubsequences(s.substring(1));
        for (String ss: smallAns){
            ans.add(ss);
            ans.add(curr+ss);
        }
        return ans;
    }

    static void printSubsequences(String s, String curr){
        if (s.isEmpty()){
            System.out.println(curr);
            return;
        }
        char ch = s.charAt(0);
        String subString = s.substring(1);
        printSubsequences(s.substring(1), curr + ch);
        printSubsequences(s.substring(1), curr);
    }

    static void sumOfSubset(int arr[], int n, int i, int sum){
        if (i == n){
            System.out.println(sum);
            return;
        }
        sumOfSubset(arr, n, i+1, sum+arr[i]);
        sumOfSubset(arr, n, i+1, sum);
    }

    static void main(String[] args) {
        String s = "abc";
//        System.out.println(getSubsequences(s)); // it returns an arraylist containing all the subsequences

//        printSubsequences(s, ""); // it prints all the subsequences without using arraylist

        int arr[] = {2,4,5};
        sumOfSubset(arr, arr.length, 0, 0); // it prints the sum of subset of an int array
    }
}
