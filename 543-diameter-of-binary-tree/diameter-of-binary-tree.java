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
 *///int leftDiameter =int rightDiameter = Math.max(currDiameter,Math.max(leftDiameter,rightDiameter))
class Solution {
    int currDiameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        if(root == null){return 0;}

        int lh = findH(root.left);
        int rh = findH(root.right);

        currDiameter = Math.max(currDiameter,lh+rh);

        diameterOfBinaryTree(root.left);
        diameterOfBinaryTree(root.right);

        return currDiameter ;
    }

    public int findH(TreeNode node){

        if(node == null){return 0;}

        int lh = findH(node.left);
        int rh = findH(node.right);
        return 1 + Math.max(lh,rh);

    }
}