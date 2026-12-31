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

      Encode a tree to a single string

     两种做法
    DFS
中左右
     "1,2,null,null,3,null,null,4,null,null,5,null,null,"
   

*/
public class Codec {
    
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        dfs(root,sb);
        sb.setLength(sb.length() - 1);    
        return sb.toString();
    }
    
    private void dfs(TreeNode root, StringBuilder sb){
        //Base case
        if(root == null){
            sb.append("null,");
            return;
        }
        sb.append(root.val + ","); 
        dfs(root.left,sb);
        dfs(root.right,sb);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        //Base case
        if(data == null){
            return null;
        }
        String[] parts = data.split(",");
        //root left right
        return build(parts);
    }
    private int index =0;
    private TreeNode build(String[]parts){
        //boundry check 
        if(index >= parts.length){
            return null;
        }
        String current = parts[index];
        index = index +1;
        //Base case check / leaf node check
        if(current.equals("null")){
            return null;
        }
        TreeNode root = new TreeNode(Integer.parseInt(current));
        root.left = build(parts);
        root.right = build(parts);
        return root;
        
    }

}
