package BinaryTree;

public class preorderInorderPostorder {

    public static class Node {
        int val;
        Node left;
        Node right;

        Node (int val) {
            this.val = val;
        }
    }

    static void preorderTraversal (Node root) {
        if (root == null) return;
        System.out.print(root.val + " ");
        preorderTraversal(root.left);
        preorderTraversal(root.right);
    }

    static void inorderTraversal (Node root) {
        if (root == null) return;
        inorderTraversal(root.left);
        System.out.print(root.val + " ");
        inorderTraversal(root.right);
    }

    static void postorderTraversal (Node root) {
        if (root == null) return;
        postorderTraversal(root.left);
        postorderTraversal(root.right);
        System.out.print(root.val + " ");
    }

    static void question (Node root, int n, int count) {
        if (root == null) return;
        if (count == n) {
            System.out.print(root.val + " ");
            return;
        }
        question(root.left, n, count+1);
        question(root.right, n, count+1);
    } // Print elements of nth level

    static void questionSir (Node root, int n) {
        if (root == null) return;
        if (n == 1) {
            System.out.print(root.val + " ");
            return;
        }
        questionSir(root.left, n-1);
        questionSir(root.right, n-1);
    } // Print elements of nth level

    static int height (Node root) {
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
        preorderTraversal(root); // 1 2 4 5 3 6
        System.out.println();
        inorderTraversal(root); // 4 2 5 1 3 6
        System.out.println();
        postorderTraversal(root); // 4 5 2 6 3 1
        System.out.println();

        question(root, 1, 1); // 1
        question(root, 2, 1); // 2 3
        question(root, 3, 1); // 4 5 6
        System.out.println();

        questionSir(root, 1); // 1
        questionSir(root, 2); // 2 3
        questionSir(root, 3); // 4 5 6
        System.out.println();

        // OR
        int level = height(root);
        for (int i = 1; i <= level; i++) {
            questionSir(root, i);
        } // 1 2 3 4 5 6
        System.out.println();

        for (int i = 1; i <= level; i++) {
            question(root, i, 1);
        } // 1 2 3 4 5 6
        System.out.println();
    }
}
