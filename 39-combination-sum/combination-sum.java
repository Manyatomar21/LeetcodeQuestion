class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> output= new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), output);
        return output;
    }
    private void backtrack(int[]candidates, int target, int index, List<Integer> actual, List<List<Integer>> output){
        if(target==0){
            output.add(new ArrayList<>(actual));
            return;
        }
        for(int i=index; i<candidates.length; i++){
            if(candidates[i]>target){
                continue;
            }
            actual.add(candidates[i]);
            backtrack(candidates, target-candidates[i],i,actual,output);
            actual.remove(actual.size()-1);
        }
    }
}