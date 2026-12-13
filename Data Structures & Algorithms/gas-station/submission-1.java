class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int[] dis = new int[gas.length];
        for(int i=0; i<gas.length; i++){
            dis[i] = gas[i] - cost[i];
        }

        int minInd = 0, min=dis[0];
        for(int i=1; i<dis.length; i++){
            dis[i] += dis[i-1];
            if(min > dis[i]){
                minInd = i;
                min = dis[i];
            }
        }
        System.out.println(minInd);
        int sum = 0;
        for(int i=0, j=(minInd + 1) % dis.length; i<dis.length; i++){
            sum += gas[j] - cost[j++];
            if(j == dis.length)j = 0;
        }

        return sum >= 0 ? (minInd + 1) % dis.length : -1;  
    }
}
