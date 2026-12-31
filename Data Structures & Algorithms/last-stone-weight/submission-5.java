class Solution {
    /**
    pick two heavies stones 
    if they equal, destoryed
    if x < y, has a new weight y -x

    return 0 if none
    
    **/
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> b-a);
        for(int n : stones){
            pq.offer(n);
        }
        while(pq.size() > 1){
            int a = pq.poll();
            int b = pq.poll();
            pq.offer(a -b);
        }
        if(pq.size() ==0){
            return 0;
        }
        return pq.peek();
    }
}
