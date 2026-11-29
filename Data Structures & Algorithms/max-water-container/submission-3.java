class Solution {
    /*
    
    Most water = max possible height * max possble width

    But when we find the possible max hegiht, we may get less width. Always record the highest area we can get.
    
    
    */
    public int maxArea(int[] heights) {
        //Edge case
        if(heights == null || heights.length == 0){
            return 0;
        }
        int l = 0;
        int r = heights.length-1;
        int maxArea = Integer.MIN_VALUE;
        while(l < r){
            int h = Math.min(heights[l], heights[r]);
            int w = r - l;
            int area = h * w;
            maxArea = Math.max(maxArea, area);
            if(heights[l] < heights[r]){
                l++;
            }else{
                r--;
            }            
        }
        return maxArea;
    }
}
