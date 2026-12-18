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
    /*
    
    Post Order:

    1
        2
      3 2  4 1
    5  1


longest path between any two nodes :

It can be leftSubtree + rightSubtree  or max(left, right) + 1
    5->3->2->1

    5->3->2->4
    
    5 

    O(n)
    O(h)
    */
    private int max = Integer.MIN_VALUE;
    public int diameterOfBinaryTree(TreeNode root) {
         if(root == null){
            return 0;
         }
         dfs(root);
         return max;
    }
    private int dfs(TreeNode node){
        if(node == null){
            return 0;
        }
        int left = dfs(node.left);
        int right = dfs(node.right);   
        max = Math.max(max,left + right);
        return 1 + Math.max(left,right); 
    }

}
