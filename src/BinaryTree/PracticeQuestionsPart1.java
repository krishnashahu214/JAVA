package BinaryTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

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

    public static TreeNode buildTree (Integer arr []) {
        int n = arr.length;
        if (n == 0) return null;

        Queue<TreeNode> q = new LinkedList<>();
        TreeNode x = new TreeNode(arr[0]);
        q.add(x);
        int i = 1;
        while (!q.isEmpty() && i < n) {
            TreeNode curr = q.remove();
            if (arr[i] != null) {
                TreeNode y = new TreeNode(arr[i]);
                curr.left = y;
                q.add(y);
            }
            i++;
            if (i < n && arr[i] != null) {
                TreeNode z = new TreeNode(arr[i]);
                curr.right = z;
                q.add(z);
            }
            i++;
        }
        return x;
    }

    public static void printTree (TreeNode root) {
        if (root == null) return;
        System.out.print(root.val+ " -> ");
        if (root.left == null) System.out.print("null, ");
        else System.out.print(root.left.val + ", ");
        if (root.right == null) System.out.println("null ");
        else System.out.println(root.right.val + " ");
        printTree(root.left);
        printTree(root.right);
    }

    static int height (TreeNode root) {
        if (root == null || (root.left == null && root.right == null)) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    // T.C. = 1ms Beats 30.73%
    // S.C. = 45.38MB Beats 23.35%
    public static boolean isBalancedSir(TreeNode root) {
        if (root == null || (root.left == null && root.right == null)) return true;
        int lh = height(root.left);
        if (root.left != null) lh++;
        int rh = height(root.right);
        if (root.right != null) rh++;
        int d = lh - rh;
        if (d<0) d = -d;
        if (d>1) return false;
        return (isBalancedSir(root.left) && isBalancedSir(root.right));
    } // LeetCode question no. 110. Balanced Binary Tree

    // T.C. = 1ms Beats 30.73%
    // S.C. = 45.38MB Beats 41.74%
    public static boolean isBalanced(TreeNode root) {
        if (root == null || (root.left == null && root.right == null)) return true;
        int lh = height(root.left);
        int rh = height(root.right);
        if (root.left != null) lh++;
        if (root.right != null) rh++;
        if (Math.abs(lh - rh) > 1) return false;
        boolean left = isBalanced(root.left);
        boolean right = isBalanced(root.right);
        if (left == false || right == false) return false;
        return true;
    }

    // Most storage optimized code
    // T.C. = 1ms Beats 30.73%
    // S.C. = 45.38MB Beats 89.42%
    static int height2 (TreeNode root) {
        if (root == null ) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    public static boolean isBalanced2(TreeNode root) {
        if (root == null || (root.left == null && root.right == null)) return true;
        int lh = height2(root.left);
        int rh = height2(root.right);
        // if (root.left != null) lh++;
        // if (root.right != null) rh++;
        if (Math.abs(lh - rh) > 1) return false;
        boolean left = isBalanced2(root.left);
        if (left == false) return false;
        boolean right = isBalanced2(root.right);
        if (left == false || right == false) return false;
        return true;
    }


    public static int diameterOfBinaryTree(TreeNode root) {
        if (root == null || (root.left == null && root.right == null)) return 0;
        int leftHeight = diameterOfBinaryTree(root.left);
        int rightHeight = diameterOfBinaryTree(root.right);
        int mid = height(root.left) + height(root.right);
        if (root.left!=null) mid++;
        if (root.right!=null) mid++;
        return Math.max(mid, Math.max(leftHeight, rightHeight));
    } // LeetCode question no. 543. Diameter of Binary Tree


    public static boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false; // VIMP
        if (p.val != q.val) return false;
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    } // LeetCode question no. 100. Same Tree


    static void solve(TreeNode root, List<String> ans, String st) {
        if (root == null) return;
        if (root.left == null && root.right == null) {
            st += root.val;
            ans.add(st);
        }
        st += root.val + "->";
        solve(root.left, ans, st);
        solve(root.right, ans, st);
    }

    public static List<String> binaryTreePaths(TreeNode root) {
        List<String> ans = new ArrayList<>();
        solve(root, ans, "");
        return ans;
    } // // LeetCode question no. 257. Binary Tree Paths



    static boolean found = false;

    public static void path (TreeNode root, TreeNode p, List<TreeNode> arr1) {
        if (root == null) return;
        if (root == p) {
            arr1.add(root);
            found = true;
            return;
        }
        path(root.left, p, arr1);
        if (found){
            arr1.add(root);
            return;
        }
        path(root.right, p, arr1);
        if (found){
            arr1.add(root);
            return;
        }
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        List<TreeNode> arr1 = new ArrayList<>();
        List<TreeNode> arr2 = new ArrayList<>();
        path(root, p, arr1);
        found = false;
        path(root, q, arr2);
        found = false;

        for (int i = 0; i < arr1.size(); i++) {
            for (int j = 0; j < arr2.size(); j++) {
                if (arr1.get(i) == arr2.get(j)) {
                    return arr1.get(i);
                }
            }
        }
        return root;
    } // LeetCode question no. 236. Lowest Common Ancestor of a Binary Tree // Works fine, approach used is :- find the path from node to root then find the common node


    public static boolean contains(TreeNode root, TreeNode p) {
        if (root == null) return false;
        if (root == p) return true;
        return contains(root.left, p) || contains(root.right, p);
    }

    public static TreeNode lowestCommonAncestor2(TreeNode root, TreeNode p, TreeNode q) {
        if (p == root || q == root) return root;
        if (p == q) return p;
        boolean leftp = contains(root.left, p);
        boolean rightq = contains(root.right, q);
        if ((leftp && rightq) || (!leftp && !rightq)) return root;
        if (leftp && !rightq) return lowestCommonAncestor2(root.left, p, q);
        if (!leftp && rightq) return lowestCommonAncestor2(root.right, p, q);
        return null;
    } // Gives time limit exceeded error in larger test cases


    static void main(String[] args) {
        Integer arr [] = {4,-7,-3,null,null,-9,-3,9,-7,-4,null,6,null,-6,-6,null,null,0,6,5,null,9,null,null,-1,-4,null,null,null,-2};
        TreeNode ans = buildTree(arr);

//        printTree(ans);

//        System.out.println(diameterOfBinaryTree(ans)); // 8
//
//        Integer arr2 [] = {3,9,20,null,null,15,7};
//        TreeNode ans2 = buildTree(arr2);
//        System.out.println(isBalanced(ans2)); // true
//        System.out.println(isBalanced2(ans2)); // true
//        System.out.println(isBalancedSir(ans2)); // true


//        Integer arr3[] = {1,2,1};
//        Integer arr4[] = {1,1,2};
//        TreeNode r1 = buildTree(arr3);
//        TreeNode r2 = buildTree(arr4);
//        System.out.println(isSameTree(r1, r2)); // false


        Integer arr4[] = {1,2,3,null,5};
        TreeNode r3 = buildTree(arr4);
        System.out.println(binaryTreePaths(r3)); // [1->2->5, 1->3]


        Integer arr5[] = {3,5,1,6,2,0,8,null,null,7,4};
        TreeNode r4 = buildTree(arr5);
        TreeNode p = r4.left;
        TreeNode q = r4.right;
        System.out.println(lowestCommonAncestor(r4, p, q).val); // 3
        System.out.println(lowestCommonAncestor2(r4, p, q).val); // 3
    }
}
