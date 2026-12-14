package BinaryTree;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class PracticeQuestionsPart4 {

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


    // T.C. = 0ms Beats 100.00%
    // S.C. = 43.88MB Beats 71.25%
    public void flattenSir2(TreeNode root) {
        TreeNode curr = root;
        while (curr!=null) {
            TreeNode pred = curr.left;
            if (pred!=null) {
                while (pred.right!=null) pred = pred.right;
                pred.right = curr.right;
                curr.right = curr.left;
                curr.left = null;
            }
            curr = curr.right;
        }
    } // best approach



    // T.C. = 0ms Beats 100.00%
    // S.C. = 43.83MB Beats 71.25%
    public void flattenSir(TreeNode root) {
        if (root == null) return;
        TreeNode left = root.left;
        TreeNode right = root.right;
        flattenSir(left);
        flattenSir(right);
        root.right = left;
        root.left = null;
        if (left == null) root.right = right;
        else {
            while (left.right!=null) left = left.right;
            left.right = right;
        }
    }



    // T.C. = 0ms Beats 100.00%
    // S.C. = 43.94MB Beats 53.12%
    static TreeNode f (TreeNode root) {
        if (root == null || (root.right==null&&root.left==null)) return root;
        if (root.left == null) {
            return f(root.right);
        }
        TreeNode temp = root.right;
        root.right = root.left;
        root.left = null;
        TreeNode curr = f(root.right);
        if(temp!=null) {
            curr.right = temp;
            curr = f(curr.right);
        }
        return curr;
    }

    public void flatten2(TreeNode root) {
        TreeNode temp = root;
        f(temp);
        return;
    }


    // T.C. = 1ms Beats 19.01%
    // S.C. = 44.01MB Beats 33.96%
    public void flatten(TreeNode root) {
        if (root == null) return;
        Stack <TreeNode> st = new Stack<>();
        st.push(root);
        TreeNode temp = new TreeNode(0);
        while (!st.isEmpty()) {
            TreeNode curr = st.pop();
            temp.right = curr;
            temp.left = null;
            if (curr.right!=null) st.push(curr.right);
            if (curr.left!=null) st.push(curr.left);
            temp = temp.right;
        }
    } // LeetCode question no. 114. Flatten Binary Tree to Linked List


    // T.C. = 71ms Beats 85.59%
    // S.C. = 114.11MB Beats 61.83%
    static TreeNode search(TreeNode root, int start) {
        if (root == null || root.val == start) return root;
        TreeNode a = search(root.left, start);
        if (a!= null && a.val == start) return a;
        TreeNode b = search(root.right, start);
        return b;
    }

    static TreeNode findParent(TreeNode curr, TreeNode root) {
        if (root == null ) return null;
        if (root.left==curr || root.right==curr) return root;
        TreeNode a = findParent(curr, root.left);
        if (a!= null) return a;
        TreeNode b = findParent(curr, root.right);
        return b;
    } // No need of this function this function takes O(n) to find parent in worst case, when parent does not exist.

    static void fillMap(HashMap <TreeNode, TreeNode> mp, TreeNode root) {
        if (root == null || (root.right==null && root.left==null)) return;
        if (root.right!=null) mp.put(root.right, root);
        if (root.left!=null) mp.put(root.left, root);
        fillMap(mp, root.left);
        fillMap(mp, root.right);
    } // Replaced the findParent function with this function

    public int amountOfTime(TreeNode root, int start) {
        TreeNode st = search(root, start);
        int count = 0;
        Queue<TreeNode> q1 = new LinkedList<>();
        HashMap<TreeNode, TreeNode> mp = new HashMap <>();
        fillMap(mp, root);
        q1.add(st);
        while (!q1.isEmpty()) {
            Queue <TreeNode> q2 = new LinkedList <>();
            count++;
            while(!q1.isEmpty()) {
                TreeNode curr = q1.remove();
                curr.val = Integer.MAX_VALUE;
                if (curr.right!=null && curr.right.val!=Integer.MAX_VALUE) q2.add(curr.right);
                if (curr.left!=null && curr.left.val!=Integer.MAX_VALUE) q2.add(curr.left);
                TreeNode parent = mp.get(curr);// findParent(curr, root);
                if (parent!=null && parent.val!=Integer.MAX_VALUE) q2.add(parent);
            }
            q1 = q2;
        }
        return count-1;
    } // LeetCode question no. 2385. Amount of Time for Binary Tree to Be Infected


    // T.C. = 127ms Beats 16.15%
    // S.C. = 128.03MB Beats 34.05%
    public int amountOfTimeSir(TreeNode root, int start) {
        HashMap <TreeNode, TreeNode> parent = new HashMap <>();
        HashMap <TreeNode, Integer> isVisited = new HashMap <>();
        fillMap(parent, root);
        TreeNode st = search(root, start);
        Queue <TreeNode> q = new LinkedList<>();
        q.add(st);
        isVisited.put(st, 0);
        while (!q.isEmpty()) {
            TreeNode curr = q.remove();
            int value = isVisited.get(curr);
            if (curr.left!=null && !isVisited.containsKey(curr.left)) {
                q.add(curr.left);
                isVisited.put(curr.left, value+1);
            }
            if (curr.right!=null && !isVisited.containsKey(curr.right)) {
                q.add(curr.right);
                isVisited.put(curr.right, value+1);
            }
            if (parent.get(curr)!=null && !isVisited.containsKey(parent.get(curr))) {
                q.add(parent.get(curr));
                isVisited.put(parent.get(curr), value+1);
            }
        }
        int max = -1;
        for (int v : isVisited.values()) {
            max = Math.max(max, v);
        }
        return max;
    } // Sir.s approach

    static void main(String[] args) {

    }
}
