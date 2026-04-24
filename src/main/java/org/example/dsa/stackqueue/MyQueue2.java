package org.example.dsa.stackqueue;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * use two stacks to implement a queue
 * <p>
 * 如下操作tc: O(1) , pop和peek单次执行最多会出现O(n)的情况，但是执行多次，并不会重复fillOut，所以，均摊下来是O(1)
 */
public class MyQueue2 {
    private Deque<Integer> in;
    private Deque<Integer> out;

    MyQueue2() {
        in = new ArrayDeque<>();
        out = new ArrayDeque<>();
    }

    /**
     * tc: o(1)
     *
     * @param val
     */
    public void push(int val) {
        in.push(val);
    }

    /**
     * tc: 单次最坏o(n)，平均o(n)
     *
     * @return
     */
    public int pop() {
        transfer();
        return out.pop();
    }

    /**
     * tc: 单次最坏o(n)，平均o(n)
     *
     * @return
     */
    public int peek() {
        transfer();
        return out.peek();
    }

    public boolean isEmpty() {
        return in.isEmpty() && out.isEmpty();
    }

    public void transfer() {
        if (!out.isEmpty()) return;// 已经转换过
        while (!in.isEmpty()) {// 变成了逆序
            out.push(in.pop());
        }
    }
}
