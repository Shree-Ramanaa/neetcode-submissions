class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length % groupSize != 0)return false;
        Arrays.sort(hand);
        Map<Integer,Integer> mp = new HashMap<>();

        for(int no:hand){
            int count = mp.getOrDefault(no,0);
            mp.put(no, count + 1);
        }
        
        // for(int key: mp.keySet()){
        //     System.out.println(key + " " + mp.get(key));
        // }

        for(int i=0; i<hand.length; i++){
            if(mp.get(hand[i]) == 0){
                // System.out.println(hand[i] + " " + mp.get(hand[i]));
                continue;
            }

            int no = hand[i];
            mp.put(no, mp.get(no)-1);

            int rds = groupSize - 1;
            while(rds>0){
                rds--;
                if(mp.get(no+1) == null)return false;
                mp.put(no+1, mp.get(no+1) - 1);
                no++;
            }
        }

        return true;
    }
}
