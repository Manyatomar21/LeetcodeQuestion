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
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> output= new ArrayList<>();
        if(root==null){
            return output;
        }
        Stack<TreeNode> stack= new Stack<>();
        stack.push(root);
        while(!stack.isEmpty()){
            TreeNode actual= stack.pop();
            output.add(actual.val);
            if(actual.right!=null){
                stack.push(actual.right);
            }
            if(actual.left!=null){
                stack.push(actual.left);
            }
        }
        return output;
    }
}