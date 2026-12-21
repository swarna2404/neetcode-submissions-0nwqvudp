class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low=1;
        int m=piles[0];
        int ans=0;
        for(int i=0;i<piles.length;i++){
            if(piles[i]>m)m=piles[i];
        }
        int high=m;
        while(low<=high){
            int mid=(low+high)/2;
            int sum=0;
            for(int i=0;i<piles.length;i++){
                sum+=Math.ceil((double)piles[i]/mid);
            }
            if(sum<=h){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
}
