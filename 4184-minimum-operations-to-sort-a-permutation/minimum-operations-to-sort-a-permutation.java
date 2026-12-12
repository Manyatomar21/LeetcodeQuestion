class Solution {
    public int minOperations(int[] nums) {
        int n= nums.length;
       if(n==1){
        return 0;
       }
       int ans= Integer.MAX_VALUE;
       int k= nums[0];
       boolean rotate= true;
       for(int i=0; i<n; i++){
        if(nums[i]!=(i+k)%n){
            rotate= false;
            break;
        }
       }
       if(rotate){
        int cost= Math.min((n-k)%n,k+2);
        ans= Math.min(ans,cost);
       }
       k= (n-1-nums[0]+n)%n;
       boolean reverseRotate= true;
       for(int i=0; i<n; i++){
        int predicted= (n-1-(i+k)%n+n)%n;
        if(nums[i]!=predicted){
            reverseRotate= false;
            break;
        }
       }
       if(reverseRotate){
        int cost= Math.min(k,n-k)+1;
        ans= Math.min(ans,cost);
       }
       return ans==Integer.MAX_VALUE ? -1: ans;
    }
}