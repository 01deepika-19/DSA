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
    int tilt = 0;
    public int findTilt(TreeNode root) {
        findSum(root);
        return tilt;
    }
    public int findSum(TreeNode root){
        if(root == null){return 0;}

        int leftSum = findSum(root.left);
        int rightSum = findSum(root.right);

        tilt += Math.abs(leftSum-rightSum);

        return root.val + leftSum + rightSum;
    }
}