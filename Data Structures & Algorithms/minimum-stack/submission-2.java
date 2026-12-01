class MinStack {
/*
1
-1
0
0

get min -1
pop  
get min -1
pop 
get min 0

min  0 0 

0
1 min
*/
private Stack<Integer> min;
private Stack<Integer> st;
    public MinStack() {
        st = new Stack<>();
        min = new Stack<>();
    }
    
    public void push(int val) {
       st.push(val);
       if(min.isEmpty()){
         min.push(val);
       }else if(min.peek() <= val){
         min.push(min.peek());
       }else{
         min.push(val);
       }
       
    }
    
    public void pop() {
        st.pop();
        min.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return min.peek();
    }
}
