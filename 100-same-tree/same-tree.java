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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        ArrayList<Integer> ar1 = new ArrayList<>();    
        ArrayList<Integer> ar2 = new ArrayList<>();
        inorder(ar1, p); inorder(ar2, q);
        if(ar1.size()!=ar2.size()) return false;
        for(int i=0;i<ar1.size();i++) if (!Objects.equals(ar1.get(i), ar2.get(i))) return false;
        return true;  
    }
    void inorder(ArrayList<Integer> arl, TreeNode root){
        if(root == null){
            arl.add(null);
            return;
        }    
        arl.add(root.val);
        inorder(arl, root.left);
        inorder(arl, root.right);
    }
}