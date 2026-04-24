package org.example.dsa.stackqueue;

import java.util.ArrayDeque;
import java.util.Deque;

public class MiniStackUtil {
    private Deque<Integer> stack = new ArrayDeque();
    private Deque<Integer> miniStack = new ArrayDeque<>();

    public void push(int val) {
        stack.push(val);
        if (miniStack.size() < 1 || val <= miniStack.peek()) {
            miniStack.push(val);
        }
    }

    public void pop() {
        if (stack.pop() == miniStack.peek()) {
            miniStack.pop();
        }
    }

    public int top() {
        return stack.peek();
    }

    public int min() {
        return miniStack.peek();
    }
}
