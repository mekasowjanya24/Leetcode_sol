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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>>ans=new ArrayList<>();
        Queue<TreeNode>q=new LinkedList<>();
        q.offer(root);
        if (root == null) return new ArrayList<>();
        while(!q.isEmpty()){
            int n=q.size();
            List<Integer>out=new ArrayList<>();
            while(n-->0){
            TreeNode curr=q.poll();
            if(curr.left!=null)
             q.offer(curr.left);
            if(curr.right!=null)
             q.offer(curr.right);
            out.add(curr.val);
            }
            ans.add(out);   
        }
        return ans;
        
    }
}