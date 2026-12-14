package BinaryTree;

import java.util.ArrayList;
import java.util.List;

public class MorrisTraversal {

      public class TreeNode {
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

    public List<Integer> inorderTraversal(TreeNode root) {
        TreeNode curr = root;
        List<Integer> ans = new ArrayList<>();
        while (curr != null) {
            if (curr.left != null) { // find predeccesor
                TreeNode pred = curr.left;
                while (pred.right!=null && pred.right!=curr) {
                    pred = pred.right;
                }
                if (pred.right == null) { // connect predeccesor with current
                    pred.right = curr;
                    curr = curr.left;
                }
                if (pred.right == curr) { // unlink predeccesor and current
                    ans.add(curr.val);
                    curr = curr.right;
                    pred.right = null;
                }
            }
            else { // curr.left == null, no predeccesor
                ans.add(curr.val);
                curr = curr.right;
            }
        }
        return ans;
    } // LeetCode question no. 94. Binary Tree Inorder Traversal
    // Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]
    // Output: [4,2,6,5,7,1,3,9,8]
}
