package BinarySearchTree;

import com.sun.source.tree.Tree;
import java.util.*;

public class PracticeQuestionsPart1 {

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


    public static TreeNode searchBST(TreeNode root, int val) {
        if (root == null || root.val == val) return root;
        if (val > root.val) return searchBST(root.right, val);
        return searchBST(root.left, val);
    } // LeetCode question no. 700. Search in a Binary Search Tree


    public static TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) {
            TreeNode temp = new TreeNode(val);
            return temp;
        }
        if (val > root.val) {
            TreeNode curr = insertIntoBST(root.right, val);
            root.right = curr;
            return root;
        }
        TreeNode curr = insertIntoBST(root.left, val);
        root.left = curr;
        return root;
    } // LeetCode question no. 701. Insert into a Binary Search Tree

    public static TreeNode insertIntoBSTSir(TreeNode root, int val) {
        if (root == null) return new TreeNode(val);

        // Insertion
        if (root.val>val) {
            if (root.left==null) root.left = new TreeNode(val);
            else insertIntoBSTSir(root.left, val);
        }

        else {
            if (root.right==null) root.right = new TreeNode(val);
            else insertIntoBSTSir(root.right, val);
        }

        return root;
    }


    public void recoverTree(TreeNode root) {
        TreeNode curr = root;
        TreeNode prev = null;
        TreeNode pprev = null;
        List <TreeNode> li = new ArrayList<>();

        while (curr != null) {
            if (curr.left != null) {
                TreeNode pred = curr.left;
                while (pred.right != null && pred.right != curr ) {
                    pred = pred.right;
                }
                if (pred.right == null) {
                    pred.right = curr;
                    curr = curr.left;
                }
                else {
                    pred.right = null;
                    if (prev != null && pprev != null) {
                        if (prev.val < curr.val && prev.val < pprev.val) li.add(prev);
                        if (prev.val > curr.val && prev.val > pprev.val) li.add(prev);
                    }
                    else if (prev != null) {
                        if (prev.val > curr.val) li.add(prev);
                    }
                    pprev = prev;
                    prev = curr;
                    curr = curr.right;
                }
            }
            else {
                if (prev != null && pprev != null) {
                    if (prev.val < curr.val && prev.val < pprev.val) li.add(prev);
                    if (prev.val > curr.val && prev.val > pprev.val) li.add(prev);
                }
                else if (prev != null) {
                    if (prev.val > curr.val) li.add(prev);
                }
                pprev = prev;
                prev = curr;
                curr = curr.right;
            }
        }
        if (prev.val < pprev.val) li.add(prev);

        TreeNode fs = li.get(0);
        TreeNode sd = li.get(li.size()-1);
        int temp = fs.val;
        fs.val = sd.val;
        sd.val = temp;
    } // LeetCode question no. 99. Recover Binary Search Tree // pprev means previous previous


    static void main(String[] args) {

    }
}
