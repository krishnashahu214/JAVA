package Stack;

import java.util.Scanner;
import java.util.Stack;

public class basicQuestions {

    static Stack<Integer> copyElements (Stack <Integer> st) {
        Stack <Integer> ans = new Stack<>();
        while (!st.isEmpty()) {

//            int i = st.peek();
//            ans.push(i);
//            st.pop();

            /// Instead of writing three lines of code as above you can write it in one line as shown below

            ans.push(st.pop());

        }

        Stack <Integer> ans2 = new Stack<>();
        while (!ans.isEmpty()) {

//            int i = ans.peek();
//            ans2.push(i);
//            ans.pop();

            /// Instead of writing three lines of code as above you can write it in one line as shown below

            ans2.push(ans.pop());

        }
        return ans2;
    } // Copy all thw elements of the stack given into another stack and return it

    static void InsertAtBottom (Stack <Integer> st, int value) {
        Stack <Integer> buffer = new Stack<>();
        while (st.size() > 0) { // !st.isEmpty()
            buffer.push(st.pop());
        }
        st.push(value);
        while (buffer.size() > 0) { // !buffer.isEmpty()
            st.push(buffer.pop());
        }
    }

    static void InsertAtIndex (Stack <Integer> st, int value, int index) {
        Stack <Integer> buffer = new Stack<>();
        while (st.size() > index) { // !st.isEmpty()
            buffer.push(st.pop());
        }
        st.push(value);
        while (buffer.size() > 0) { // !buffer.isEmpty()
            st.push(buffer.pop());
        }
    }

    static void displayStack (Stack <Integer> st) {
        Stack <Integer> temp = new Stack<>();
        while (st.size() > 0) {
            temp.push(st.pop());
        }
        while (temp.size() > 0) {
            int x = temp.pop();
            System.out.print(x + " ");
            st.push(x);
        }
        System.out.println();
    } // Display Stack using another stack

    static void displayStack2 (Stack <Integer> st) {
        int n = st.size();
        int arr[] = new int [n];
        for (int i = n-1; i >= 0; i--) {
            arr[i] = st.pop();
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
            st.push(arr[i]);
        }
        System.out.println();
    } // Display Stack using another array

    static void displayStack3 (Stack <Integer> st) {
        if (st.isEmpty()) return;

        int val = st.pop();
        displayStack3(st);

        System.out.print(val + " ");
        st.push(val);
    } // Display Stack recursively

    static void displayStack1Reverse (Stack <Integer> st) {
        if (st.isEmpty()) return; // st == 0

        int top = st.pop();
        System.out.print(top + " ");

        displayStack3(st);
        st.push(top);

    } // Display reverse Stack recursively

    static void insertAtBottomRecursion (Stack <Integer> st, int val) {
        if (st.isEmpty()) {
            st.push(val);
            return;
        }
        int top = st.pop();
        insertAtBottomRecursion(st, val);
        st.push(top);
    } // Insert at bottom recursively // T.C. = O(n), S.C. = O(n)

    static void deleteAtBottom (Stack <Integer> st) {
        Stack <Integer> rt = new Stack <>();
        while (st.size() > 1) {
            rt.push(st.pop());
        }
        st.pop();
        while (!rt.isEmpty()) {
            st.push(rt.pop());
        }

    }

    static void deleteAtIndex (Stack <Integer> st, int index) {
        Stack <Integer> rt = new Stack <> ();
        while (st.size() > index+1) {
            rt.push(st.pop());
        }
        st.pop();
        while (!rt.isEmpty()) {
            st.push(rt.pop());
        }
    }

    static void reverseStack (Stack <Integer> st) {
        Stack <Integer> rt = new Stack<>();
        Stack <Integer> at = new Stack<>();

//        System.out.println(st);
        while (!st.isEmpty()) {
            rt.push(st.pop());
        }

//        System.out.println(rt);
        while (!rt.isEmpty()) {
            at.push(rt.pop());
        }

//        System.out.println(at);
        while (!at.isEmpty()) {
            st.push(at.pop());
        }

//        System.out.println(st);
    } // Reverse stack iteratively

    static void reverseStackRecursively (Stack <Integer> st) {
        if (st.size()==1) return; // st == 0

        int top = st.pop();
//        System.out.print(top + " ");

        reverseStackRecursively(st);
        insertAtBottomRecursion(st, top);

    } // Display reverse Stack recursively

    static void main(String[] args) {

        Stack <Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the number of the elements : ");
//        int n = sc.nextInt();
//        for (int i = 1; i <= n; i++){
//            System.out.printf("Enter the %d element : ", i);
//            st.push(sc.nextInt());
//        }
//
//        System.out.println(st.pop()); // Pop operation also contains the value of the topmost element
//        System.out.println("The original stack : "+st);
//
//        Stack <Integer>ans = copyElements(st);
//        System.out.println("The copied stack : "+ans);

        InsertAtBottom(st, 100);
//        System.out.println(st);

        InsertAtIndex(st, 67, 3);
//        System.out.println(st);

//        displayStack(st);
//        displayStack2(st);

        insertAtBottomRecursion(st, 9);
        displayStack3(st);
        System.out.println();
//        displayStack1Reverse(st);

//        deleteAtBottom(st);
//        deleteAtIndex(st, 1);
//        reverseStack(st);
        reverseStackRecursively(st);
        System.out.println();
        displayStack(st);
    }
}
