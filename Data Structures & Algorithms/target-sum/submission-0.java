class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum=0;
        for(int i=0;i<nums.length;i++)sum+=nums[i];
        if(Math.abs(target)>sum)return 0;
        if((sum+target)%2!=0)return 0;
        int P=(sum+target)/2;
        int[][]dp=new int[nums.length][P+1];
        if(nums[0]==0)dp[0][0]=2;
        else dp[0][0]=1;

        for(int i=1;i<=P;i++){
            dp[0][i]=(nums[0]==i)?1:0;
        }
        int count=0;
        for(int i=1;i<nums.length;i++){
            for(int j=0;j<=P;j++){
                int skip=dp[i-1][j];
                int take=0;
                if(nums[i]<=j)take=dp[i-1][j-nums[i]];
                dp[i][j] = skip + take;
            }
        }
        return dp[nums.length-1][P];
    }
}
