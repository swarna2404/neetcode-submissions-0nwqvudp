class Solution {
    public List<Integer> partitionLabels(String s) {
        int[]val=new int[26];
        for(int i=0;i<s.length();i++){
            val[s.charAt(i)-'a']=i;
        }
        List<Integer>ans=new ArrayList<>();
        int start=0;
        int end=0;
        for(int i=0;i<s.length();i++){
            end=Math.max(end,val[s.charAt(i)-'a']);
            if(end==i){
                ans.add(end-start+1);
                start=i+1;
            }
        }
        return ans;
    }
}
