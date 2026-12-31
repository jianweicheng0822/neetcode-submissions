class Solution {
    /*
    
    PQ
    */
    static class Point{
        int[] pos;
        int value;
        Point(int[]pos, int value){
            this.pos = pos;
            this.value = value;
        }
    }
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Point> pq = new PriorityQueue<>((a,b)-> Integer.compare(a.value, b.value));
        for(int[] point : points){
            int value = point[0] * point[0] + point[1] * point[1];
            pq.offer(new Point(point, value));
        }
        int index = 0;
        int[][] output = new int[k][points[0].length-1];
        while(!pq.isEmpty() && k > 0){
            output[index] = pq.poll().pos;
            index++;
            k--;
        }
        return output;

    }
}
