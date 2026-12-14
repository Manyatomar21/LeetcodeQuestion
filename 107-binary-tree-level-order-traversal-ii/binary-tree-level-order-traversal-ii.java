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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> output= new ArrayList<>();
        if(root==null){
            return output;
        }
        Queue<TreeNode> queue= new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty()){
            int size= queue.size();
            List<Integer> level= new ArrayList<>();
            for(int i=0; i<size; i++){
                TreeNode actual= queue.poll();
                level.add(actual.val);
                if(actual.left!=null){
                    queue.add(actual.left);
                }
                if(actual.right!=null){
                    queue.add(actual.right);
                }
            }
            output.add(level);
        }
        Collections.reverse(output);
        return output;
    }
}