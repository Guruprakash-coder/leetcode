class MinStack {
    
    private Stack<Long> s;
    long min;
    public MinStack() {
        
        s=new Stack<>();
    }
    
    public void push(int val) {
        if(s.isEmpty()){
            min=val;
            s.push((long)val);
        }else{
            if(val<min){
                s.push((long)val*2-min);
                min=val;
                
            }else{
                s.push((long)val);
            }
        }

    }
    
    public void pop() {
        if(s.peek()<min){
            min=min*2-s.peek();
            s.pop();
        }else{
            s.pop();
        }
    }
    
    public int top() {
        if(s.peek()<min){
            return (int)min;
        }else{
            return s.peek().intValue();
        }
    }
    
    public int getMin() {
        return (int)min;
    }
}
// class MinStack {
//     private Stack<Integer> min;
//     private Stack<Integer> s;
//     public MinStack() {
//         min=new Stack<>();
//         s=new Stack<>();
//     }
    
//     public void push(int val) {
//         s.push(val);
//         if(min.isEmpty() || val <=min.peek()){
//             min.push(val);
//         }else{
//             min.push(min.peek());
//         }
//     }
    
//     public void pop() {
//         s.pop();
//         min.pop();
//     }
    
//     public int top() {
//         return s.peek();
//     }
    
//     public int getMin() {
//         return min.peek();
//     }
// }

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */