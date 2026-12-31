class Solution {
    /*
    1
   - 
   2 - 3 
    
    */
    public boolean validTree(int n, int[][] edges) {
        //Edge case : has cycle
        if(n -1 != edges.length){
            return false;
        }
        //BFS algorithm
        //First step - create graph
        List<List<Integer>> graph = new ArrayList<>();
        for(int i =0; i < n; i++){
            graph.add(new ArrayList<>());
        }
        for(int[] edge :edges){
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        boolean[]visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        q.offer(0);
            visited[0] = true;
        int count = 0;
        while(!q.isEmpty()){
            int current = q.poll(); //0
           
            count++;
          for(int edge : graph.get(current)){
            if(!visited[edge]){
                visited[edge] = true;
                q.offer(edge);
            }
          }

        }
        return count == n;
    }
}
