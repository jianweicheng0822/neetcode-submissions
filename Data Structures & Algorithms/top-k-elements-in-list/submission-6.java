class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //Edge case
        if(nums == null || nums.length ==0 || k == 0 || k > nums.length){
            return new int[]{};
        }
        Map<Integer,Integer> m = new HashMap<>();
        for(int n : nums){
            m.put(n, m.getOrDefault(n, 0) + 1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> m.get(b) - m.get(a));
        for(int n : m.keySet()){
            pq.offer(n);
        }
        int[] ans = new int[k];
        int index = 0;
        while(k > 0){
            ans[index] = pq.poll();
            index++;
            k--;
        }
        return ans;
    }
}
