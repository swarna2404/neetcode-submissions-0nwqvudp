class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum=nums[0];
       int max=nums[0];
       for(int i=1;i<nums.length;i++) {
            if(max+nums[i]>nums[i]){
                max=max+nums[i];
                }
            else max=nums[i];
            if(max>maxSum)maxSum=max;
       }
       return maxSum;
    }
}
