package org.example.dsa.tree;

import java.util.ArrayList;
import java.util.List;

public class MultiTreeNode {
    protected List<MultiTreeNode> children;
    protected int val;

    public MultiTreeNode(int val) {
        this.val = val;
        this.children = new ArrayList<>();
    }

    public MultiTreeNode(int val, List<MultiTreeNode> children) {
        this.val = val;
        this.children = children;
    }
}