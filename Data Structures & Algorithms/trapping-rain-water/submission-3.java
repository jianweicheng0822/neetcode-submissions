class Solution {
    /*
    
    when traps

    Input: height = [0,2,0,3,1,0,1,3,2,1]
    

    curHeight -  min( maxRightHeight, maxLeftHeight)

    How to find the maxLeftHeight and maxRightHeight



    maxLeftHeight :[0,0,2,3,3,3,]  
    maxRightHeight : 
    */
    public int trap(int[] height) {
        if(height == null || height.length == 0){
            return 0;
        }
        int[]maxLeft = new int[height.length];
        int[]maxRight = new int[height.length];
        maxLeft[0] = height[0];
        maxRight[height.length-1] = height[height.length-1];
        for(int i =1; i < height .length; i++){
            maxLeft[i] = Math.max(maxLeft[i-1], height[i]);
        }
        for(int i = height.length -2; i >= 0; i--){
            maxRight[i] = Math.max(height[i], maxRight[i+1]);
        }
        int output = 0;
        for(int i =0; i < height.length; i++){
            output +=  Math.min(maxLeft[i], maxRight[i]) - height[i];
        }
        return output;
    }

}
