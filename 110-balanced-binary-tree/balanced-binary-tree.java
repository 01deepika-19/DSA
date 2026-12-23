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
    public boolean isBalanced(TreeNode root) {
        if (root == null){return true;}

        int lh = findH(root.left);
        int rh = findH(root.right);

        if(Math.abs(lh-rh) > 1){return false;}

        boolean left = isBalanced(root.left);
        boolean right = isBalanced(root.right);

        if(!left || !right){return false;}
        return true;
    }

    public static int findH(TreeNode node){
       if(node == null){return 0;}
       int lh = findH(node.left);
       int rh = findH(node.right);
       return 1+Math.max(lh,rh);
    }
}