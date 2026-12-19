class Solution {
    List<List<String>>ans=new ArrayList<>();
    public boolean isPalindrome(String s){
        int l=0;
        int r=s.length()-1;
        while(l<r){
            if(s.charAt(l)!=s.charAt(r))return false;
            l++;
            r--;
        }
        return true;
    }
    public void backtrack(String s,int i,List<String>cur){
        if(i==s.length()){
            ans.add(new ArrayList<>(cur));
            return;
        }
        for(int j=i;j<s.length();j++){
            String str=s.substring(i,j+1);
            if(isPalindrome(str)){
                cur.add(str);
                backtrack(s,j+1,cur);
                cur.remove(cur.size()-1);
            }

        }
    }
    public List<List<String>> partition(String s) {
        backtrack(s,0,new ArrayList<>());
        return ans;
    }
}
