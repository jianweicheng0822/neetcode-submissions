class Solution {
    /*
    piles: how many bananas
    h : hours
    k : b / h


    two for loops 
    N(n  * log m )
    
    */
    public int minEatingSpeed(int[] piles, int h) {
        if(piles == null || piles.length ==0 || h <=0){
            return 0;
        }
        int l =1;
        int r =0;
        for(int p : piles){
            r = Math.max(r, p);
        }
        while(l < r){
            int m = l + (r - l)/2;
            if(canFinish(m, piles, h)){
                r = m;
            }else{
                l = m+1;
            }
        }
        return l;
    }
    private boolean canFinish(int mid, int[]piles, int h){
        long hour = 0;
        for(int p : piles){
            hour +=  (p + mid -1) / mid;
        }
        return hour <= h;

    }
}
