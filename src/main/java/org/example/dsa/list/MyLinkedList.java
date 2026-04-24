package org.example.dsa.list;

public class MyLinkedList {
    LinkedNode dummyHead;
    int size;

    class LinkedNode {
        int val;
        LinkedNode next;
    }

    public MyLinkedList() {
        this.dummyHead = new LinkedNode();
    }

    public int get(int index) {
        if (index > size - 1 || index < 0) return -1;
        LinkedNode cur = dummyHead.next;
        for (int i = 0; i < index; i++) cur = cur.next;
        return cur.val;
    }

    public void addAtHead(int val) {
        LinkedNode node = new LinkedNode();
        node.val = val;
        node.next = dummyHead.next;
        dummyHead.next = node;
        size++;
    }

    public void addAtTail(int val) {
        LinkedNode cur = dummyHead;
        while (null != cur.next) {
            cur = cur.next;
        }

        LinkedNode node = new LinkedNode();
        node.val = val;
        node.next = null;
        cur.next = node;
        size++;
    }

    public void addAtIndex(int index, int val) {
        if (index < 0 || index > size) return;

        LinkedNode cur = dummyHead;
        // 找到index上元素，在后面插入新元素
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        LinkedNode node = new LinkedNode();
        node.val = val;
        node.next = cur.next;
        cur.next = node;
        size++;
    }

    public void deleteAtIndex(int index) {
        if (index < 0 || index > size - 1) return;
        LinkedNode cur = dummyHead;
        // 找到index上元素，在后面删除元素
        for (int i = 0; i < index; i++) cur = cur.next;
        cur.next = cur.next.next;
        size--;
    }

    void printLinkedList() {
        LinkedNode cur = dummyHead;
        while (cur.next != null) {
            System.out.println(cur.next.val);
            cur = cur.next;
        }
    }
}