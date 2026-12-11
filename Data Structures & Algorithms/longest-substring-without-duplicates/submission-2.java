class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character>words=new HashSet<>();
        int left=0,right=0,max=0;
        while(right<s.length()){
            while(words.contains(s.charAt(right))){
                words.remove(s.charAt(left));
                left++;
            }
            words.add(s.charAt(right));
            max=Math.max(max,right-left+1);
            right++;
        }
        return max;
    }
}
