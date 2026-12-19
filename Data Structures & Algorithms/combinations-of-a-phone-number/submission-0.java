class Solution {
    List<String>ans=new ArrayList<>();
    public void backtrack(String digits,String[]map,int i,StringBuilder cur){
        if(i==digits.length()){
            ans.add(cur.toString());
            return;
        }
        String letter=map[digits.charAt(i)-'0'];
        for(char ch:letter.toCharArray()){
            cur.append(ch);
            backtrack(digits,map,i+1,cur);
            cur.deleteCharAt(cur.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        if (digits.length() == 0) return ans;
        String[]map={
            "","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"
        };
        backtrack(digits,map,0,new StringBuilder());
        return ans;
    }
}
