class Solution {
    int mod = 1000000007;
    Integer dp[][];
    public int countSpecialSubsequences(int[] nums) {
        int n = nums.length;
        dp = new Integer[n][4];
        return recur(0,0,nums,n);
    }
    int recur(int idx,int val,int nums[],int n)
    {
        if(idx==n)
        {
            if(val == 3)return 1;
            return 0;
        }
        if(dp[idx][val]!=null)return dp[idx][val];
        int res = 0;
        int cur = nums[idx]+1;
        int diff = cur-val;
        if(diff == 0 || diff == 1)
        {
            res = (res + recur(idx+1,cur,nums,n))%mod;
        }
        res = (res + recur(idx+1,val,nums,n))%mod;
        return dp[idx][val]=res;
    }
}