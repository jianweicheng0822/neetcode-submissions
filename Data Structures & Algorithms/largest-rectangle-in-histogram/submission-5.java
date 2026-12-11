class Solution {
    /*
    
     heights = [7,1,7,2,2,4]

    


    Stack :[
    
    
        []    []
    []  [][][][]
    [][][][][][]
    2  1 3 2 2 3


     
     0 1 2 3 

     []
     2 3 4 1
           []
        [] [] 
     [] [] []
     [] [] [] []
          

    
    
    
    */
    public int largestRectangleArea(int[] heights) {
        if(heights == null || heights.length ==0){
            return 0;
        }
        int output = 0;
        Stack<Integer> s = new Stack<>();
        for(int i =0; i <= heights.length; i++){
            int currentHeight = (i == heights.length) ? 0 :  heights[i]; 
            //Can't extend
            while(!s.isEmpty() && heights[s.peek()] > currentHeight){
                int index = s.pop();
                int rightBoundary = i;
                int leftBoundary = s.isEmpty() ? -1: s.peek();
                int width = rightBoundary - leftBoundary -1;
                int height = heights[index];
                output = Math.max(output, height * width);
            }
            //Edge case
            if(i < heights.length){
            s.push(i);
            }
        }
        return output;
    }
}
