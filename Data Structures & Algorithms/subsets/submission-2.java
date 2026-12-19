class Solution {
    List<List<Integer>>ans=new ArrayList<>();
    
    public void backtrack(int index,List<Integer>cur,int[]nums){
        if(index==nums.length){
            ans.add(new ArrayList<>(cur));
            return;
        }
        cur.add(nums[index]);
        backtrack(index+1,cur,nums);
        cur.remove(cur.size()-1);
        backtrack(index+1,cur,nums);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer>current=new ArrayList<>();
        backtrack(0,current,nums);
        return ans;

    }
}
