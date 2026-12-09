class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> output= new ArrayList<>();
        backtrack(s, 0, new ArrayList<>(), output);
        return output;
    }
    private void backtrack(String s, int begin, List<String> actual, List<List<String>> output){
        if(begin== s.length()){
            output.add(new ArrayList<>(actual));
            return;
        }
        for(int end=begin; end<s.length(); end++){
            if(isPalindrome(s, begin, end)){
                actual.add(s.substring(begin, end+1));
                backtrack(s, end+1, actual, output);
                actual.remove(actual.size()-1);
            }
        }
    }
    private boolean isPalindrome(String s, int left, int right){
        while(left<right){
            if(s.charAt(left)!= s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}