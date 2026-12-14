package BinaryTree;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class BFSandDFS {

    public static class Node {
        int val;
        Node left;
        Node right;

        Node (int val) {
            this.val = val;
        }
    }

    public static void breadthFirstSearchIterative (Node root) {
        if (root == null) return;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node curr = q.remove();
            System.out.print(curr.val + " ");
            if (curr.left != null) q.add(curr.left);
            if (curr.right != null) q.add(curr.right);
        }

    } // Used queue

    public static void breadthFirstSearchIterativeRecursive (Node root, int n) {
        if (root == null) return;
        if (n == 1) {
            System.out.print(root.val + " ");
            return;
        }
        breadthFirstSearchIterativeRecursive(root.left, n-1);
        breadthFirstSearchIterativeRecursive(root.right, n-1);
    }

    public static void depthFirstSearchIterative (Node root) {
        if (root == null) return;
        Stack <Node> st = new Stack<>();
        st.push(root);
        while (!st.isEmpty()) {
            Node curr = st.pop();
            System.out.print(curr.val + " ");
            if (curr.right != null) st.push(curr.right);
            if (curr.left != null) st.push(curr.left);
        }
    }

    public static void depthFirstSearchIterativeRecursive (Node root, int n) {
        if (root == null) return;
        if (n == 0) return;
        System.out.print(root.val + " ");
        depthFirstSearchIterativeRecursive(root.left, n-1);
        depthFirstSearchIterativeRecursive(root.right, n-1);
    }

    public static int height (Node root) {
        if (root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    static void main(String[] args) {
        Node root = new Node(1);
        Node a = new Node(2);
        Node b = new Node(3);
        root.left = a;
        root.right = b;
        Node c = new Node(4);
        Node d = new Node(5);
        a.left = c;
        a.right = d;
        Node e = new Node(6);
        b.right = e;

        breadthFirstSearchIterative(root); // 1 2 3 4 5 6
        System.out.println();

        int h = height(root);
        for (int i = 1; i <= h; i++) {
            breadthFirstSearchIterativeRecursive(root, i);
        }   // 1 2 3 4 5 6
        System.out.println();

        depthFirstSearchIterative(root); // 1 2 4 5 3 6
        System.out.println();

        int he = height(root);
        for (int i = 1; i <= he; i++) {
            depthFirstSearchIterativeRecursive(root, i);
            System.out.println();
        }   // 1
            // 1 2 3
            // 1 2 4 5 3 6
        System.out.println();
    }
}
