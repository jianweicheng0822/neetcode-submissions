class Solution {
    /*
    
    4
    5
    Min heap : if pq.size() > k, poll the min one 
    return peek()
    */
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int n : nums){
            pq.offer(n);
            if(pq.size() > k){
                pq.poll();
            }
        }
        return pq.peek();
    }
}
