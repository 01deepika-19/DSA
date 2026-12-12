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
    public TreeNode invertTree(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        if(root == null){return null;}
        q.add(root);

        while(!q.isEmpty()){
            TreeNode n = q.poll();

            if(n.left != null){q.add(n.left);}
            if(n.right != null){q.add(n.right);}

            TreeNode temp = n.left;
            n.left = n.right;
            n.right = temp;
        }
        return root;
    }
}