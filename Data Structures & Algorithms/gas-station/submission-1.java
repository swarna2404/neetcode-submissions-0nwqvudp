class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int currentTank=0;
        int tank=0;
        int  start=0;
       
        for(int i=0;i<gas.length;i++){
            int gain=gas[i]-cost[i];
            tank+=gain;
            currentTank+=gain;
            if(currentTank<0){
                start=i+1;
                currentTank=0;
            }

        }
        if(tank<0)return -1;
        return start;
    }
}
