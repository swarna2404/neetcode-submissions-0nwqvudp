class Solution {
    List<List<Integer>>ans=new ArrayList<>();
    public void backtrack(int[]nums,int sum,int i,List<Integer>cur){
        if(sum==0){
            ans.add(new ArrayList<>(cur));
            return;
        }
        if(sum<0||i == nums.length)return;
        int c=1;
        for(int j=i+1;j<nums.length;j++){
            if(nums[j]==nums[i])c++;
        }
        
        cur.add(nums[i]);
        backtrack(nums,sum-nums[i],i+1,cur);
        cur.remove(cur.size()-1);
        backtrack(nums,sum,i+c,cur);

    }
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        int curSum=0;
        Arrays.sort(nums);
        backtrack(nums,target,0,new ArrayList<>());
        return ans;
    }
}