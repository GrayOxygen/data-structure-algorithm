package org.example.dsa.stackqueue;

/**
 * 使用数组使用queue
 */
public class MyArrayQueue {
    private int[] array;
    private int head;
    private int tail;
    private int capacity;
    private int size;

    MyArrayQueue(int capacity) {
        this.capacity = capacity;
        this.array = new int[capacity];
    }

    public void push(int val) {
        if (isFull()) {
            throw new RuntimeException("Queue is full.");
        }
        array[tail] = val;
        tail = (tail + 1) % capacity;
        size++;
    }

    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty.");
        }
        int v = array[head];
        head = (head + 1) % capacity;
        size--;
        return v;
    }

    public int peek() {
        return array[head];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size >= capacity;
    }
}
