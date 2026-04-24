package org.example.dsa.stackqueue;

/**
 * 传统的stack实现：节点，通过链表实现一个stack
 * tc: O(1), sc: O(n)
 */
public class MyStack {
    Node top;
    int size;

    public MyStack() {
    }

    public int pop() {
        if (null == top) {
            throw new RuntimeException("Stack is empty");
        }

        int v = top.val;
        top = top.next;
        size--;
        return v;
    }

    public int peek() {
        if (null == top) {
            throw new RuntimeException("Stack is empty");
        }
        return top.val;
    }

    public void push(int val) {
        Node node = new Node(val);
        node.next = top;
        top = node;
        size++;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size <= 0;
    }
}
