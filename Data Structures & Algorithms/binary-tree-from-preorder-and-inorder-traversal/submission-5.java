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


  0   1   2     3     4   5
[ 1   3   6 ]   8   [ 10  14 ]
 start      middle        end


左边这段：从 start 到 middle - 1，即 0 到 2
右边这段：从 middle + 1 到 end，即 4 到 5


左边 ：  [1 3 6]    [0, 2]  
         [10 14 ]
*/
class Solution {
    private int index = 0;
    private Map<Integer, Integer> inorderPos;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if(preorder == null || inorder == null || preorder.length ==0 || inorder.length == 0){
            return null;
        }
        inorderPos = new HashMap<>();
        for(int i =0; i < inorder.length; i++){
          inorderPos.put(inorder[i], i);   
        }
        return build(preorder, 0, inorder.length-1);
    }
    private TreeNode build(int[]preorder, int start, int end){
        //Base case
        if(start > end){
            return null;
        }
        TreeNode root = new TreeNode(preorder[index]);
        int middle = inorderPos.get(preorder[index]);
        index = index+1;
        root.left = build(preorder, start, middle-1);
        root.right = build(preorder, middle+1, end);
        return root;
    }
}
