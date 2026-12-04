package com.nchu.hot100.problem49;

import java.util.LinkedList;

class MinStack {
    LinkedList<Integer> minStack;
    LinkedList<Integer> xStack;

    public MinStack() {
        minStack = new LinkedList<>();
        xStack = new LinkedList<>();
        minStack.push(Integer.MAX_VALUE);
    }

    public void push(int value) {
        xStack.push(value);
        minStack.push(Math.min(minStack.peek(),value));
    }

    public void pop() {
        minStack.pop();
        xStack.pop();
    }

    public int top() {
        return xStack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */
