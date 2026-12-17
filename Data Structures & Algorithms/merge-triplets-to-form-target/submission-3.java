class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean v1=false;
        boolean v2=false;
        boolean v3=false;

        for(int[]num:triplets){
            if(num[0]>target[0]||num[1]>target[1]||num[2]>target[2])
            continue;
            if(num[0]==target[0])v1=true;
            if(num[1]==target[1])v2=true;
            if(num[2]==target[2])v3=true;
            if(v1&&v2&&v3)return true;
        }
        return false;
    }
}
