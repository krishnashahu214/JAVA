package Recursion;
import java.util.*;

public class Lec32Problems {

    static void PrintArray(int arr[], int idx){
        if (idx == arr.length){
            return;
        }
        System.out.print(arr[idx]+" ");
        PrintArray(arr, idx+1);
    }

    static int maxofarray(int arr[], int i){
        if(i == arr.length){
            return 0;
        }
        return Math.max(maxofarray(arr, i+1), arr[i]);
    }

    static int sumofarray(int arr[], int i){
        if(i == arr.length){
            return 0;
        }
        return sumofarray(arr, i+1) + arr[i];
    }

    static void main(String[] args) {
        int arr[] = {4,0,3,8,5};
//        int idx = 0;
//        PrintArray(arr, 0);
//
        for (int i = 5; i > 0; i--){
            for (int k = (i-1)*2; k > 0; k--){
            System.out.print(" ");
            }
            for (int j = 5; j >= i; j--){
                System.out.print(j+" ");
            }
            System.out.println();
        }

//        int ans = maxofarray(arr, 0);
//        System.out.println(ans); // prints the maximum value of the array

//        int ans = sumofarray(arr, 0);
//        System.out.println(ans); // prints the sum of the array


        String s = "    Hello World   ";
        System.out.println(s.lastIndexOf(32));
        char space = 'a';
        int ascivalue = (int) space;
        System.out.println(ascivalue);

        System.out.println(s.trim());

        int a = s.lastIndexOf(32);
        a = a + 1;
        String j = s.substring(a);
        System.out.println(j.length());

        String str = "abc";
        char ch[] = str.toCharArray();
//        if (str.contentEquals("cba")) System.out.println("null");
        System.out.println(str.contentEquals("bac"));
    }
}
