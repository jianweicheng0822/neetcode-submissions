class Solution {
    /*
     
    First :  1 2 1 0 4 2 6     max  = 2
    Second :       
    
    
    PQ <Integer, Integer> Integer index  pq compare 
     1 2 1  
    
    1.
    */
    public int[] maxSlidingWindow(int[] nums, int k) {
            if(nums == null || nums.length ==0 || k ==0){
                return new int[]{};
            }
            PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> b[0] - a[0]);
            int l =0;
            int r =0;
            int[] ans = new int[nums.length - k +1];
            int index = 0;
            while(r < nums.length){
                pq.offer(new int[]{nums[r], r}); // 1 0
                if(r-l +1 == k){
                    while(!pq.isEmpty() && pq.peek()[1] < l){
                        pq.poll();
                    }
                    ans[index] = pq.peek()[0];
                    index++;
                    l++;
                }
                r++;
            }
            return ans;
    }
}
