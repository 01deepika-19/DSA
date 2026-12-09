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
    public int maxDepth(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        int ans = 0;

        if(root == null){return ans;}
        q.add(root);

        while(!q.isEmpty()){
            int size = q.size();
            ans++;
            for(int i = 0;i<size;i++){
                TreeNode n = q.poll();
                if(n.left != null){
                    q.add(n.left);}
                if(n.right != null){
                    q.add(n.right);}
            }
        }
        return ans;
    }
}