class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        
        int totalCost = 0, totalGas = 0;
        
        for(int i = 0; i < gas.length; i++){
                totalCost += cost[i];
                totalGas += gas[i];
        }
        
        if(totalGas < totalCost)return -1;
        
        int total = 0, station = 0;
        
        for(int i = 0; i < gas.length; i++){
                
            total += gas[i] - cost[i];
                
            if(total < 0){
                    total = 0;
                    station = i+1;
            }
        }
        
        return station;
    }
}