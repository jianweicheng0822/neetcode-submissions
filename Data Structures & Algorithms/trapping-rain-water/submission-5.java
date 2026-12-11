class Solution {
    /*
    How to use stack?
    
    When to caculate traps?

    
    trap only happens if there is a current height less than between a leftbar and rightBar.

    height = [0,2,0,3,1,0,1,3,2,1]

    check stack if empty, push 0.
    2 > 0, pop 0,  0 left, stack is empty, push 2 
    0 < 2, push 0
    3, check peek, pop() cur, pop left 

    
    2
    
  
    
        */
    public int trap(int[] height) {
        if(height == null || height.length ==0){
            return 0;
        }
        int rain = 0;
        Stack<Integer> s = new Stack<>();
        for(int i =0; i < height.length; i++){
            while(!s.isEmpty() && height[s.peek()] < height[i]){
                int cur = s.pop();
                if(s.isEmpty()){
                    break;
                }
                int left = s.peek();
                rain+= (i - left - 1) * (Math.min(height[left], height[i]) - height[cur]);
            }
            s.push(i);
        }
        return rain;
    }
}
