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
    public int pathSum(TreeNode root, int targetSum) {
        if(root==null)return 0;
        return countpath(root,targetSum)+pathSum(root.left,targetSum)+pathSum(root.right,targetSum);
        
    }
    public int countpath(TreeNode node,long target){
        if(node==null)return 0;
        int count=(node.val==target)?1:0;
        count=count+countpath(node.left,target-node.val);
        count=count+countpath(node.right,target-node.val);
        return count;
    }
}