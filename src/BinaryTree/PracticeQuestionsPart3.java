package BinaryTree;

import java.util.ArrayList;
import java.util.List;

public class PracticeQuestionsPart3 {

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

    static boolean solve (TreeNode root, int sum, int targetSum) {
        if (root == null) return false;
        sum += root.val;
        if (root.right == null && root.left == null && sum == targetSum) return true;
        return solve (root.left, sum, targetSum) || solve (root.right, sum, targetSum);
    }

    // T.C. = 0ms Beats 100.00%
    // S.C. = 44.70MB Beats 92.68%
    public static boolean hasPathSum(TreeNode root, int targetSum) {
        return solve(root, 0, targetSum);
    } // LeetCode question no. 112. Path Sum

    // T.C. = 0ms Beats 100.00%
    // S.C. = 44.52MB Beats 96.41%
    public static boolean hasPathSumSir(TreeNode root, int targetSum) {
        if (root == null) return false;
        if (root.left == null && root.right == null && root.val == targetSum) {
            return true;
        }
        return hasPathSumSir(root.left, targetSum-root.val) || hasPathSumSir(root.right, targetSum-root.val);
    }


    // T.C. = 1ms Beats 99.98%
    // S.C. = 45.20MB Beats 94.49%
    static void findPaths(TreeNode root, int sum, int targetSum, List<Integer> l, List<List<Integer>> ans) {
        if (root == null) return;
        l.add(root.val);
        sum += root.val;
        if (root.left == null && root.right == null && sum == targetSum) {
            List<Integer> temp = new ArrayList<>();
            for (var i : l) {
                temp.add(i);
            }
            ans.add(temp);
            l.removeLast();
            return;
        }
        findPaths(root.left, sum, targetSum, l, ans);
        findPaths(root.right, sum, targetSum, l, ans);
        l.removeLast();
    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList <>();
        List<Integer> l =  new ArrayList <>();
        findPaths(root, 0, targetSum, l, ans);
        return ans;
    } // LeetCode question no. 113. Path Sum II


    // T.C. = 1ms Beats 99.98%
    // S.C. = 44.70MB Beats 97.27%
    static void findPathsSir(TreeNode root, int targetSum, List<Integer> l, List<List<Integer>> ans) {
        if (root == null) return;
        if (root.left == null && root.right == null) {
            l.add(root.val);
            if (root.val == targetSum) {
                List<Integer> temp = new ArrayList<>();
                for (var i : l) {
                    temp.add(i);
                }
                ans.add(temp);
            }
            l.removeLast();
            return;
        }
        l.add(root.val);
        findPathsSir(root.left, targetSum-root.val, l, ans);
        findPathsSir(root.right, targetSum-root.val, l, ans);
        l.removeLast();
    }

    public List<List<Integer>> pathSumSir(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList <>();
        List<Integer> l =  new ArrayList <>();
        findPathsSir(root, targetSum, l, ans);
        return ans;
    }



    // T.C. = 18ms Beats 40.95%
    // S.C. = 45.06MB Beats 73.94%
    public static int noOfPaths(TreeNode root, long targetSum) {
        if (root == null) return 0;
        int count = 0;
        if (root.val == targetSum) count++;
        return count + noOfPaths(root.left, targetSum-root.val) + noOfPaths(root.right, targetSum-root.val);
    }

    public int pathSumS(TreeNode root, int targetSum) {
        if (root == null) return 0;
        int count = noOfPaths(root, (long)targetSum);
        count += (pathSumS(root.left, targetSum) + pathSumS(root.right, targetSum));
        return count;
    } // LeetCode question no. 437. Path Sum III

    static void main(String[] args) {

    }
}
