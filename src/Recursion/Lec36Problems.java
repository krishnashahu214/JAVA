package Recursion;
import java.lang.reflect.Array;
import java.util.*;

public class Lec36Problems {

    static void frogJumpProblem(int arr[], int idx, int cost, int prevCost){
        if (idx == arr.length){
            System.out.println(cost);
            return;
        }
        int curr = arr[idx];
        int smallCost = Math.abs(Math.abs(prevCost-curr));
        cost = cost + smallCost;
        frogJumpProblem(arr, idx+1, cost, curr);
        if (arr.length - idx > 2){
            frogJumpProblem(arr, idx+2, cost, curr);
        }
    }

    static int frogJumpProblem2(int arr[], int n, int idx){
        if (idx == n-1) return 0;
        int opt1 = Math.abs(arr[idx] - arr[idx+1]) + frogJumpProblem2(arr, n, idx+1);
        if (idx == n-2) return opt1;
        int opt2 = Math.abs(arr[idx] - arr[idx+2]) + frogJumpProblem2(arr, n, idx+2);
        return Math.min(opt1, opt2);
    }

    static void keypadCombinations (String s, String ans){

        if (s.isEmpty()) {
            System.out.println(ans);
            return;
        }
        char curr = s.charAt(0);
        int j = curr - '0';
        j -= 2;
        j *= 3;
        j += 97;
        char d = (char) j;
        ans += d;
        keypadCombinations(s.substring(1), ans);
    }

    static void keypadCombinationsMAM (String dig, String kp[], String ans){
        if (dig.isEmpty()) {
            System.out.print(ans + " ");
            return;
        }
        int currNum = dig.charAt(0) - '0';
        String Currkp = kp[currNum];
        for (int i = 0; i < Currkp.length(); i++){
            keypadCombinationsMAM(dig.substring(1), kp, ans + Currkp.charAt(i));
        }
    }



    static void main(String[] args) {
        int arr[] = {10, 30, 40, 20};
//        frogJumpProblem(arr, 0, 0, arr[0]);

//        int ans = frogJumpProblem2(arr, arr.length, 0); // it solves the frog jump problem
//        System.out.println(ans);
//
        String s = "23";
        String ans3 = "";
        keypadCombinations(s, ans3); // incomplete answer by me

        String dig = "23";
        String kp[] = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        String ans = "";
        keypadCombinationsMAM(dig, kp, ans); // complete answer by mam

    }
}
