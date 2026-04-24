package org.example.dsa.stackqueue;

/**
 * 使用链表（即node）创建queue
 * tc: O(1), sc: O(n)
 */
public class MyQueue3 {
    private Node head;// dummy head
    private Node tail;// 指向最后一个真实节点

    public MyQueue3() {
        head = new Node(-1);
        tail = head;
    }

    public void push(int val) {
        Node node = new Node(val);
        tail.next = node;
        tail = node;
    }

    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("No data");
        }
        int res = head.next.val;
        head.next = head.next.next;
        return res;
    }

    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("MyQueue is empty.");
        }
        return head.next.val;
    }

    public boolean isEmpty() {
        return head.next == null;
    }
}