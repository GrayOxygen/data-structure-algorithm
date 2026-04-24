package org.example.dsa.stackqueue;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 使用两个queue实现stack
 * 下面方法 tc 均为 O(1)，但是push为 O(n)
 */
public class MyStack2 {
    private Queue<Integer> queue;// result

    MyStack2() {
        this.queue = new LinkedList<>();
    }

    public void push(int val) {
        queue.offer(val);
        for (int i = 0; i < queue.size() - 1; i++) {
            queue.offer(queue.poll());
        }
    }

    public int pop() {
        return queue.poll();
    }

    public int peek() {
        return queue.peek();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}