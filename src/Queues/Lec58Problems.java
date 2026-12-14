package Queues;

import java.util.*;

public class Lec58Problems {

    static void question1 (Queue<Integer> q) {
        Stack <Integer> st = new Stack<>();
        while (!q.isEmpty()) {
            st.push(q.remove());
        }
        while (!st.isEmpty()) {
            q.add(st.pop());
        }
    } // Reverse a queue

    static void question2 (Queue<Integer> q, int k) throws Exception{
        if (k > q.size()) {
            throw new Exception("Invalid no. of k operations!");
        }
        int n = q.size() - k;
        Stack <Integer> st = new Stack<>();
        Stack <Integer> st2 = new Stack<>();
        while (!q.isEmpty()) {
            st.push(q.remove());
        }
        while (n>0) {
            st2.push(st.pop());
            n--;
        }
        while (!st.isEmpty()) {
            q.add(st.pop());
        }
        while (!st2.isEmpty()) {
            q.add((st2.pop()));
        }
    } // Reverse k elements of a queue

    static void question2Sir(Queue<Integer> q, int k) throws Exception{
        if (k > q.size()) {
            throw new Exception("Invalid no. of k operations!");
        }
        int n = q.size() - k;
        Stack <Integer> st = new Stack<>();
        for (int i = 0; i < k; i++) {
            st.push(q.remove());
        }
        while (!st.isEmpty()) {
            q.add(st.pop());
        }
        for (int i = 0; i < n; i++) {
            q.add(q.remove());
        }
    } // Reverse k elements of a queue

    static void question3 (){
        class MyStack {
            Queue <Integer> q = new LinkedList<>();
            int size = 0;
            public MyStack() {

            }

            public void push(int x) {
                q.add(x);
                for (int i = 0; i < size; i++) {
                    q.add(q.remove());
                }
                size++;
            }

            public int pop() {
                size--;
                return q.remove();
            }

            public int top() {
                return q.peek();
            }

            public boolean empty() {
                return size == 0;
            }
        }
    } // LeetCode q no. 225. Implement Stack using Queues

    static void question4 () {
        // T.C. :- 3ms S.C. :- 42.95mb
    // Pop efficient method
    // class MyQueue {
    //     Stack<Integer> st1 = new Stack <>();
    //     Stack<Integer> st2 = new Stack <>();
    //     public MyQueue() {

    //     }

    //     public void push(int x) { // O(n)
    //         if (st1.size()==0) st1.push(x);
    //         else {
    //             while (st1.size()>0) {
    //                 st2.push(st1.pop());
    //             }
    //             st1.push(x);
    //             while (st2.size()>0){
    //                 st1.push(st2.pop());
    //             }
    //         }
    //     }

    //     public int pop() { // O(1)
    //         return st1.pop();
    //     }

    //     public int peek() { // O(1)
    //         return st1.peek();
    //     }

    //     public boolean empty() {
    //         return st1.size() == 0;
    //     }
    // }

    // T.C. :- 0ms S.C. :- 42.74mb
    // Push efficient method
        class MyQueue {
            Stack<Integer> st1 = new Stack <>();
            Stack<Integer> st2 = new Stack <>();
            public MyQueue() {

            }

            public void push(int x) { // O(1)
                st1.push(x);
            }

            public int pop() { // O(n)
                while (st1.size()>1) {
                    st2.push(st1.pop());
                }
                int val = st1.pop();
                while (!st2.isEmpty()) {
                    st1.push(st2.pop());
                }
                return val;
            }

            public int peek() { // O(n)
                while (st1.size()>1) {
                    st2.push(st1.pop());
                }
                int val = st1.peek();
                while (!st2.isEmpty()) {
                    st1.push(st2.pop());
                }
                return val;
            }

            public boolean empty() { // O(1)
                return st1.size() == 0;
            }
        }
    } // LeetCode q no. 232. Implement Queue using Stacks

    static List<Integer> question5 (int arr[], int k) {
        // code here
        int n = arr.length;
        Queue <Integer> q = new LinkedList<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (arr[i] < 0) {
                q.add(i);
            }
        }
        // System.out.println(q);

        for (int i = 0; i < n-k+1; i++) {
            if (!q.isEmpty() && q.peek() >= i && q.peek() < i+k) {
                ans.add(arr[q.peek()]);
                if (q.peek() == i) q.remove();
            }
            else ans.add(0);
        }
        return ans;
    } // GFG First Negative in Windows of Size K

    static void question6 (Queue <Integer> q) {
        // code here
        int n = q.size();
        Stack <Integer> st = new Stack <>();
        int hl = n/2;

        if (n == 2 || n == 0) return;

        for (int i = 0; i < hl; i++) {
            st.push(q.remove());
        }
        for (int i = 0; i < hl; i++) {
            q.add(st.pop());
        }
        for (int i = 0; i < hl; i++) {
            q.add(q.remove());
        }

        for (int i = 0; i < hl; i++) {
            st.push(q.remove());
        }
        for (int i = 0; i < hl; i++) {
            q.add(st.pop());
            q.add(q.remove());
        }
    } // GFG Interleave the First Half of the Queue with Second Half

    static void question6Sir (Queue <Integer> q) {
        // code here
        int n = q.size();
        Stack <Integer> st = new Stack <>();
        int hl = n/2;

        if (n == 2 || n == 0) return;

        for (int i = 0; i < hl; i++) { // 5 6 7 8
            st.push(q.remove());
        }
        for (int i = 0; i < hl; i++) { // 5 6 7 8 4 3 2 1
            q.add(st.pop());
        }
//        for (int i = 0; i < hl; i++) { //
//            q.add(q.remove());
//        }
        for (int i = 0; i < hl; i++) { // 4 3 2 1
            st.push(q.remove());
        }
        for (int i = 0; i < hl; i++) { // 8 4 7 3 6 2 5 1
            q.add(st.pop());
            q.add(q.remove());
        }
        for (int i = 0; i < n; i++) {
            st.push(q.remove());
        }
        for (int i = 0; i < n; i++) {
            q.add(st.pop());
        }
    } // GFG Interleave the First Half of the Queue with Second Half

    static void main(String[] args) throws Exception{
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);

//        question1(q);
        System.out.println(q); // [6, 5, 4, 3, 2, 1]

//        question2(q,2);
//        System.out.println(q); // [2, 1, 3, 4, 5, 6]

//        question2Sir(q,2);
//        System.out.println(q); // [2, 1, 3, 4, 5, 6]
//
        int arr[] = {-8, 2, 3, -6, 1};
        int k = 2;
        List<Integer> ans = question5(arr, k);
        System.out.println(ans); // [-8, 0, -6, -6]

        question6(q);
        System.out.println(q); // [1, 5, 2, 6, 3, 7, 4, 8]

//        question6Sir(q);
//        System.out.println(q); // [1, 5, 2, 6, 3, 7, 4, 8]
    }

}
