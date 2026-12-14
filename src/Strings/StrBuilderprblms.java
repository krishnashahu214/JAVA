package Strings;

import java.util.Locale;
import java.util.Scanner;



public class StrBuilderprblms {
    static void togglechar(StringBuilder str){
        for (int i = 0; i < str.length(); i++){
            if (str.charAt(i) >= 97 && str.charAt(i) < 123 ) {
                char j = str.charAt(i);
                j -= 32;
                str.setCharAt(i, j);
                continue;
            }
            if (str.charAt(i) >= 65 && str.charAt(i) < 91) {
                char j = str.charAt(i);
                j += 32;
                str.setCharAt(i, j);
            }
        }
    }

    static void togglewithString(String str){

        // StringBuilder sb = new StringBuilder(str); // Directly create a string builder using string

        for (int i = 0; i < str.length(); i++){
            if (str.charAt(i) >= 97 && str.charAt(i) < 123 ) {
                char j = str.charAt(i);
                j -= 32;
                str = str.substring(0,i) + j + str.substring(i+1);
                continue;
            }
            if (str.charAt(i) >= 65 && str.charAt(i) < 91) {
                char j = str.charAt(i);
                j += 32;

                str = str.substring(0,i) + j + str.substring(i+1);
            }

        }
        System.out.println(str); // kRISHNA sHAHU !@# 123

    }

    static void checkpalindrome(String str){
//        StringBuilder ans = new StringBuilder(str);
//        StringBuilder ans2 = ans.reverse();
//
//        if (ans.equals(ans2)){
//            System.out.println("Pallindrome");
//        }
//        else {
//            System.out.println("Not Pallindrome");
//        }

        int i = 0, j = str.length()-1;
        boolean flag = false;
        while(i < j){
            if (str.charAt(i) == str.charAt(j)){
                i++;
                j--;
                flag = true;
            }
            else {
                System.out.println(flag);
                break;
            }
            System.out.println(flag);
        }
    }

    static boolean checkpalinsubstring(String str){
        int i = 0, j = str.length()-1;
        while (i <= j){
            if(str.charAt(i) != str.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    static int checksubstring(String str){
        String ans = new String();
        int count = 0;
        for (int i = 0; i < str.length(); i++){
            for (int j = i+1; j <= str.length(); j++){
                ans = str.substring(i, j);
                System.out.print(" "+ans);
                boolean check = checkpalinsubstring(ans);
                if (check == true){
                    count++;
                }
            }
        }
        return count;
    }

    static void ReverseEachwordinString(String str){
        String ans = new String ();
        StringBuilder sb = new StringBuilder("");

        for (int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if (ch != ' '){
                sb.append(ch);
            }
            else {
                sb.reverse();
                ans += sb;
                ans += " ";
//                sb = new StringBuilder("");
                sb.delete(0, sb.length());
            }
        }
        ans += sb.reverse();
        System.out.println(ans);
    }

    static void compression(String str){
        StringBuilder ans = new StringBuilder("");
        int count = 1;
        char ch = str.charAt(0);
        for (int i = 1; i < str.length(); i++){
            if (str.charAt(i) == ch){
                count++;
            }
            else {
                ans.append(ch);
                if (count != 1){
                    ans.append(count);
                }
                ch = str.charAt(i);
                count = 1;
            }
        }
        ans.append(ch);
        if (count != 1){
            ans.append(count);
        }
        System.out.println(ans);
    }


    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);

//        StringBuilder str = new StringBuilder(sc.nextLine()); // This method is for toggling string builder
//        System.out.println(str);
//
//        togglechar(str);
//        System.out.println(str);

//        String str = sc.nextLine();
//        System.out.println(str);
//
//
//        togglewithString(str);
//        System.out.println(str); // Krishna Shahu !@# 123

//        String str = "aba"; // simply schecks the palindrome
//        System.out.println(str); // aba
//        checkpalindrome(str); // (str.substring(i, j))

//        String str = "abcd efgh";
//        int ans = checksubstring(str);
//        System.out.println();
//        System.out.println(ans);


        //String str = "abcd efgh";
//        ReverseEachwordinString(str);


        String str = "aabbcc";
        System.out.println(str);
        compression(str);


//        char ch = 'u';
//        int b = ch; // 117
//        int a = 'A'; // 65
//        System.out.println('a' + 32);
    }
}
