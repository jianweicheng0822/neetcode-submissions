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
 * }s
 */

class Solution {
    /*
    BFS add right node first, and add left node 
    
    */
    public TreeNode invertTree(TreeNode root) {
        if(root == null){
            return null;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
    
        while(!q.isEmpty()){
            TreeNode node = q.poll();
            TreeNode temp = node.left; //3
            node.left = node.right;
            node.right = temp;
            if(node.right != null){
                q.offer(node.right);
              
            }
            if(node.left != null){
                q.offer(node.left);
             
            }
        }
        return root;
    }
}
