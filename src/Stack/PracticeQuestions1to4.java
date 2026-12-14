package Stack;

import java.util.Stack;

public class PracticeQuestions1to4 {

    static boolean question1 (String str) {
        Stack <Character> st = new Stack<>();
        if (st.size() % 2 != 0) return false; // Optional
        for (int i = 0; i < str.length(); i++) {
            char a = str.charAt(i);
            if (a == '(') {
                st.push(a);
            }
            else { // a == ')'
                if (!st.isEmpty()) {
                    st.pop();
                }
                else {
                    return false;
                }
            }
        }
        return (st.isEmpty());
    } // Check whether a given bracket sequence is balanced or not

    static int question2 (String str) {
        Stack <Character> st = new Stack<>();
        int ob = 0;
        int cb = 0;
        for (int i = 0; i < str.length(); i++) {
            char a = str.charAt(i);
            if (a == '(') {
                st.push(a);
                ob++;
            }
            else { // a == ')'
                if (!st.isEmpty()) {
                    st.pop();
                    ob--;
                }
                else {
                    cb++;
                }
            }
        }
        return ob+cb;
    } // Check whether a given bracket sequence is balanced or not // Followup :- How many brackets to change to make it balance

    static void question3 () {
        // Leet Code question no. 20. Valid Parentheses
    } // Followup version of question 1 that has all types of brackets

    static int[] question4 (int [] arr) { // 1,2,2,3,10,10,10,4,4,4,5,7,7,2
        Stack <Integer> st = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            if (st.isEmpty() || st.peek() != arr[i]) {
                st.push(arr[i]);
                continue;
            }
            if (st.peek() == arr[i]) {
                if (i == arr.length-1 || arr[i] != arr[i+1]) {
                    st.pop();
                }
            }
        }
        int ans[] = new int [st.size()];
        for (int j = ans.length-1; j >= 0; j--) {
            ans[j] = st.pop();
        }
        return ans;
    } // Remove consecutive subsequence

    static void main(String[] args) {
        String str = "(())())";
//        boolean ans = question1(str);
//        System.out.println(ans);
//
//        int ans2 = question2(str);
//        System.out.println(ans2);
//
//        System.out.println((int) ')');

        int arr [] = {1,2,2,3,10,10,10,4,4,4,5,7,7,2};
        int ans[] = question4(arr);
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] + " ");
        }
    }
}
