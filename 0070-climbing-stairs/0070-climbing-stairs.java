class Solution {
    private int helper(int n ,Integer[] dp){
        if(n==0){
            return 1;
        }
        if(n==1)return 1;
        if(dp[n]!=null)return dp[n];
        return dp[n] = helper(n-2,dp)+helper(n-1,dp);
    }
    public int climbStairs(int n) {
        Integer[] dp = new Integer[n+1];
        return helper(n,dp);
    }
}