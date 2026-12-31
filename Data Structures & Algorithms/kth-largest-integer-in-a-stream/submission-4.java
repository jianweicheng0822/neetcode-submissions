class KthLargest {
/*
k=3 1 2 3 3 

7
6
5






*/
private PriorityQueue<Integer> pq;
private int size = 0;
    public KthLargest(int k, int[] nums) {
           pq = new PriorityQueue<>();
           for(int n : nums){
            pq.offer(n);
           }
           size = k;
    }
    
    public int add(int val) {
        pq.offer(val);
        while(!pq.isEmpty() && pq.size() > size){
            pq.poll();
        }
        return pq.peek();
    }
}
