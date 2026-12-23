class MinStack {
    Deque<int[]> stack;
    
    public MinStack() {
        stack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        if(stack.isEmpty()){
            stack.push(new int[]{val,val});
        } else {
            int cur_min = stack.peek()[1];
            int new_min = Math.min(cur_min, val);
            stack.push(new int[]{val,new_min});
        }
    }
    
    public void pop() {
        stack.pop();
    }
    
    public int top() {
        return stack.peek()[0];
    }
    
    public int getMin() {
        return stack.peek()[1];
    }
}
