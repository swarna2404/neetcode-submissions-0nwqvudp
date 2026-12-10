class Solution {
    public int reverseBits(int n) {
        int rem=0,ans=0;
        int c=0;
        while(c<32){
            rem=n&1;
            if(rem==0)ans=ans<<1;
            else{
                ans=ans<<1;
                ans=ans|1;
            }
            n=n>>1;
            c++;
        }
        return ans;
    }
}
