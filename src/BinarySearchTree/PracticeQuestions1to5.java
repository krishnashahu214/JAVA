package BinarySearchTree;

import java.lang.reflect.Array;
import java.sql.SQLOutput;
import java.util.*;

public class PracticeQuestions1to5 {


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

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if ((root.val > p.val && root.val < q.val) || (root.val > q.val && root.val < p.val)) return root;
        if (p.val < root.val && q.val < root.val) return lowestCommonAncestor(root.left, p, q);
        if (p.val > root.val && q.val > root.val) return lowestCommonAncestor(root.right, p, q);
        if (root == p) return p;
        if (root == q) return q;
        return null;
    } // LeetCode question no. 235. Lowest Common Ancestor of a Binary Search Tree


    public static void inorderTraversal (TreeNode root, List<TreeNode> arr) {
        if (root == null) return;
        inorderTraversal(root.left, arr);
        arr.add(root);
        inorderTraversal(root.right, arr);
    }
    public static TreeNode[] inorderPredecessorAndSuccessor (TreeNode root, TreeNode key) {
        List<TreeNode> arr = new ArrayList<>();
        inorderTraversal(root, arr);
        TreeNode ans[] = new TreeNode[2];

        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i) == key) {
                if (i > 0) ans[0] = arr.get(i-1);
                if (i < arr.size()-1) ans[1] = arr.get(i+1);
                break;
            }
        }
        return ans;
    }


    static TreeNode pred = null;
    static TreeNode succ = null;
    static Boolean flag = false;
    public static void inorderPredecessorAndSuccessorBetterApproach (TreeNode root, TreeNode key) {
        if (root == null) return;
        inorderPredecessorAndSuccessorBetterApproach(root.left, key);
        if (root == key) flag = true;
        else if (!flag) pred = root;
        else if (succ == null) {
            succ = root;
        }
        inorderPredecessorAndSuccessorBetterApproach(root.right, key);
    }
    public static void ans (TreeNode root, TreeNode key) {
        pred = null;
        succ = null;
        flag = false;
        inorderPredecessorAndSuccessorBetterApproach(root, key);
        System.out.println("Predecessor : "+pred);
        System.out.println("Successor : "+succ);
    } // Call this function (start)


    public static void inorderPredecessorAndSuccessorBestApproach (TreeNode root, TreeNode key) {
        TreeNode predTemp = null;
        TreeNode succTemp = null;

        while (root!=null) {
            if (root == key) {
                if (root.left!=null) predTemp = root.left;
                if (root.right!=null) succTemp = root.right;
                break;
            }
            else if (key.val < root.val) {
                succTemp = root;
                root = root.left;
            }
            else if (key.val > root.val) {
                predTemp = root;
                root = root.right;
            }
        }

        while (predTemp!=null && predTemp.right!=null) predTemp = predTemp.right;
        while (succTemp!=null && succTemp.left!=null) succTemp = succTemp.left;

        System.out.println("Predecessor : "+predTemp);
        System.out.println("Successor : "+succTemp);
    } // Best approach


    static TreeNode temp = null;
    public boolean isValidBST2(TreeNode root) {
        if (root == null) return true;
        boolean check1 = isValidBST2(root.left);
        if (!check1) return false;
        if (temp == null) temp = root;
        else if (temp.val >= root.val) return false;
        temp = root;
        boolean check2 = isValidBST2(root.right);
        return check2;
    }

    public boolean isValidBST(TreeNode root) {
        temp = null;
        return isValidBST2(root);
    } // LeetCode question no. 98. Validate Binary Search Tree

    public boolean isValidBST21(TreeNode root, TreeNode temp2 []) {
        if (root == null) return true;
        boolean check1 = isValidBST21(root.left, temp2);
        if (!check1) return false;
        if (temp2[0] == null) temp2[0] = root;
        else if (temp2[0].val >= root.val) return false;
        temp2[0] = root;
        boolean check2 = isValidBST21(root.right, temp2);
        return check2;
    }

    public boolean isValidBSTWithoutUsingGlobalVariable(TreeNode root) {
        TreeNode temp2 [] = new TreeNode[1];
        return isValidBST21(root, temp2);
    } // The same code as above just without using global variable



    public static TreeNode createBst(int[] nums, int st, int end) {
        if (st > end) return null;
        int mid = st + (end-st)/2;
        TreeNode curr = new TreeNode (nums[mid]);
        curr.left = createBst(nums, st, mid-1);
        curr.right = createBst(nums, mid+1, end);
        return curr;
    }

    public TreeNode sortedArrayToBST(int[] nums) {
        return createBst(nums, 0, nums.length-1);
    }// LeetCode question no. 108. Convert Sorted Array to Binary Search Tree


    public static void findAns (TreeNode root, int [] ka) {
        if (root == null) return;
        findAns(root.left, ka);
        ka[0]--;
        if (ka[0] == 0){
            ka[1] = root.val;
            return;
        }
        findAns(root.right, ka);
    }

    public static int kthSmallest(TreeNode root, int k) {
        int [] ka = {k, 0};
        findAns(root, ka);
        return ka[1];
    } // LeetCode question no. 230. Kth Smallest Element in a BST




    public static TreeNode solveIt (ListNode head, ListNode tail) {
        if (tail == head) return null;
        ListNode curr = head;
        ListNode frwd = head;
        while (frwd!=tail && frwd.next!=tail ) {
            frwd = frwd.next.next;
            curr = curr.next;
        }
        TreeNode root = new TreeNode (curr.val);
        root.left = solveIt (head, curr);
        root.right = solveIt (curr.next, tail);
        return root;
    } // Best approach

    public TreeNode sortedListToBST(ListNode head) {
        return solveIt(head, null);
    } // LeetCode question no. 109. Convert Sorted List to Binary Search Tree

    public static TreeNode createBst(List <Integer> nums, int st, int end) {
        if (st > end) return null;
        int mid = st + (end-st)/2;
        TreeNode curr = new TreeNode (nums.get(mid));
        curr.left = createBst(nums, st, mid-1);
        curr.right = createBst(nums, mid+1, end);
        return curr;
    }

    public TreeNode sortedListToBST2(ListNode head) {
        ListNode temp = head;
        List <Integer> nums = new ArrayList <>();
        while (temp!=null) {
            nums.add(temp.val);
            temp = temp.next;
        }
        return createBst(nums, 0, nums.size()-1);
    } // Good approach

    public static TreeNode createBst2(int[] nums, int st, int end) {
        if (st > end) return null;
        int mid = st + (end-st)/2;
        TreeNode curr = new TreeNode (nums[mid]);
        curr.left = createBst(nums, st, mid-1);
        curr.right = createBst(nums, mid+1, end);
        return curr;
    }

    public TreeNode sortedListToBST3(ListNode head) {
        ListNode temp = head;
        int n = 0;
        while (temp!=null) {
            temp = temp.next;
            n++;
        }
        int [] nums = new int [n];
        temp = head;
        int i = 0;
        while (temp!=null) {
            nums[i++] = temp.val;
            temp = temp.next;
        }
        return createBst2(nums, 0, nums.length-1);
    } // Better approach



    public static int i = 0;
    public static TreeNode createBST(int []in, int []pr, int st, int end) {
        if (st > end) return null;
        TreeNode curr = new TreeNode (pr[i++]);
        int j = st;
        while (j <= end && in[j] != curr.val) j++;
        curr.left = createBST(in, pr, st, j-1);
        curr.right = createBST(in, pr, j+1, end);
        return curr;
    } // Bad approach
    public TreeNode bstFromPreorder(int[] preorder) {
        i = 0;
        int n = preorder.length;
        int [] inorder = new int[n];
        for (int k = 0 ; k < n; k++) {
            inorder[k] = preorder[k];
        }
        Arrays.sort(inorder);
        return createBST(inorder, preorder, 0, n-1);
    } // LeetCode question no. 1008. Construct Binary Search Tree from Preorder Traversal

    public static TreeNode insertIntoBST (TreeNode root, int val) {
        if (root == null) return new TreeNode (val);

        else if (val < root.val) {
            root.left = insertIntoBST(root.left, val);
        }

        else if (val > root.val) {
            root.right = insertIntoBST(root.right, val);
        }

        return root;
    }
    public TreeNode bstFromPreorder2(int[] preorder) {
        TreeNode root = new TreeNode (preorder[0]);
        for (int i = 1; i < preorder.length; i++) {
            root = insertIntoBST(root, preorder[i]);
        }
        return root;
    } // Best approach

    static void main(String[] args) {
    }
}
