package BinaryTree;

public class sizeMaxSumHeight {

    public static class Node {
        int val;
        Node left;
        Node right;

        Node (int val) {
            this.val = val;
        }
    }

    public static int size (Node root) {
        if (root == null) return 0;
        return 1 + size(root.left) + size(root.right);
    }

    public static int max (Node root) {
        if (root == null) return Integer.MIN_VALUE;
        return Math.max(root.val, Math.max(max(root.left), max(root.right)));
    }

    public static int sum (Node root) {
        if (root == null) return 0;
        return root.val + sum(root.left) + sum(root.right);
    }

    public static int height (Node root) {
        if (root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    } // Node based height

    public static int heightEdge (Node root) {
        // You can write this also instead of which it is written down
//        if (root == null) return 0;
//        if (root.left == null && root.right == null) return 0;

        if (root == null || (root.left == null && root.right == null)) return 0;
        return 1 + Math.max(heightEdge(root.left), heightEdge(root.right));
    } // Edge based height

    public static int product (Node root) {
        if (root == null) return 1;
        return root.val * product(root.left) * product(root.right);
    }

    public static int min (Node root) {
        if (root == null) return Integer.MAX_VALUE;
        return Math.min(root.val, Math.min(min(root.left), min(root.right)));
    }

    public static void printTree (Node root) {
        if (root == null) return;
        System.out.print(root.val+ " -> ");
        if (root.left == null) System.out.print("null, ");
        else System.out.print(root.left.val + ", ");
        if (root.right == null) System.out.println("null ");
        else System.out.println(root.right.val + " ");
        printTree(root.left);
        printTree(root.right);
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
        c.right = new Node(12);
        printTree(root);
        /* *
        2 -> 4, 10
        4 -> 6, 5
        6 -> null, 12
        12 -> null, null
        5 -> null, null
        10 -> null, 11
        11 -> null, null
        * */

        System.out.println(size(root)); // 7

        System.out.println(max(root)); // 12

        System.out.println(sum(root)); // 50

        System.out.println(height(root)); // 4

        System.out.println(heightEdge(root)); // 3

        System.out.println(product(root)); // 316800

        System.out.println(min(root)); // 2
    }
}
