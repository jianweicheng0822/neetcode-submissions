class Solution {
    /*
    tep = [30 38 30 36 35 40 28]

    output = [1 4 1 2 1 0 0]

    cur  = 30
           
    next = 38 
    
    cur = 30 
    [1]
    40 // 5
    36 // 3
    30 // 2
    38 // 1


s = [0 1 ]
 s [value, index]

    
 
    1   1     1
    
    */
    public int[] dailyTemperatures(int[] temperatures) {
        if(temperatures == null || temperatures.length ==0){
            return new int[]{};
        }
        int[] output = new int[temperatures.length];
        Stack<Integer> st = new Stack<>();
        for(int i =0; i < temperatures.length; i++){
            while(!st.isEmpty() && temperatures[i] > temperatures[st.peek()]){
                int index = st.pop();
                output[index] = i - index;
            }
            st.push(i);
        }
        return output;
    }
}
