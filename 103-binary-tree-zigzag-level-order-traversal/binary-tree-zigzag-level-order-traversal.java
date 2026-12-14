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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> output= new ArrayList<>();
        if(root==null){
            return output;
        }
        Queue<TreeNode> queue= new LinkedList<>();
        queue.add(root);
        boolean leftToRight= true;
        while(!queue.isEmpty()){
            int size= queue.size();
            LinkedList<Integer> level= new LinkedList<>();
            for(int i=0; i<size; i++){
                TreeNode actual= queue.poll();
                if(leftToRight){
                    level.addLast(actual.val);
                } else{
                    level.addFirst(actual.val);
                }
                if(actual.left!= null){
                    queue.add(actual.left);
                }
                if(actual.right!= null){
                    queue.add(actual.right);
                }
            }
            output.add(level);
            leftToRight= !leftToRight;
        }
        return output;
    }
}