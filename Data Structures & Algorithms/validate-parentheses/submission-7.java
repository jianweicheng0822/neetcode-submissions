class Solution {
    /*
    
    ([{}])
    
    Edge case:

    [[
    1. the peek of stack doesn't match the symbol
    2. if size of stack is not empty

    if } } ), check the peek of stack
    */
    public boolean isValid(String s) {
        if(s == null || s.length() < 2){
            return false;
        }   
        Stack<Character> st = new Stack<>();
        for(char c : s.toCharArray()){
            if(c == '(' || c == '{' || c == '['){
                st.push(c);
            }else if(!st.isEmpty()){
                if(st.peek() == '('  && c == ')'){
                    st.pop();
                }else if(st.peek() == '{'  && c == '}'){
                    st.pop();
                }else if(st.peek() == '[' && c ==']'){
                    st.pop();
                }else{
                    return false;
                }
            }else{
                return false;
            }
            
        }
        if(st.isEmpty()){
            return true;
        }
        return false;
    }
}
