package Recursion;
import java.util.*;

public class Lec28Problems {

    static int factorial(int n){
//         base case
        if (n == 0){
            return 1;
        }
//         recursive work
//        int ans = n * factorial(n-1);
//        return ans;
         return n * factorial(n-1);
    }

    static int fibonaci(int n){
        if (n == 0){
            return 0;
        }
        if (n == 1){
            return 1;
        }
//        int ans = fibonaci(n-1) + fibonaci(n-2);
//        return ans;
        return fibonaci(n-1) + fibonaci(n-2);
    }



    static void main(String[] args) {
//        int ans = factorial(5);        // FACTORIAL
//        System.out.println(ans);

        int ans = fibonaci(6);        // FIBONACCI
        System.out.println(ans);



    }
}
