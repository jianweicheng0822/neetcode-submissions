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
/*

*/
class Solution {
    private int previous = Integer.MIN_VALUE;
    private boolean output = true;
    public boolean isValidBST(TreeNode root) {
        if(root == null){
            return false;
        }
        dfs(root);
        return output;
    }
    private void dfs(TreeNode node){
        if(node == null){
            return;
        }
        dfs(node.left);
        if(previous < node.val){
            previous = node.val;
        }else{
            output = false;
        }
        dfs(node.right);
    }
}
