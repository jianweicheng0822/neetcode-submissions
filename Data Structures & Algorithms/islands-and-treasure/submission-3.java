class Solution {
    /*
    BFS 加入所有从0开始点  如果已经visted 过了 就不用了

    */
    public void islandsAndTreasure(int[][] grid) {
        // Ignore the edge case for quick coding
        Queue<int[]> q = new LinkedList<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 0) {
                    q.offer(new int[] {i, j});
                }
               
            }
        }

        boolean[][]visited = new boolean[grid.length][grid[0].length];
        while(!q.isEmpty()){
            int[] pos = q.poll();
            int[][]dir = {{0,1},{0,-1}, {1,0},{-1,0}};
            for(int i =0; i < 4; i++){
                int next_row = pos[0] + dir[i][0];
                int next_col = pos[1] + dir[i][1];
                if(next_row < 0 || next_row >= grid.length || next_col < 0 || next_col >= grid[0].length || grid[next_row][next_col] != Integer.MAX_VALUE){
                    continue;
                }
                if(!visited[next_row][next_col]){
                    int v = grid[pos[0]][pos[1]];
                    grid[next_row][next_col] = v+1; 
                    q.offer(new int[]{next_row, next_col});
                }
            }
        }
    }
}
