package BinarySearchTree;

import com.sun.source.tree.Tree;

import java.util.*;

public class PracticeQuestions6to10 {

    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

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


    public static int total = 0;
    public static void findSum (TreeNode root) {
        if (root == null) return;
        total += root.val;
        findSum(root.left);
        findSum(root.right);
    }
    public static void solveBST (TreeNode root) {
        if (root == null) return;
        solveBST (root.left);
        int temp = root.val;
        root.val = total;
        total -= temp;
        solveBST (root.right);
    }
    public TreeNode convertBST(TreeNode root) {
        total = 0;
        findSum(root);
        solveBST(root);
        return root;
    } // LeetCode question no. 538. Convert BST to Greater Tree


    public static int total2 = 0;
    public static void solveBST2 (TreeNode root) {
        if (root == null) return;
        solveBST2(root.right);
        total2 += root.val;
        root.val = total2;
        solveBST2(root.left);
    }
    public TreeNode convertBST2(TreeNode root) {
        total2 = 0;
        solveBST2(root);
        return root;
    } // Better approach


    public static int min = Integer.MAX_VALUE;
    public static TreeNode prev = null;
    public static void solve (TreeNode root) {
        if (root == null) return;
        solve (root.left);
        if (prev != null) {
            int ans = Math.abs(prev.val - root.val);
            if (ans < min) min = ans;
        }
        prev = root;
        solve (root.right);
    }
    public int minDiffInBST(TreeNode root) {
        min = Integer.MAX_VALUE;
        prev = null;
        solve (root);
        return min;
    } // LeetCode question no. 783. Minimum Distance Between BST Nodes,k000a



    public static void mergeSort (List<Integer> a, List<Integer> b, List<Integer> ans) {
        int i = 0, j = 0;
        while (i < a.size() && j < b.size()) {
            int f = a.get(i);
            int s = b.get(j);
            if (f < s) {
                ans.add(f);
                i++;
            }
            else {
                ans.add(s);
                j++;
            }
        }
        while (i < a.size()) {
            ans.add(a.get(i));
            i++;
        }
        while (j < b.size()) {
            ans.add(b.get(j));
            j++;
        }
    }
    public static void inorderTraversal(TreeNode root, List<Integer> a) {
        TreeNode curr = root;
        while (curr != null) {
            if (curr.left != null) {
                TreeNode pred = curr.left;
                while (pred.right!=null && pred.right!=curr) pred = pred.right;
                if (pred.right == null) {
                    pred.right = curr;
                    curr = curr.left;
                }
                if (pred.right == curr) {
                    a.add(curr.val);
                    pred.right = null;
                    curr = curr.right;
                }
            }
            else {
                a.add(curr.val);
                curr = curr.right;
            }
        }
    }
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        List<Integer> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();

        inorderTraversal(root1, a);
        inorderTraversal(root2, b);

        mergeSort(a, b, ans);

        return ans;
    } // LeetCode question no. 1305. All Elements in Two Binary Search Trees




    public static void reversMorrisTraversal (TreeNode root) {
        TreeNode curr = root;
        List <Integer> ans = new ArrayList<>();
        while (curr != null) {
            if (curr.right!=null) {
                TreeNode pred = curr.right;
                while (pred.left!=null && pred.left!=curr) pred = pred.left;
                if (pred.left == null) {
                    pred.left = curr;
                    curr = curr.right;
                }
                if (pred.left == curr) {
                    ans.add(curr.val);
                    curr = curr.left;
                    pred.left = null;
                }
            }
            else {
                ans.add(curr.val);
                curr = curr.left;
            }
        }
    } // Right Root Left



    public TreeNode trimlow(TreeNode root, int low) {
        if (root.val < low) {
            if (root.right == null) return null;
            return trimlow (root.right, low);
        }
        if (root.left != null) {
            root.left = trimlow(root.left, low);
        }
        return root;
    }
    public TreeNode trimhi(TreeNode root, int high) {
        if (root.val > high) {
            if (root.left == null) return null;
            return trimhi (root.left, high);
        }
        if (root.right != null) {
            root.right = trimhi(root.right, high);
        }
        return root;
    }
    public TreeNode trimBST(TreeNode root, int low, int high) {
        TreeNode root1 = trimlow(root, low);
        TreeNode root2 = trimhi(root1, high);

        return root2;
    } // LeetCode question no. 669. Trim a Binary Search Tree


    static void main(String[] args) {
        char nums[][] = {{'*', '*', '.', '.'},
                {'*', '*', '.', '.'},
                {'*', '*', '.', '.'},
                {'*', '*', '.', '.'},
        };

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0 ; j < nums[0].length; j++) {
                System.out.print(nums[i][j] + " ");
            }
            System.out.println();
        }

    }
}
