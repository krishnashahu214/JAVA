package BinaryTree;

public class binaryTreeImplementation {

    public static class Node {
        int val;
        Node left;
        Node right;

        Node (int val) {
            this.val = val;
        }
    }

    static void printTreeSir (Node root) {
        if (root == null) return;
        System.out.print(root.val + " -> ");
        if (root.left != null) System.out.print(root.left.val + " ");
        if (root.right != null) System.out.print(root.right.val + " ");
        System.out.println();
        printTreeSir(root.left);
        printTreeSir(root.right);
    }

    static void printTree (Node curr) {
        if (curr == null) return;
        System.out.print(curr.val + " -> ");
        if (curr.left == null) System.out.print("null, ");
        else System.out.print(curr.left.val + ", ");
        if (curr.right == null) System.out.println("null ");
        else System.out.println(curr.right.val + " ");
        printTree(curr.left);
        printTree(curr.right);
    }

    static void main(String[] args) {

        Node root = new Node(2);
        Node a = new Node(4);
        Node b = new Node(10);
        root.left = a;
        root.right = b;
        Node c = new Node(6);
        Node d = new Node(5);
        a.left = c;
        a.right = d;
        Node e = new Node(11);
        b.right = e;
        printTree(root);
        /*
        2 -> 4, 10
        4 -> 6, 5
        6 -> null, null
        5 -> null, null
        10 -> null, 11
        11 -> null, null
        */
        printTreeSir(root);
        /*
        2 -> 4 10
        4 -> 6 5
        6 ->
        5 ->
        10 -> 11
        11 ->
        */
    }
}
