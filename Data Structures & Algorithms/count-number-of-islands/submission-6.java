class Solution {
    /*
    DFS or BFS algorithm
    
    turn 1  to be 0, count how many islands we have
    
    */
    public int numIslands(char[][] grid) {
        if(grid == null || grid.length ==0 || grid[0].length ==0){
            return 0;
        }
        int r = grid.length;
        int c = grid[0].length;
        int count = 0;
        for(int i =0; i < r; i++){
            for(int j=0; j < c; j++){
                if(grid[i][j] == '1'){
                    dfs(i, j, grid);
                    count++;
                }
               
            }
        }
        return count;
    }
    private void dfs(int r, int c, char[][]grid){
        /**Boundry check**/
        if(r < 0 || c < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] != '1'){
            return;
        }
        grid[r][c] = '0';   
        dfs(r+1, c, grid);//down
        dfs(r, c+1, grid); //right
        dfs(r-1, c, grid); //up
        dfs(r, c-1, grid); // left
        //Base case
        //Next step
    }
}
