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
    int maxi = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        findPath(root);
        return maxi;
    }

    public int findPath(TreeNode root){
        if(root == null){return 0;}

        int leftp = Math.max(0,findPath(root.left));
        int rightp = Math.max(0,findPath(root.right));

        maxi = Math.max(maxi,root.val+leftp+rightp);

        return root.val + Math.max(leftp,rightp);
    }
}