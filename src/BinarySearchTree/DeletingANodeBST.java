package BinarySearchTree;

import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;

public class DeletingANodeBST {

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
        Queue<TreeNode> q = new LinkedList<>();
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


    // T.C. :- 0ms Beats 100%, S.C. :- 47.46MB Beats 56.54%
    private static void deleteTreeNode(TreeNode root, TreeNode prev) {
        if (prev.left == root) {
            if (root.left == null && root.right == null) {
                prev.left =  null;
            }
            else if (root.left == null && root.right != null) {
                prev.left = root.right;
            }
            else if (root.left != null && root.right == null) {
                prev.left = root.left;
            }
            else if (root.left != null && root.right != null) {
                TreeNode temp = root.left;
                prev.left = temp;
                while (temp.right!=null) temp = temp.right;
                temp.right = root.right;
            }
        }
        else if (prev.right == root) {
            if (root.left == null && root.right == null) {
                prev.right =  null;
            }
            else if (root.left == null && root.right != null) {
                prev.right = root.right;
            }
            else if (root.left != null && root.right == null) {
                prev.right = root.left;
            }
            else if (root.left != null && root.right != null) {
                TreeNode temp = root.left;
                prev.right = temp;
                while (temp.right!=null) temp = temp.right;
                temp.right = root.right;
            }
        }
    }

    private static TreeNode deleteRoot (TreeNode root) {
        TreeNode temp = new TreeNode(0);
        temp.right = root;
        deleteTreeNode(root, temp);
        return temp.right;
    }

    static TreeNode findingTreeNode (TreeNode root, TreeNode prev, int target) {
        if (root == null) return null;
        if (root.val == target) {
            if (root!=prev) {
                deleteTreeNode (root, prev);
                return prev;
            }
            else return deleteRoot(root);
        }
        if (target < root.val) {
            findingTreeNode(root.left, root, target);
            return prev;
        }
        else {
            findingTreeNode(root.right, root, target);
            return prev;
        }
    }


    // Better Approach
    // T.C. :- 0ms Beats 100%, S.C. :- 47.53MB Beats 37.01%
    static TreeNode deleteTreeNodeBetterApproach (TreeNode root, int target) {

        if (root == null) return null;
        if (target == root.val) {
            if (root.left==null && root.right == null) {
                return null;
            }
            else if (root.left != null && root.right == null) {
                return root.left;
            }
            else if (root.left == null && root.right != null) {
                return root.right;
            }
            else if (root.left != null && root.right != null) {
                TreeNode temp = root.left;
                while (temp.right != null) temp = temp.right;
                temp.right = root.right;
                return root.left;
            }
        }


        else if (target < root.val) {
            root.left = deleteTreeNodeBetterApproach(root.left, target);
        }
        else if (target > root.val) {
            root.right = deleteTreeNodeBetterApproach(root.right, target);
        }
        return root;
    }

    static void main(String[] args) {

    }
}
