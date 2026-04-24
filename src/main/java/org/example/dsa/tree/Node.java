package org.example.dsa.tree;

public class Node {
    protected Node left;
    protected Node right;
    protected Node next;
    protected int val;

    public Node(int val) {
        this.val = val;
    }

    public Node(Node left, Node right, Node next, int val) {
        this.left = left;
        this.right = right;
        this.next = next;
        this.val = val;
    }
}
