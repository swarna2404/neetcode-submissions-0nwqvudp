class Solution {
    List<List<Integer>>ans=new ArrayList<>();
    public void backtrack(int[]nums,List<Integer>cur,boolean[]visited){
        if(cur.size()==nums.length){
            ans.add(new ArrayList<>(cur));
            return;
        }
        
       
        for(int j=0;j<nums.length;j++){
            if(!visited[j]){
                cur.add(nums[j]);
                visited[j]=true;
                backtrack(nums,cur,visited);
                cur.remove(cur.size()-1);
                visited[j]=false;
                
            }
        }

    }
    public List<List<Integer>> permute(int[] nums) {
        boolean[]visited=new boolean[nums.length];
        backtrack(nums,new ArrayList<>(),visited);
        return ans;
    }
}
