package Recursion;
import java.util.*;

public class Lec31Problems {

    static int gcdBruteForce(int x, int y, int min){
        if (x % min == 0 && y % min == 0){
            return min;
        }
        return gcdBruteForce(x, y, min-1);
    }

    static int gcdSecondMethod(int x, int y){
        if (x % y == 0) return y;

        return gcdSecondMethod(y, x % y);
    }

    static void main(String[] args) {
        int x = 12;
        int y = 3;
        int z = Math.min(x,y);
        int a = Math.max(x,y);

        int ans  = gcdBruteForce(x, y, z); // Brute force method
        System.out.println(ans);

//        int ans = gcdSecondMethod(x,y);
//        System.out.println(ans);
        int lcm = (x * y) / ans; // ans = gcd
        System.out.println(lcm);
    }
}
