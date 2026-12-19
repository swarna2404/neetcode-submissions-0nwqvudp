class Solution {
    List<List<Integer>>ans=new ArrayList<>();
    public void backtrack(int[]nums,int sum,int i,List<Integer>cur){
        if(sum==0){
            ans.add(new ArrayList<>(cur));
            return;
        }
        if(sum<0||i == nums.length)return;
        cur.add(nums[i]);
        backtrack(nums,sum-nums[i],i,cur);
        cur.remove(cur.size()-1);
        backtrack(nums,sum,i+1,cur);

    }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        int curSum=0;
        backtrack(nums,target,0,new ArrayList<>());
        return ans;
    }
}
