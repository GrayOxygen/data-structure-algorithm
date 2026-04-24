package org.example.dsa.list;

import java.util.HashMap;
import java.util.Map;

/**
 * Least Recently Used Cache
 * <p>
 * head - a - b - c - d - tail
 */
public class LRUCache {
    DLinkedNode head = new DLinkedNode();
    DLinkedNode tail = new DLinkedNode();
    Map<Integer, DLinkedNode> cache = new HashMap<>();
    int size;
    int capacity;

    LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    // 双向链表：访问得到最近最少使用的节点，以及删除最久没用的节点
    static class DLinkedNode {
        int key;// 缓存唯一标识
        int val;
        DLinkedNode next;
        DLinkedNode prev;

        DLinkedNode() {
        }

        DLinkedNode(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    int get(Integer key) {
        DLinkedNode node = cache.get(key);
        if (null == node) return -1;
        moveToHead(node);
        return node.val;
    }

    void put(Integer key, Integer value) {
        DLinkedNode node = cache.get(key);
        if (null == node) {
            DLinkedNode newNode = new DLinkedNode(key, value);
            addToHead(newNode);
            cache.put(key, newNode);
            size++;
            if (size > capacity) {
                DLinkedNode tail = removeTail();
                cache.remove(tail.key);
                size--;
            }
        } else {
            node.val = value;
            moveToHead(node);
        }
    }

    // 一个节点被访问后，变成最近最少使用的节点
    void moveToHead(DLinkedNode node) {
        removeNode(node);
        addToHead(node);
    }

    // 新节点增加
    void addToHead(DLinkedNode node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    // 不删除哨兵节点，如头节点
    void removeNode(DLinkedNode node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // 删除最久节点
    DLinkedNode removeTail() {
        DLinkedNode res = tail.prev;
        removeNode(res);
        return res;
    }
}