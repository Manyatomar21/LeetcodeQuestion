class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> output= new ArrayList<>();
        backtrack(output, new StringBuilder(),0,0,n);
        return output;
    }
    private void backtrack(List<String> output, StringBuilder actual, int open, int close, int n){
        if(actual.length()==2*n){
            output.add(actual.toString());
            return;
        }
        if(open<n){
            actual.append('(');
            backtrack(output, actual, open+1, close, n);
            actual.deleteCharAt(actual.length()-1);
        }
        if(close<open){
            actual.append(')');
            backtrack(output, actual, open, close+1, n);
            actual.deleteCharAt(actual.length()-1);
        }
    }
}