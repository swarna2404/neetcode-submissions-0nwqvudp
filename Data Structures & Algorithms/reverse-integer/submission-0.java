class Solution {
    public int reverse(int x) {
        int rem=0;
        int digit=0;
        while(x!=0){
            digit=x%10;
        if(rem>Integer.MAX_VALUE/10||rem==Integer.MAX_VALUE&&digit>7)
        return 0;
        if(rem<Integer.MIN_VALUE/10||rem==Integer.MIN_VALUE&&digit<-8)
        return 0;
        rem=rem*10+digit;
        x=x/10;
        }
        return rem;
    }
}
