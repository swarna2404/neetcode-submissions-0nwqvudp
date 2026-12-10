class Solution {
    public int getSum(int a, int b) {
        int partialSum=0;
        int carry=0;
        while(b!=0)
        {
            partialSum=a^b;
            carry=(a&b)<<1;
            a=partialSum;
            b=carry;
        }
        return a;
    }
}
