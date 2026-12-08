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
    public List<Double> averageOfLevels(TreeNode root) {

        Queue<TreeNode> q = new LinkedList<>();
        List<Double> ans = new ArrayList<>();

        if(root == null){return ans;}
        q.add(root);

        while(!q.isEmpty()){
            int size = q.size();
            long sum = 0;
            double avg = 0;
            for(int i = 0;i<size;i++){
                TreeNode n = q.poll();
                sum += n.val;

                if(n.left != null){q.add(n.left);}
                if(n.right != null){q.add(n.right);}
            }
            avg = (double)sum/size;
            ans.add(avg);
        }
        return ans;
    }
}