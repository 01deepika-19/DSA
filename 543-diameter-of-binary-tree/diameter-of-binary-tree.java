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
    public int diameterOfBinaryTree(TreeNode root) {
        if(root == null){return 0;}

        int lh = findH(root.left);
        int rh = findH(root.right);

        int currDiameter = lh+rh;

        int leftDiameter = diameterOfBinaryTree(root.left);
        int rightDiameter = diameterOfBinaryTree(root.right);

        return Math.max(currDiameter,Math.max(leftDiameter,rightDiameter));
    }

    public int findH(TreeNode node){

        if(node == null){return 0;}

        int lh = findH(node.left);
        int rh = findH(node.right);
        return 1 + Math.max(lh,rh);

    }
}