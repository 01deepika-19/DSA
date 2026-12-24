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

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        StringBuilder seq1 =  new StringBuilder();
        StringBuilder seq2 = new StringBuilder();
        
        preorderTraversal(root,seq1);
        preorderTraversal(subRoot,seq2);

        return seq1.toString().contains(seq2.toString());
    }

    public void preorderTraversal(TreeNode root,StringBuilder sb){
        if(root == null){
            sb.append(",#,");
            return ;
        }

        sb.append(",").append(root.val).append(",");
        preorderTraversal(root.left,sb);
        preorderTraversal(root.right,sb);
    }
}