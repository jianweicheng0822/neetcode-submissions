class Solution {
    /*
    
    
    */
    public int maxAreaOfIsland(int[][] grid) {
         if(grid == null || grid.length ==0 || grid[0].length ==0){
            return 0;
         }  
         int output = Integer.MIN_VALUE;  
         int r = grid.length;
         int c = grid[0].length;
         for(int i =0; i < r; i++){
            for(int j =0; j < c; j++){
                if(grid[i][j] == 1){
                   output = Math.max(dfs(i,j,grid),output);   
                }
            }
         }
         if(output == Integer.MIN_VALUE){
            return 0;
         }
         return output;
    }
     private int dfs(int r, int c, int[][]grid){
        /**Boundry check**/
        if(r < 0 || c < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] != 1){
            return 0;
        } 
        grid[r][c] = 0;
        return 1 + dfs(r+1, c, grid) + dfs(r, c+1, grid) + dfs(r-1, c, grid) + dfs(r, c-1, grid); // left
    
    }
}
