package Stack;

import java.util.ArrayList;
import java.util.Stack;

public class PracticeQuestions5to9 {

    static int[] question5 (int arr[]) {
        int n = arr.length;
        int ans[] = new int [n];
        for (int i = 0; i < n; i++) {
            ans[i] = -1;
            for (int j = i+1; j < n; j++) {
                if (arr[j] > arr[i]) {
                    ans[i] = arr[j];
                    break;
                }
            }
        }
        return ans;
    } // Next greater element // Using arrays only T.C.= O(n^2) S.C.= O(1)

    static int[] question5Stack (int arr []) { // 1,5,3,2,1,6,3,4
        int n = arr.length;
        int res[] = new int[n];
        Stack <Integer> st = new Stack<>();

        res[n-1] = -1;
        st.push(arr[n-1]);

        for (int i = n-2; i >= 0; i--) {
            if (arr[i] < st.peek()) {
                res[i] = st.peek();
            }
            else {
                while (!st.isEmpty() && arr[i] >= st.peek()) {
                    st.pop();
                }
                if (st.isEmpty()) {
                    res[i] = -1;
                }
                else {
                    res[i] = st.peek();
                }
            }
            st.push(arr[i]);
        }

        return res;
    } // Next greater element Approach 1

    static int[] question5StackApp2 (int arr []) {
        int n = arr.length;
        int res[] = new int[n];
        Stack <Integer> st = new Stack<>();

        st.push(0);

        for (int i = 1; i < n; i++) {
            res[i] = -1;
            while (!st.isEmpty() && arr[i] > arr[st.peek()]) {
                res[st.peek()] = arr[i];
                st.pop();
            }
            st.push(i);
        }
        return res;
    } // Next greater element Approach 2

    public static ArrayList<Integer> question6 (int[] arr) { // 5,2,4,6,3,5
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        int n = arr.length;
        Stack <Integer> st = new Stack<>();

        st.push(0);
        ans.add(1);

        for (int i = 1; i < n; i++) {
            if (arr[st.peek()] > arr[i]) {
                ans.add(i-st.peek());
            }
            else {
                while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
                    st.pop();
                }
                if (!st.isEmpty()) {
                    ans.add(i-st.peek());
                }
                else {
                    ans.add(i+1);
                }
            }
            st.push(i);
        }
        return ans;


//        ArrayList<Integer> ans = new ArrayList<>();
//        int n = arr.length;
//        Stack <Integer> st = new Stack<>();
//
//        st.push(n-1);
//
//        for (int i = 0; i < n; i++) {
//            ans.add(i, 1);
////            System.out.print(ans.get(i) + " ");
//        }
//
//        for (int i = n-2; i >= 0; i--) {
//            while (!st.isEmpty() && arr[i] > arr[st.peek()]) {
//                ans.set(st.peek(), st.peek()-i);
//                st.pop();
//            }
//            st.push(i);
//        }
//
//        return ans;
    } // Stock Span Problem GFG

    public static int [] question6App2 (int[] arr) {
        // code here
//        ArrayList<Integer> ans = new ArrayList<>();
        int n = arr.length;
        int ans [] = new int [n];

        Stack <Integer> st = new Stack<>();

        st.push(n-1);

        for (int i = n-2; i >= 0; i--) { // 100, 80, 60, 70, 60, 75, 85
            ans[i] = 1;
            while (!st.isEmpty() && arr[i] > arr[st.peek()]) {
//                ans.add(st.peek(), arr[i]);
                ans[st.peek()] = st.peek()-i;
                st.pop();
            }
            st.push(i);
        }

        return ans;
    } // Stock Span Problem GFG Approach 2

    static int question7 (int arr []) {
        int n = arr.length;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            int j = i-1;
            int start = 0;
            int end = 0;
            while (j!=-1 && arr[j] >= arr[i]) {
                j--;
            }
            start = j + 1;
            j = i + 1;
            while (j!= arr.length && arr[j] >= arr[i]) {
                j++;
            }
            end = j;
            int ans = (end - start) * arr[i];
            if (ans > max) max = ans;
        }
        return max;
    } // Wrong answer gives exception time limit exceeded otherwise gives right answer // Largest rectangle in histogram

    static int question7Sir (int arr []) {
        int n = arr.length;
        Stack <Integer> st = new Stack<>();
        int nSE[] = new int[n];
        int pSE[] = new int[n];

        st.push(0);
        nSE[0] = n;
        for (int i = 1; i < n; i++) {
            nSE[i] = n;
            while (!st.isEmpty() && arr[i] < arr[st.peek()]) {
                nSE[st.peek()] = i;
                st.pop();
            }
            st.push(i);
        }

        for (int i = 0; i < n; i++) {
            System.out.print(nSE[i] + " ");
        }
        System.out.println();

        while (!st.isEmpty()) st.pop();

        pSE[0] = -1;
        st.push(n-1);
        for (int i = n-2; i >= 0; i--) {
            pSE[i] = -1;
            while (!st.isEmpty() && arr[i] < arr[st.peek()]) {
                pSE[st.peek()] = i;
                st.pop();
            }
            st.push(i);
        }

        for (int i = 0; i < n; i++) {
            System.out.print(pSE[i] + " ");
        }
        System.out.println();

        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            int r = (nSE[i] - pSE[i] -1) * arr[i];
            if (r > max) max = r;
        }
        return max;
    }

    static void main(String[] args) {
        int arr[] = {1,5,3,2,1,6,3,4};
//        int ans[] = question5(arr);
//        for (int i = 0; i < ans.length; i++) {
//            System.out.print(ans[i] + " ");
//        }
//
//        System.out.println();
//
        int ans2[] = question5Stack(arr);
        for (int i = 0; i < ans2.length; i++) {
            System.out.print(ans2[i] + " ");
        }
//
//        System.out.println();
//
//        int ans3[] = question5StackApp2(arr);
//        for (int i = 0; i < ans3.length; i++) {
//            System.out.print(ans3[i] + " ");
//        }
//
//        System.out.println();
//
        int arr4[] = {100, 80, 60, 70, 60, 75, 85};
        ArrayList<Integer> ans4 = question6(arr4);
        for (int i = 0; i < ans4.size(); i++) {
            System.out.print(ans4.get(i) + " ");
        }

        System.out.println();

        int [] ans5 = question6App2(arr4);
        for (int i = 0; i < ans5.length; i++) {
            System.out.print(ans5[i] + " ");
        }

        int arr6[] = {5,2,4,6,3,5};
        int ans = question7(arr6);
        System.out.println(ans);

//        int ans2 = question7Sir(arr6);
//        System.out.println(ans2);
    }
}
