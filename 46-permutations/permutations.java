class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> output= new ArrayList<>();
        boolean[] occurred= new boolean[nums.length];
        backtrack(nums, occurred, new ArrayList<>(), output);
        return output;
    }
    private void backtrack(int[]nums, boolean[]occurred, List<Integer>actual, List<List<Integer>> output){
        if(actual.size()==nums.length){
            output.add(new ArrayList<>(actual));
            return;
        }
        for(int i=0; i<nums.length; i++){
            if(!occurred[i]){
                actual.add(nums[i]);
                occurred[i]= true;
                backtrack(nums, occurred, actual, output);
                actual.remove(actual.size()-1);
                occurred[i]= false;
            }
        }
    }
}