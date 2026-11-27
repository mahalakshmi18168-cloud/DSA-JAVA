class ArrayStack {
    int[] stack;
    int top;
    public ArrayStack() {
        stack = new int[1000];
        top=-1;
    }

    public void push(int x) {
       if(top>=stack.length-1){
        System.out.println("stack Overflow");
       }
       top++;
       stack[top]=x;
    }

    public int pop() {
      if(top==-1){
        System.out.println("stack underflow");
      }
      int m=stack[top];
      top--;
      return m;
    }

    public int top() {
        if(top==-1){
        }
        return stack[top];
    }

    public boolean isEmpty() {
        return top==-1;
    }
    
}
