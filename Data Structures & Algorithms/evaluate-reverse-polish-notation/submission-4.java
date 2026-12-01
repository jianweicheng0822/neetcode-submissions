class Solution {
    /*
    
    + - * /

    1 2 + 3 * 4 -
    
    +
    2
    1
    

    +  pop 2 values  1 + 2  = 3
    

    *
    3
    3
     
    9
    
    */
    public int evalRPN(String[] tokens) {
       if(tokens == null || tokens.length ==0){
            return 0;
       }   
       Stack<String> st = new Stack<>();
       for(String s : tokens){
          if(s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")){
            if(s.equals("+")){
                String v1 =st.pop();
                String v2 =st.pop();
                int v_1 = Integer.parseInt(v1);
                int v_2 = Integer.parseInt(v2);
                st.push(Integer.toString(v_1 + v_2));
            }else if(s.equals("-")){
                String v1 =st.pop();
                String v2 =st.pop();
                int v_1 = Integer.parseInt(v1);
                int v_2 = Integer.parseInt(v2);
                st.push(Integer.toString(v_2 - v_1));
            }else if(s.equals("*")){
                String v1 =st.pop();
                String v2 =st.pop();
                int v_1 = Integer.parseInt(v1);
                int v_2 = Integer.parseInt(v2);
                st.push(Integer.toString(v_2 * v_1));
            }else if(s.equals("/")){
                String v1 =st.pop();
                String v2 =st.pop();
                int v_1 = Integer.parseInt(v1);
                int v_2 = Integer.parseInt(v2);
          

                st.push(Integer.toString(v_2 / v_1));
            }
          }else{
           st.push(s);
          }
       }
       if(st.isEmpty()){
        return 0;
       }
       return Integer.parseInt(st.pop());
    }
}
