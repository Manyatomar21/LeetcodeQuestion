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
    int d=0;
    public int diameterOfBinaryTree(TreeNode root) {
        dfs(root);
        return d;
    }
    private int dfs(TreeNode root){
        if(root==null){
            return 0;
        }
        int leftLength= dfs(root.left);
        int rightLength= dfs(root.right);
        d= Math.max(d, leftLength+rightLength);
        return 1+ Math.max(leftLength,rightLength);
    }
}