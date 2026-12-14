package Recursion;

import java.sql.Statement;

public class Lec34Problems {
    static String removeAllOccurences(String s, int i, char a, String j){
        if (i == s.length()) return j;
        if (s.charAt(i) == a) j = s.replace(a, ' ');
        return removeAllOccurences(s, i+1, a, j);
    }

    static String removeAllOccurencesMAM(String s, int i){
        // Base case
        if (i == s.length()) return "";
        // Recursive work
        String smallAns = removeAllOccurencesMAM(s, i+1);
        // Self work
        char currChar = s.charAt(i);
        if (currChar != 'a'){
            return currChar + smallAns;
        }
        else {
            return smallAns;
        }
    }

    static String removeAllOccurencesMAM2(String s){
        // Base case
        if (s.isEmpty()) return "";
        // Recursive work
        String smallAns = removeAllOccurencesMAM2(s.substring(1));
        // Self work
        if (s.charAt(0) != 'a') return s.charAt(0) + smallAns;
        else return smallAns;
    }

    static String reverse(String s){
        if (s.isEmpty()) return "";
        String smallAns = reverse(s.substring(1));
        return smallAns+s.charAt(0);
    }

    static String reverse2(String s, int i){
        if (s.length() == i) return "";
        String smallAns = reverse2(s, i+1);
        return smallAns+s.charAt(i);
    }

    static boolean checkPalindrome(String s, int i , int j){
        if (i > j) return true;
        if (s.charAt(i) == s.charAt(j)) {
            return checkPalindrome(s, i+1, j-1);
        }
        else {
            return false;
        }
    }

    static boolean checkPalindromeMAM(String s, int i , int j){
        if (i >= j) return true;
        return (s.charAt(i) == s.charAt(j) && checkPalindromeMAM(s, i+1, j-1));
    }

    static int reverseInt(int i, int j){
        if (i == 0)return j;
        j = j * 10;
        j = j + (i % 10);
        i = i / 10;
        return reverseInt(i, j);
    }

    static boolean checkPalindromeInt(int i){
        return (i == reverseInt(i, 0));
    }

    static void main(String[] args) {
        String s = "abcde";
        char a = 'a';
        String j = "ab";
//        String ja = removeAllOccurences(s, 0, a, j); // logic and written by me
//        System.out.println(ja);
//
//        String ja2 = removeAllOccurencesMAM(s, 0); // logic and written by mam
//        System.out.println(ja2);
//
//        String ja3 = removeAllOccurencesMAM2(s); // logic and written by mam
//        System.out.println(ja3);
//
//        System.out.println(reverse(s)); // it uses only 1 argument
//
//        System.out.println(reverse2(s, 0)); // it uses 2 arguments

        String p = "levelq";
        System.out.println(checkPalindrome(p, 0 , p.length()-1)); // it checks palindrome, answer by me

        String rev = reverse(p); // this answer checks if the String is palindrome without writing an extra method
        if (rev.equals(p)){
            System.out.printf("%s is Palindrome", s);
        }
        else {
            System.out.printf("%s is not Palindrome", s);
        }

        System.out.println(checkPalindromeMAM(p, 0 ,p.length()-1)); // this method is written by mam which checks palindrome of string

        System.out.println(checkPalindromeInt(12211)); // this checks palindrome of int
    }
}
