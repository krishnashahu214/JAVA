package BinaryTree;

import java.util.*;

public class PracticeQuestionsPart2 {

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




    // T.C. = 0ms Beats 100.00%
    // S.C. = 42.87MB Beats 66.14%
    public static TreeNode invertTree(TreeNode root) {
        if (root == null) return root;
        TreeNode temp = root.right;
        root.right = root.left;
        root.left = temp;
        TreeNode a = invertTree(root.left);
        TreeNode b = invertTree(root.right);
        return root;
    } // LeetCode question no. 226. Invert Binary Tree

    // T.C. = 0ms Beats 100.00%
    // S.C. = 42.72MB Beats 83.04%
    public TreeNode invertTreeSir(TreeNode root) {
        if (root == null) return root;
        TreeNode r = root.right;
        TreeNode l = root.left;
        root.left = invertTreeSir(r);
        root.right = invertTreeSir(l);
        return root;
    }




    // T.C. = 1ms Beats 8.06%%
    // S.C. = 43.45MB Beats 71.19%%
    public static boolean isSymmetric(TreeNode root) {
        if (root == null || (root.left == null && root.right == null)) return true;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root.left);
        q.add(root.right);
        while (!q.isEmpty()) {
            TreeNode left = q.remove();
            TreeNode right = q.remove();
            if (left == null && right == null) continue;
            if (left == null || right == null) return false;
            if (left.val != right.val) return false;
            q.add(left.left);
            q.add(right.right);
            q.add(left.right);
            q.add(right.left);
        }
        return true;
    }  // LeetCode question no. 101. Symmetric Tree

    // T.C. = 0ms Beats 100.00%
    // S.C. = 43.58MB Beats 53.03%
    static TreeNode invert (TreeNode root) {
        if (root == null) return root;
        TreeNode l = root.left;
        TreeNode r = root.right;
        root.left = invert(r);
        root.right = invert(l);
        return root;
    }

    public static boolean check (TreeNode root, TreeNode ans) {
        if (root == null && ans == null) return true;
        if (root == null || ans == null) return false;
        if (root.val != ans.val) return false;
        return check (root.left, ans.left) && check (root.right, ans.right);
    }

    public static boolean isSymmetricSir(TreeNode root) {
        if (root == null || (root.left == null && root.right == null)) return true;
        root.left = invert(root.left);
        return check(root.left, root.right);
    }




    static int height (TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    static boolean solve (TreeNode root, List<Integer> l, int n) {
        if (root == null) return false;
        if (n == 1) {
            l.add(root.val);
            return true;
        }
        boolean a = solve (root.left, l, n-1);
        boolean b = solve (root.right, l, n-1);
        return a || b;
    }

    static boolean solve2 (TreeNode root, List<Integer> l, int n) {
        if (root == null) return false;
        if (n == 1) {
            l.add(root.val);
            return true;
        }
        boolean a = solve2 (root.right, l, n-1);
        boolean b = solve2 (root.left, l, n-1);
        return a || b;
    }

    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null ) return ans;
        if (root.right == null && root.left == null) {
            List<Integer> l = new ArrayList<>();
            l.add(root.val);
            ans.add(l);
            return ans;
        }
        int h = height(root);
        for (int i = 1; i <= h; i++) {
            List<Integer> l = new ArrayList<>();
            if (i % 2 != 0){
                if (solve(root, l, i)) ans.add(l);
            }
            else {
                if (solve2(root, l, i)) ans.add(l);
            }
        }
        return ans;
    }  // LeetCode question no. 103. Binary Tree Zigzag Level Order Traversal



    static void traverse (TreeNode root, int n, List<Integer> l) {
        if (root == null) return;
        if (n == 1) {
            l.add(root.val);
            return;
        }
        traverse(root.left, n-1, l);
        traverse(root.right, n-1, l);
    }

    static int height2 (TreeNode root) {
        if (root == null || (root.left == null && root.right == null)) return 0;
        return 1 + Math.max(height2(root.left), height2(root.right));
    }

    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) return ans;
        int h = height2(root) + 1;
        for (int i = 1; i <= h; i++) {
            List<Integer> l = new ArrayList<>();
            traverse(root, i, l);
            ans.add(l);
        }
        return ans;
    } // LeetCode question no. 102. Binary Tree Level Order Traversal



    // T.C. = 3ms Beats 29.13%
    // S.C. = 45.01MB Beats 98.58%
    static int curr = 0;

    static TreeNode solve (int[] preorder, int[] inorder, int st, int end) {
        if (st >= end) return null;
        int val = preorder[curr++];
        TreeNode t = new TreeNode (val);
        int i;
        for (i = st; i < end; i++) {
            if (inorder[i] == val) break;
        }
        t.left = solve(preorder, inorder, st, i);
        t.right = solve(preorder, inorder, i+1, end);
        return t;
    }

    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        curr = 0;
        return solve(preorder, inorder, 0, inorder.length);
    } // LeetCode question no. 105. Construct Binary Tree from Preorder and Inorder Traversal



    // T.C. = 3ms Beats 29.13%
    // S.C. = 45.44MB Beats 84.32%
    static TreeNode helper (int[] preorder, int prelo, int prehi, int[] inorder, int inlo, int inhi) {
        if (prelo > prehi) return null;
        TreeNode root = new TreeNode (preorder[prelo]);
        int i = inlo;
        while (inorder[i] != preorder[prelo]) i++;
        int leftsize = i - inlo;
        root.left = helper (preorder, prelo+1, prelo+leftsize, inorder, inlo, i-1);
        root.right = helper (preorder, prelo+leftsize+1, prehi, inorder, i+1, inhi);
        return root;
    }

    public TreeNode buildTreeSir(int[] preorder, int[] inorder) {
        int n = preorder.length;
        return helper(preorder, 0, n-1, inorder, 0, n-1);
    } // A little bit harder than previous



    // T.C. = 2ms Beats 64.36%
    // S.C. = 46.48MB Beats 38.36%
    static TreeNode helper2 (int[] preorder, int prelo, int prehi, int[] inorder, int inlo, int inhi, HashMap <Integer, Integer> mp) {
        if (prelo > prehi) return null;
        TreeNode root = new TreeNode (preorder[prelo]);
        int i = mp.get(preorder[prelo]);
        // while (inorder[i] != preorder[prelo]) i++;
        int leftsize = i - inlo;
        root.left = helper2 (preorder, prelo+1, prelo+leftsize, inorder, inlo, i-1, mp);
        root.right = helper2 (preorder, prelo+leftsize+1, prehi, inorder, i+1, inhi, mp);
        return root;
    }

    public static TreeNode buildTreeBetter(int[] preorder, int[] inorder) {
        int n = preorder.length;
        HashMap<Integer, Integer> mp = new HashMap <> ();
        for (int i = 0; i < n; i++) {
            mp.put(inorder[i], i);
        }
        return helper2(preorder, 0, n-1, inorder, 0, n-1, mp);
    }

    static void main(String[] args) {
//        Integer arr [] = {4,2,7,1,3,6,9};
//        TreeNode ans = buildTree(arr);
//        printTree(ans);
//        invertTree(ans);
//        printTree(ans);
//
//
//        Integer arr2 [] = {1,2,2,3,4,4,3};
//        TreeNode ans2 = buildTree(arr2);
//        System.out.println(isSymmetric(ans2)); // true
//        System.out.println(isSymmetricSir(ans2)); // true

        int preorder[] = {5, 4, 2, 1, 3, 6, 8, 7, 9};
        int inorder[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        TreeNode ans4 = buildTreeBetter(preorder, inorder);
        printTree(ans4);
    }
}
