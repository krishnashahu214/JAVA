package BinarySearchTree;

import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;

public class BSTTraversal {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static TreeNode buildTree (String arr []) {
        int n = arr.length;
        Queue <TreeNode> q = new LinkedList<>();
        int lrPointer = 0;
        TreeNode head = new TreeNode(Integer.parseInt(arr[lrPointer++]));
        q.add(head);

        while (lrPointer < n && !q.isEmpty()) {
            TreeNode curr = q.remove();
            TreeNode left = null;
            if (!Objects.equals(arr[lrPointer], "")) left = new TreeNode(Integer.parseInt(arr[lrPointer++]));
            else lrPointer++;
            TreeNode right = null;
            if (!Objects.equals(arr[lrPointer], "")) right = new TreeNode(Integer.parseInt(arr[lrPointer++]));
            else lrPointer++;
            curr.left = left;
            curr.right = right;
            if (left!=null) q.add(left);
            if (right!=null) q.add(right);
        }

        return head;
    }

    static void preorder(TreeNode root) {
        if (root == null) return;
        System.out.print(root.val+", ");
        preorder(root.left);
        preorder(root.right);
    }

    static void inorder(TreeNode root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.val+", ");
        inorder(root.right);
    }

    static void postorder(TreeNode root) {
        if (root == null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val+", ");
    }

    static void main(String[] args) {
        String arr [] = {"5","4","6","2","","","8","1","3","7","9"};
        TreeNode root = buildTree(arr);

        preorder(root);
        System.out.println();
        inorder(root);
        System.out.println();
        postorder(root);
        System.out.println();
    }
}
