class Solution {
    List<List<Integer>>res=new ArrayList<>();
    public void backtrack(int[]nums,List<Integer>cur,int i){
        if(i==nums.length){
            res.add(new ArrayList<>(cur));
            return;
        }
        int c=1;
        for(int j=i+1;j<nums.length;j++){
            if(nums[i]==nums[j])c++;
        }
        cur.add(nums[i]);
        backtrack(nums,cur,i+1);
        cur.remove(cur.size()-1);
        backtrack(nums,cur,i+c);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        backtrack(nums,new ArrayList<>(),0);
        return res;
    }
}
