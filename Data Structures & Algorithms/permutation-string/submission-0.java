
class Solution {
    public boolean checkInclusion(String s1, String s2) {
         
        int n=s1.length();
        int left=0,right=s1.length()-1;
        int[]s1F=new int[26];
        int[]s2F=new int[26];
         if(s1.length()>s2.length())return false;
        for(int i=0;i<s1.length();i++){
            s1F[s1.charAt(i)-'a']++;
        }
        for(int i=0;i<s1.length();i++){
            s2F[s2.charAt(i)-'a']++;
        }
        if (Arrays.equals(s1F, s2F)) return true;
        while(right<s2.length()-1){
           
         
            s2F[s2.charAt(left)-'a']--;
            left++;
            right++;
            s2F[s2.charAt(right)-'a']++;
            if(Arrays.equals(s1F,s2F))return true;

        }
        return false;

    }
}