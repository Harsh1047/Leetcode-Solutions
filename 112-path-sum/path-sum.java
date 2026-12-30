/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return helper(targetSum, root);
    }
    boolean helper(int target, TreeNode root){
        if(root == null) return false;
        if (root.left == null && root.right == null) {
            return target == root.val;
        }
        return helper(target - root.val, root.left) || helper(target - root.val, root.right);
    }
}