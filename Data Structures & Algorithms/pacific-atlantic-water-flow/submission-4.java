class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        //Edge case
        int r = heights.length;
        int c = heights[0].length;
        boolean[][]pacific = new boolean[r][c];
        boolean[][]atlantic = new boolean[r][c];
        for(int i=0; i< heights[0].length;i++){
            dfs(heights,0,i,pacific,Integer.MIN_VALUE);
            dfs(heights,r-1,i,atlantic,Integer.MIN_VALUE);
        }
        for(int i =0; i < heights.length;i++){
            dfs(heights,i,0,pacific,Integer.MIN_VALUE);
            dfs(heights,i,c-1,atlantic,Integer.MIN_VALUE);
        }
        List<List<Integer>> output = new ArrayList<>();
        for(int i =0; i< r;i++){
            for(int j=0; j < c; j++){
                if(pacific[i][j]&& atlantic[i][j]){
                    output.add(Arrays.asList(i,j));
                }
            }
        }
        return output;
    }
    private void dfs(int[][]heights, int r, int c, boolean[][]visited, int prev){
        if(r < 0 || c < 0 || r >= heights.length || c >= heights[0].length || visited[r][c]){
            return;
        }
        if(prev > heights[r][c]){
            return;
        }
        visited[r][c] = true;
        dfs(heights,r-1,c,visited,heights[r][c]);
          dfs(heights,r+1,c,visited,heights[r][c]);
            dfs(heights,r,c-1,visited,heights[r][c]);
              dfs(heights,r,c+1,visited,heights[r][c]);
    }
}
