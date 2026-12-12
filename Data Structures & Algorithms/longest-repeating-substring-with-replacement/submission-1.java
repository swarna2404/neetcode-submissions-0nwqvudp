class Solution {
    public int characterReplacement(String s, int k) {
        int[]key=new int[26];
        int left=0,right=0;
        int max=0;
        int freq=0;
        while(right<s.length()){
            key[s.charAt(right)-'A']++;
             freq=Math.max(freq,key[s.charAt(right)-'A']);
            
            while((right-left+1-freq)>k){
                key[s.charAt(left)-'A']--;
                left++;
            }
             max=Math.max(max,right-left+1);
            right++;
           
           
            
             
            

        }
        return max;
    }
}
