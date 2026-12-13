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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> output= new ArrayList<>();
        Stack<TreeNode> stack= new Stack<>();
        TreeNode actual= root;
        while(actual!=null || !stack.isEmpty()){
            while(actual!=null){
                stack.push(actual);
                actual= actual.left;
            }
            actual= stack.pop();
            output.add(actual.val);
            actual= actual.right;
        }
        return output;
    }
}