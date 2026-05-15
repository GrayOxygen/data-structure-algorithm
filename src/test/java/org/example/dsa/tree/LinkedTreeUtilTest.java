package org.example.dsa.tree;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;

class LinkedTreeUtilTest {
    // ==================================BFS层序遍历
    // START==================================

    /**
     * 199.二叉树的右视图（层序遍历）
     * 给定一个二叉树的 根节点 root，想象自己站在它的右侧，按照从顶部到底部的顺序，返回从右侧所能看到的节点值。
     * <p>
     * 示例 1：
     * 输入：root = [1,2,3,null,5,null,4]
     * 输出：[1,3,4]
     * 解释：
     * <p>
     * 示例 2：
     * 输入：root = [1,2,3,4,null,null,null,5]
     * 输出：[1,3]
     */
    @Test
    void rightSideView() {
        TreeNode root = new TreeNode(1);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(3);
        TreeNode node3 = new TreeNode(4);
        TreeNode node4 = new TreeNode(5);

        root.left = node1;
        root.right = node2;
        node1.left = node3;
        node3.left = node4;

        Assertions.assertEquals(Arrays.asList(1, 3, 4, 5), LinkedTreeUtil.rightSideView(root));
    }

    /**
     * 637.二叉树的层平均值（层序遍历）
     * 给定一个非空二叉树的根节点 root , 以数组的形式返回每一层节点的平均值。与实际答案相差 10-5 以内的答案可以被接受。
     * <p>
     * 示例 1：
     * 输入：root = [3,9,20,null,null,15,7]
     * 输出：[3.00000,14.50000,11.00000]
     * 解释：第 0 层的平均值为 3,第 1 层的平均值为 14.5,第 2 层的平均值为 11 。
     * 因此返回 [3, 14.5, 11] 。
     */
    @Test
    void averageOfLevels() {
        TreeNode root = new TreeNode(3);
        TreeNode node1 = new TreeNode(9);
        TreeNode node2 = new TreeNode(20);
        TreeNode node3 = new TreeNode(15);
        TreeNode node4 = new TreeNode(7);
        root.left = node1;
        root.right = node2;
        node2.left = node3;
        node2.right = node4;
        Assertions.assertEquals(Arrays.asList(3.0, 14.5, 11.0), LinkedTreeUtil.averageOfLevels(root));
    }

    /**
     * 515. 在每个树行中找最大值（层序遍历）
     * 给定一棵二叉树的根节点 root ，请找出该二叉树中每一层的最大值。
     * <p>
     * 示例1：
     * 输入: root = [1,3,2,5,3,null,9]
     * 输出: [1,3,9]
     * <p>
     * 示例2：
     * 输入: root = [1,2,3]
     * 输出: [1,3]
     */
    @Test
    void largestValue() {
        TreeNode root = new TreeNode(1);
        TreeNode node1 = new TreeNode(3);
        TreeNode node2 = new TreeNode(2);
        TreeNode node3 = new TreeNode(5);
        TreeNode node4 = new TreeNode(3);
        TreeNode node5 = new TreeNode(9);
        root.left = node1;
        root.right = node2;
        node1.left = node3;
        node1.right = node4;
        node2.right = node5;
        Assertions.assertEquals(Arrays.asList(1, 3, 9), LinkedTreeUtil.largestValue(root));
    }

    /**
     * 104. 二叉树的最大深度
     * 给定一个二叉树 root ，返回其最大深度。
     * 二叉树的 最大深度 是指从根节点到最远叶子节点的最长路径上的节点数。
     * <p>
     * 示例 1：
     * 输入：root = [3,9,20,null,null,15,7]
     * 输出：3
     */
    @Test
    void maxDepth() {
        TreeNode root = new TreeNode(3);
        TreeNode node1 = new TreeNode(9);
        TreeNode node2 = new TreeNode(20);
        TreeNode node3 = new TreeNode(15);
        TreeNode node4 = new TreeNode(7);
        root.left = node1;
        root.right = node2;
        node2.left = node3;
        node2.right = node4;

        Assertions.assertEquals(3, LinkedTreeUtil.maxDepth(root));
        // 很优雅
        Assertions.assertEquals(3, LinkedTreeUtil.maxDepthBackTracking(root));
    }

    /**
     * 429.N叉树的层序遍历
     * 给定一个 N 叉树，返回其节点值的层序遍历。（即从左到右，逐层遍历）。
     * 树的序列化输入是用层序遍历，每组子节点都由 null 值分隔（参见示例）。
     * <p>
     * 示例 1：
     * 输入：root = [1,null,3,2,4,null,5,6]
     * 输出：[[1],[3,2,4],[5,6]]
     */
    @Test
    void multiTreeNodeLevelOrder() {
        MultiTreeNode root = new MultiTreeNode(1);
        MultiTreeNode node1 = new MultiTreeNode(3);
        MultiTreeNode node2 = new MultiTreeNode(2);
        MultiTreeNode node3 = new MultiTreeNode(4);
        MultiTreeNode node4 = new MultiTreeNode(5);
        MultiTreeNode node5 = new MultiTreeNode(6);
        root.children = Arrays.asList(node1, node2, node3);
        node1.children = Arrays.asList(node4, node5);
        Assertions.assertEquals(Arrays.asList(
                Collections.singletonList(1),
                Arrays.asList(3, 2, 4),
                Arrays.asList(5, 6)), LinkedTreeUtil.multiNodeTreeLevelOrder(root));
    }

    /**
     * 107.二叉树的层次遍历II（层序遍历）
     * 给你二叉树的根节点 root ，返回其节点值 自底向上的层序遍历 。 （即按从叶子节点所在层到根节点所在的层，逐层从左向右遍历）
     * <p>
     * 示例 1：
     * 输入：root = [3,9,20,null,null,15,7]
     * 输出：[[15,7],[9,20],[3]]
     * <p>
     * 示例 2：
     * 输入：root = [1]
     * 输出：[[1]]
     * <p>
     * 示例 3：
     * 输入：root = []
     * 输出：[]
     */
    @Test
    void levelOrderBottom() {
        TreeNode root = new TreeNode(3);
        TreeNode node1 = new TreeNode(9);
        TreeNode node2 = new TreeNode(20);
        TreeNode node3 = new TreeNode(15);
        TreeNode node4 = new TreeNode(7);
        root.left = node1;
        root.right = node2;
        node2.left = node3;
        node2.right = node4;
        Assertions.assertEquals(Arrays.asList(
                Arrays.asList(15, 7),
                Arrays.asList(9, 20),
                Collections.singletonList(3)), LinkedTreeUtil.levelOrderBottom(root));
    }

    /**
     * 101. 对称二叉树（DFS, 层序遍历）
     * 给你一个二叉树的根节点 root ， 检查它是否轴对称。
     * <p>
     * 示例 1：
     * 输入：root = [1,2,2,3,4,4,3]
     * 输出：true
     */
    @Test
    void isSymmetric() {
        TreeNode root = new TreeNode(1);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(2);
        TreeNode node3 = new TreeNode(3);
        TreeNode node6 = new TreeNode(3);
        root.left = node1;
        root.right = node2;
        node1.right = node3;
        node2.right = node6;
        Assertions.assertFalse(LinkedTreeUtil.isSymmetric2(root));
        // DFS最佳：更简洁，平衡二叉树时，sc只需要O(logn)
        Assertions.assertFalse(LinkedTreeUtil.isSymmetric3(root));
    }

    /**
     * 100. 相同的树（DFS，层序遍历）
     * 给你两棵二叉树的根节点 p 和 q ，编写一个函数来检验这两棵树是否相同。
     * 如果两个树在结构上相同，并且节点具有相同的值，则认为它们是相同的。
     * <p>
     * 示例 1：
     * 输入：p = [1,2,3], q = [1,2,3]
     * 输出：true
     * <p>
     * 示例 2：
     * 输入：p = [1,2], q = [1,null,2]
     * 输出：false
     * <p>
     * 示例 3：
     * 输入：p = [1,2,1], q = [1,1,2]
     * 输出：false
     */
    @Test
    void isSameTree() {
        TreeNode root = new TreeNode(1);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(3);
        root.left = node1;
        // root.right = node2;

        TreeNode root2 = new TreeNode(1);
        TreeNode node3 = new TreeNode(2);
        TreeNode node4 = new TreeNode(3);
        // root2.left = node3;
        root2.right = node3;
        // DFS最佳：简洁
        Assertions.assertFalse(LinkedTreeUtil.isSameTree(root, root2));
        Assertions.assertFalse(LinkedTreeUtil.isSameTreeBFS(root, root2));
    }

    /**
     * 404. 左叶子之和（层序遍历）
     * 给定二叉树的根节点 root ，返回所有左叶子之和。
     * <p>
     * 示例 1：
     * 输入: root = [3,9,20,null,null,15,7]
     * 输出: 24
     * 解释: 在这个二叉树中，有两个左叶子，分别是 9 和 15，所以返回 24
     * <p>
     * 示例 2:
     * 输入: root = [1]
     * 输出: 0
     */
    @Test
    void sumOfLeftLeaves() {
        TreeNode root = new TreeNode(3);
        TreeNode node1 = new TreeNode(9);
        TreeNode node2 = new TreeNode(20);
        TreeNode node3 = new TreeNode(15);
        TreeNode node4 = new TreeNode(7);
        root.left = node1;
        root.right = node2;
        node2.left = node3;
        node2.right = node4;
        Assertions.assertEquals(24, LinkedTreeUtil.sumOfLeftLeaves(root));
    }

    /**
     * 513. 找树左下角的值（层序遍历）
     * 给定一个二叉树的 根节点 root，请找出该二叉树的 最底层 最左边 节点的值。
     * 假设二叉树中至少有一个节点。
     * <p>
     * 示例 1:
     * 输入: root = [2,1,3]
     * 输出: 1
     * <p>
     * 示例 2:
     * 输入: [1,2,3,4,null,5,6,null,null,7]
     * 输出: 7
     */
    @Test
    void findBottomLeft() {
        TreeNode root = new TreeNode(1);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(3);
        TreeNode node3 = new TreeNode(4);
        TreeNode node4 = new TreeNode(5);
        TreeNode node5 = new TreeNode(6);
        TreeNode node6 = new TreeNode(7);
        root.left = node1;
        root.right = node2;
        node1.left = node3;
        node2.left = node4;
        node2.right = node5;
        node4.left = node6;
        Assertions.assertEquals(7, LinkedTreeUtil.findBottomLeft(root));
    }

    /**
     * 116. 填充每个节点的下一个右侧节点指针 （117. 填充每个节点的下一个右侧节点指针 II给定普通二叉树，答案一模一样）
     * 给定一个 完美二叉树 ，其所有叶子节点都在同一层，每个父节点都有两个子节点。二叉树定义如下：
     * <p>
     * struct Node {
     * int val;
     * Node *left;
     * Node *right;
     * Node *next;
     * }
     * 填充它的每个 next 指针，让这个指针指向其下一个右侧节点。如果找不到下一个右侧节点，则将 next 指针设置为 NULL。
     * 初始状态下，所有 next 指针都被设置为 NULL。
     * <p>
     * 示例 1：
     * 输入：root = [1,2,3,4,5,6,7]
     * 输出：[1,#,2,3,#,4,5,6,7,#]
     * 解释：给定二叉树如图 A 所示，你的函数应该填充它的每个 next 指针，以指向其下一个右侧节点。
     * 序列化的输出按层序遍历排列，同一层节点由 next 指针连接，'#' 标志着每一层的结束。
     * 示例 2:
     * <p>
     * 输入：root = []
     * 输出：[]
     */
    @Test
    void connect() {
        Node root = new Node(1);
        Node node1 = new Node(2);
        Node node2 = new Node(3);
        Node node3 = new Node(4);
        Node node4 = new Node(5);
        Node node5 = new Node(6);
        Node node6 = new Node(7);
        root.left = node1;
        root.right = node2;
        node1.left = node3;
        node1.right = node4;
        node2.left = node5;
        node2.right = node6;
        LinkedTreeUtil.connect(root);
        Assertions.assertNull(root.next);
        Assertions.assertEquals(3, root.left.next.val);
        Assertions.assertNull(root.right.next);
        Assertions.assertEquals(5, root.left.left.next.val);
    }

    /**
     * 226. 翻转二叉树（层序遍历）
     * 示例 1：
     * 输入：root = [4,2,7,1,3,6,9]
     * 输出：[4,7,2,9,6,3,1]
     */
    @Test
    void invertTree() {
        TreeNode root = new TreeNode(4);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(7);
        TreeNode node3 = new TreeNode(1);
        TreeNode node4 = new TreeNode(3);
        TreeNode node5 = new TreeNode(6);
        TreeNode node6 = new TreeNode(9);
        root.left = node1;
        root.right = node2;
        node1.left = node3;
        node1.right = node4;
        node2.left = node5;
        node2.right = node6;
        // root = LinkedTreeUtil.invertTree(root);
        root = LinkedTreeUtil.invertTreeDFS(root);
        Assertions.assertEquals(4, root.val);
        Assertions.assertEquals(7, root.left.val);
        Assertions.assertEquals(2, root.right.val);
        Assertions.assertEquals(9, root.left.left.val);
        Assertions.assertEquals(6, root.left.right.val);
        Assertions.assertEquals(3, root.right.left.val);
        Assertions.assertEquals(1, root.right.right.val);
    }

    /**
     * 前序遍历多节点树（层序遍历）
     */
    @Test
    void multiNodeTreePreorder2() {
        MultiTreeNode root = new MultiTreeNode(1);
        MultiTreeNode node1 = new MultiTreeNode(3);
        MultiTreeNode node2 = new MultiTreeNode(2);
        MultiTreeNode node3 = new MultiTreeNode(4);
        MultiTreeNode node4 = new MultiTreeNode(5);
        MultiTreeNode node5 = new MultiTreeNode(6);
        root.children = Arrays.asList(node1, node2, node3);
        node1.children = Arrays.asList(node4, node5);
        Assertions.assertEquals(Arrays.asList(1, 3, 5, 6, 2, 4), LinkedTreeUtil.multiNodeTreePreorder(root));
    }

    // ==================================BFS层序遍历
    // END==================================

    // ==================================DFS START==================================

    /**
     * 559. N 叉树的最大深度（DFS）
     * 给定一个 N 叉树，找到其最大深度。
     * 最大深度是指从根节点到最远叶子节点的最长路径上的节点总数。
     * N 叉树输入按层序遍历序列化表示，每组子节点由空值分隔（请参见示例）。
     * <p>
     * 示例 1：
     * 输入：root = [1,null,3,2,4,null,5,6]
     * 输出：3
     * <p>
     * 示例 2：
     * 输入：root =
     * [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
     * 输出：5
     */
    @Test
    void nTreeMaxDepth() {
        MultiTreeNode root = new MultiTreeNode(1);
        MultiTreeNode node1 = new MultiTreeNode(3);
        MultiTreeNode node2 = new MultiTreeNode(2);
        MultiTreeNode node3 = new MultiTreeNode(4);
        MultiTreeNode node4 = new MultiTreeNode(5);
        MultiTreeNode node5 = new MultiTreeNode(6);
        List<MultiTreeNode> children = new ArrayList<>();
        children.add(node1);
        children.add(node2);
        children.add(node3);
        root.children = children;
        List<MultiTreeNode> children2 = new ArrayList<>();
        children2.add(node4);
        children2.add(node5);
        node1.children = children2;
        Assertions.assertEquals(3, LinkedTreeUtil.nTreeMaxDepth(root));
        Assertions.assertEquals(3, LinkedTreeUtil.nTreeMaxDepthBackTracking(root));
    }

    /**
     * 111. 二叉树的最小深度（DFS）
     * 给定一个二叉树，找出其最小深度。
     * 最小深度是从根节点到最近叶子节点的最短路径上的节点数量。
     * 说明：叶子节点是指没有子节点的节点。
     * <p>
     * 示例 1：
     * 输入：root = [3,9,20,null,null,15,7]
     * 输出：2
     */
    @Test
    void minDepth() {
        TreeNode root = new TreeNode(3);
        TreeNode node1 = new TreeNode(9);
        TreeNode node2 = new TreeNode(20);
        TreeNode node3 = new TreeNode(15);
        TreeNode node4 = new TreeNode(7);
        root.left = node1;
        root.right = node2;
        node2.left = node3;
        node2.right = node4;

        Assertions.assertEquals(2, LinkedTreeUtil.minDepth(root));
        Assertions.assertEquals(2, LinkedTreeUtil.minDepthDFS(root));
    }

    /**
     * 112. 路径总和（DFS）
     * 给你二叉树的根节点 root 和一个表示目标和的整数 targetSum 。判断该树中是否存在 根节点到叶子节点 的路径，
     * 这条路径上所有节点值相加等于目标和 targetSum 。如果存在，返回 true ；否则，返回 false 。
     * 叶子节点 是指没有子节点的节点。
     * <p>
     * 示例 1：
     * 输入：root = [5,4,8,11,null,13,4,7,2,null,null,null,1], targetSum = 22
     * 输出：true
     * 解释：等于目标和的根节点到叶节点路径如上图所示。
     * <p>
     * 示例 2：
     * 输入：root = [1,2,3], targetSum = 5
     * 输出：false
     * 解释：树中存在两条根节点到叶子节点的路径：
     * (1 --> 2): 和为 3
     * (1 --> 3): 和为 4
     * 不存在 sum = 5 的根节点到叶子节点的路径。
     * <p>
     * 示例 3：
     * 输入：root = [], targetSum = 0
     * 输出：false
     * 解释：由于树是空的，所以不存在根节点到叶子节点的路径。
     */
    @Test
    void hasPathSum() {
        TreeNode root = new TreeNode(1);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(3);
        root.left = node1;
        root.right = node2;
        Assertions.assertFalse(LinkedTreeUtil.hasPathSum(root, 5));
    }

    // /**
    // * 自己出题：求n叉树的最小深度
    // */
    // @Test
    // void nTreeMinDepth() {
    // MultiTreeNode root = new MultiTreeNode(1);
    // MultiTreeNode node1 = new MultiTreeNode(2);
    // MultiTreeNode node2 = new MultiTreeNode(3);
    // MultiTreeNode node3 = new MultiTreeNode(4);
    // MultiTreeNode node4 = new MultiTreeNode(5);
    // root.children = Arrays.asList(node1, node2, node3);
    // node3.children = Collections.singletonList(node4);
    // Assertions.assertEquals(2, LinkedTreeUtil.nTreeMinDepth(root));
    // Assertions.assertEquals(2, LinkedTreeUtil.nTreeMinDepthBackTracking(root));
    // }

    /**
     * 222. 完全二叉树的节点个数
     * 给你一棵 完全二叉树 的根节点 root ，求出该树的节点个数。
     * 完全二叉树 的定义如下：在完全二叉树中，除了最底层节点可能没填满外，其余每层节点数都达到最大值，
     * 并且最下面一层的节点都集中在该层最左边的若干位置。若最底层为第 h 层（从第 0 层开始），则该层包含 1~ 2h 个节点。
     * <p>
     * 示例 1：
     * 输入：root = [1,2,3,4,5,6]
     * 输出：6
     * <p>
     * 示例 2：
     * 输入：root = []
     * 输出：0
     * <p>
     * 示例 3：
     * 输入：root = [1]
     * 输出：1
     */
    @Test
    void countNodes() {
        TreeNode root = new TreeNode(1);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(3);
        TreeNode node3 = new TreeNode(4);
        TreeNode node4 = new TreeNode(5);
        TreeNode node5 = new TreeNode(6);
        root.left = node1;
        root.right = node2;
        node1.left = node3;
        node1.right = node4;
        node2.left = node5;

        Assertions.assertEquals(6, LinkedTreeUtil.countNodes(root));
        Assertions.assertEquals(6, LinkedTreeUtil.countNodesBackTracking(root));
    }

    /**
     * 110. 平衡二叉树（递归思想，或层序遍历）
     * 给定一个二叉树，判断它是否是 平衡二叉树
     * <p>
     * 示例 1：
     * 输入：root = [3,9,20,null,null,15,7]
     * 输出：true
     * <p>
     * 示例 2：
     * 输入：root = [1,2,2,3,3,null,null,4,4]
     * 输出：false
     * <p>
     * 示例 3：
     * 输入：root = []
     * 输出：true
     */
    @Test
    void isBalanced() {
        TreeNode root = new TreeNode(1);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(3);
        TreeNode node3 = new TreeNode(4);
        TreeNode node4 = new TreeNode(5);
        root.left = node1;
        root.right = node2;
        node2.left = node3;
        node2.right = node4;

        Assertions.assertTrue(LinkedTreeUtil.isBalanced(root));
        // 最佳实践
        Assertions.assertTrue(LinkedTreeUtil.isBalanced2(root));
        Assertions.assertTrue(LinkedTreeUtil.isBalancedLevelOrder(root));
    }

    /**
     * 257. 二叉树的所有路径（递归思想）
     * 给你一个二叉树的根节点 root ，按 任意顺序 ，返回所有从根节点到叶子节点的路径。
     * 叶子节点 是指没有子节点的节点。
     * <p>
     * 示例 1：
     * 输入：root = [1,2,3,null,5]
     * 输出：["1->2->5","1->3"]
     * <p>
     * 示例 2：
     * 输入：root = [1]
     * 输出：["1"]
     */
    @Test
    void binaryTreePaths() {
        TreeNode root = new TreeNode(1);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(3);
        TreeNode node3 = new TreeNode(5);
        root.left = node1;
        root.right = node2;
        node1.right = node3;
        // 最佳实践
        Assertions.assertEquals(Arrays.asList("1->2->5", "1->3"), LinkedTreeUtil.binaryTreePaths(root));
        Assertions.assertEquals(Arrays.asList("1->2->5", "1->3"), LinkedTreeUtil.binaryTreePaths2(root));
        Assertions.assertEquals(Arrays.asList("1->2->5", "1->3"), LinkedTreeUtil.binaryTreePathsBFS(root));
    }

    /**
     * 617. 合并二叉树
     * 给你两棵二叉树： root1 和 root2 。
     * 想象一下，当你将其中一棵覆盖到另一棵之上时，两棵树上的一些节点将会重叠（而另一些不会）。你需要将这两棵树合并成一棵新二叉树。
     * 合并的规则是：如果两个节点重叠，那么将这两个节点的值相加作为合并后节点的新值；否则，不为 null 的节点将直接作为新二叉树的节点。
     * 返回合并后的二叉树。
     * 注意: 合并过程必须从两个树的根节点开始。
     * <p>
     * 示例 1：
     * 输入：root1 = [1,3,2,5], root2 = [2,1,3,null,4,null,7]
     * 输出：[3,4,5,5,4,null,7]
     * <p>
     * 示例 2：
     * 输入：root1 = [1], root2 = [1,2]
     * 输出：[2,2]
     */
    @Test
    void mergeTrees() {
        TreeNode root1 = new TreeNode(1);
        TreeNode node1 = new TreeNode(3);
        TreeNode node2 = new TreeNode(2);
        TreeNode node3 = new TreeNode(5);
        root1.left = node1;
        root1.right = node2;
        node1.left = node3;

        TreeNode root2 = new TreeNode(2);
        TreeNode node5 = new TreeNode(1);
        TreeNode node6 = new TreeNode(3);
        TreeNode node7 = new TreeNode(4);
        TreeNode node8 = new TreeNode(7);

        root2.left = node5;
        root2.right = node6;
        node5.right = node7;
        node6.right = node8;
        // TreeNode root = LinkedTreeUtil.mergeTrees(root1, root2);
        TreeNode root = LinkedTreeUtil.mergeTreesBackTracking(root1, root2);
        Assertions.assertEquals(3, root.val);
        Assertions.assertEquals(4, root.left.val);
        Assertions.assertEquals(5, root.right.val);
        Assertions.assertEquals(5, root.left.left.val);
        Assertions.assertEquals(4, root.left.right.val);
        Assertions.assertEquals(7, root.right.right.val);
    }
    // ====================================DFS
    // END=====================================

    // ====================================构建树
    // START=====================================

    /**
     * 层序数组构建二叉树：示例：[1,2,3,null,4,5,null] 等。第二个元素不是null，null 表示该位置没有节点。不能用 2*i+1
     * 索引直接映射。
     */
    @Test
    void constructTreeWithLevelOrder() {
        TreeNode root = LinkedTreeUtil.constructTreeWithLevelOrder(new Integer[] { 1, 2, 3, null, 4, 5 });
        Assertions.assertEquals(1, root.val);
        Assertions.assertEquals(2, root.left.val);
        Assertions.assertEquals(3, root.right.val);
        Assertions.assertEquals(4, root.left.right.val);
    }

    /**
     * 层序数组构建n叉树：示例：1, null, 3, 2, 4, null, 5, 6 等。
     * null 表示读取children结束，x，null，children(a b c d...)，null，y，则children都是x的子节点
     */
    @Test
    void constructTreeWithNTree() {
        MultiTreeNode root = LinkedTreeUtil.constructTreeWithNTree(new Integer[] { 1, null, 3, 2, 4, null, 5, 6 });
        Assertions.assertEquals(1, root.val);
        Assertions.assertEquals(3, root.children.get(0).val);
        Assertions.assertEquals(2, root.children.get(1).val);
        Assertions.assertEquals(4, root.children.get(2).val);
        Assertions.assertEquals(5, root.children.get(0).children.get(0).val);
        Assertions.assertEquals(6, root.children.get(0).children.get(1).val);
    }

    /**
     * 最大二叉树的定义（LeetCode 654 原题）：
     * 给定一个不含重复元素的整数数组。一个以此数组构建的最大二叉树定义如下：
     * 二叉树的根是数组中的最大元素。
     * 左子树是通过数组中最大值左边部分构造出的最大二叉树。
     * 右子树是通过数组中最大值右边部分构造出的最大二叉树。
     */
    @Test
    void constructTree() {
        // null 和空数组
        Assertions.assertNull(LinkedTreeUtil.constructTree(null));
        Assertions.assertNull(LinkedTreeUtil.constructTree(new int[] {}));

        // 单节点
        TreeNode root = LinkedTreeUtil.constructTree(new int[] { 42 });
        Assertions.assertEquals(42, root.val);
        Assertions.assertNull(root.left);
        Assertions.assertNull(root.right);

        // 单调递增
        TreeNode inc = LinkedTreeUtil.constructTree(new int[] { 1, 2, 3 });
        Assertions.assertEquals(3, inc.val);
        Assertions.assertEquals(2, inc.left.val);
        Assertions.assertEquals(1, inc.left.left.val);

        // 单调递减
        TreeNode dec = LinkedTreeUtil.constructTree(new int[] { 3, 2, 1 });
        Assertions.assertEquals(3, dec.val);
        Assertions.assertEquals(2, dec.right.val);
        Assertions.assertEquals(1, dec.right.right.val);

        
        int[] nums = new int[] { 1, 5, 7, 2, 0, 10, 4 };
        TreeNode root1 = LinkedTreeUtil.constructTree(nums);
        TreeNode root2 = LinkedTreeUtil.constructTree2(nums);
        Assertions.assertTrue(LinkedTreeUtil.isSameTree(root1, root2));
    } 

    /**
     * 构建完全二叉树，数组不会有null，直接根据下标可以遍历
     */
    @Test
    void constructCompleteTree() {
        int[] nums = new int[] { 1, 2, 3, 4, 5 };
        TreeNode root = LinkedTreeUtil.constructCompleteTree(nums);
        Assertions.assertEquals(1, root.val);
        Assertions.assertEquals(2, root.left.val);
        Assertions.assertEquals(3, root.right.val);
        Assertions.assertEquals(4, root.left.left.val);
        Assertions.assertEquals(5, root.left.right.val);

        // 迭代版本应与递归版本结构一致
        TreeNode rootIter = LinkedTreeUtil.constructCompleteTreeIterative(nums);
        Assertions.assertTrue(LinkedTreeUtil.isSameTree(root, rootIter));
    }

    /**
     * 构建完全二叉树的边界情况: DFS最佳
     */
    @Test
    void constructCompleteTreeEdgeCases() {
        // null 输入
        Assertions.assertNull(LinkedTreeUtil.constructCompleteTree(null));
        Assertions.assertNull(LinkedTreeUtil.constructCompleteTreeIterative(null));

        // 空数组
        Assertions.assertNull(LinkedTreeUtil.constructCompleteTree(new int[] {}));
        Assertions.assertNull(LinkedTreeUtil.constructCompleteTreeIterative(new int[] {}));

        // 单节点
        TreeNode root = LinkedTreeUtil.constructCompleteTree(new int[] { 42 });
        Assertions.assertEquals(42, root.val);
        Assertions.assertNull(root.left);
        Assertions.assertNull(root.right);
    }
    
    /**
     * 中序和前序数组构建树（map存中序根，算leftsize，递归）
     */
    @Test
    void buildTreeWithInPreArray() {
        TreeNode root = LinkedTreeUtil.buildTreeWithInPre(new int[] { 9, 3, 15, 20, 7 }, new int[] { 9, 15, 7, 20, 3 });
        Assertions.assertEquals(9, root.val);
        Assertions.assertEquals(15, root.right.val);
        Assertions.assertEquals(3, root.right.left.val);
        Assertions.assertEquals(7, root.right.right.val);
        Assertions.assertEquals(20, root.right.right.left.val);
    }

    /**
     * 106. 从中序与后序遍历序列构造二叉树（map存中序根，算leftsize，递归）
     * 给定两个整数数组 inorder 和 postorder ，其中 inorder 是二叉树的中序遍历， postorder
     * 是同一棵树的后序遍历，请你构造并返回这颗 二叉树 。
     * <p>
     * 示例 1:
     * 输入：inorder = [9,3,15,20,7], postorder = [9,15,7,20,3]
     * 输出：[3,9,20,null,null,15,7]
     * <p>
     * 示例 2:
     * 输入：inorder = [-1], postorder = [-1]
     * 输出：[-1]
     */
    @Test
    void buildTreeWithInPostArray() {
        TreeNode root = LinkedTreeUtil.buildTreeWithInPost(new int[] { 9, 3, 15, 20, 7 },
                new int[] { 9, 15, 7, 20, 3 });
        Assertions.assertEquals(3, root.val);
        Assertions.assertEquals(9, root.left.val);
        Assertions.assertEquals(15, root.right.left.val);
        Assertions.assertEquals(7, root.right.right.val);
    }

    /**
     * 95. 不同的二叉搜索树 II（catalan递推求种数，这里只不过是记录下每一个path）
     * 给你一个整数 n ，请你生成并返回所有由 n 个节点组成且节点值从 1 到 n 互不相同的不同 二叉搜索树 。可以按 任意顺序 返回答案。
     * <p>
     * 示例 1：
     * 输入：n = 3
     * 输出：[[1,null,2,null,3],[1,null,3,2],[2,1,3],[3,1,null,null,2],[3,2,null,1]]
     * 示例 2：
     * 输入：n = 1
     * 输出：[[1]]
     */
    @Test
    void generateBST() {
        List<TreeNode> res = LinkedTreeUtil.generateBST(3);
        Assertions.assertNotNull(res);
    }

    /**
     * 返回所有圆括号种类：round brackets就可以看成树，请参考dp中对catalan的介绍，(A)B看成树结构，A为左子树，B为右子树
     * <p>
     * 示例 1：
     * 输入：n = 3
     * 输出：()()(), ()(()), (())(), (()()), ((()))
     */
    @Test
    void generateBracket() {
        List<String> res = LinkedTreeUtil.generateBracket(3);
        List<String> expected = Arrays.asList("()()()", "()(())", "(())()", "(()())", "((()))");
        Assertions.assertEquals(new HashSet<>(expected), new HashSet<>(res));
    }

    /**
     * 108. 将有序数组转换为二叉搜索树
     * 给你一个整数数组 nums ，其中元素已经按 升序 排列，请你将其转换为一棵 平衡 二叉搜索树。
     * <p>
     * 示例 1：
     * 输入：nums = [-10,-3,0,5,9]
     * 输出：[0,-3,9,-10,null,5]
     * 解释：[0,-10,5,null,-3,null,9] 也将被视为正确答案：
     * <p>
     * 示例 2：
     * 输入：nums = [1,3]
     * 输出：[3,1]
     * 解释：[1,null,3] 和 [3,1] 都是高度平衡二叉搜索树。
     */
    @Test
    void sortedArrayToBST() {
        TreeNode root = new TreeNode(0);
        TreeNode node1 = new TreeNode(-10);
        TreeNode node2 = new TreeNode(-3);
        TreeNode node3 = new TreeNode(5);
        TreeNode node4 = new TreeNode(9);
        root.left = node1;
        root.right = node3;

        node1.right = node2;
        node3.right = node4;
        // 光知道有序数组，无法确定唯一的树结构
        TreeNode res = LinkedTreeUtil.sortedArrayToBST(new int[] { -10, -3, 0, 5, 9 });
        Assertions.assertEquals(res.val, root.val);
        Assertions.assertEquals(res.left.val, root.left.val);
        Assertions.assertEquals(res.right.val, root.right.val);
        Assertions.assertEquals(res.left.right.val, root.left.right.val);
        Assertions.assertEquals(res.right.right.val, root.right.right.val);
    }

    // ====================================构建树
    // END=====================================

    // ====================================BST二叉搜索树
    // START=====================================

    /**
     * 700. 二叉搜索树中的搜索 （DFS）
     * 给定二叉搜索树（BST）的根节点 root 和一个整数值 val。
     * 你需要在 BST 中找到节点值等于 val 的节点。 返回以该节点为根的子树。 如果节点不存在，则返回 null 。
     * <p>
     * 示例 1:
     * 输入：root = [4,2,7,1,3], val = 2
     * 输出：[2,1,3]
     * <p>
     * 示例 2:
     * 输入：root = [4,2,7,1,3], val = 5
     * 输出：[]
     */
    @Test
    void searchBST() {
        TreeNode root = new TreeNode(4);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(7);
        TreeNode node3 = new TreeNode(1);
        TreeNode node4 = new TreeNode(3);
        root.left = node1;
        root.right = node2;
        node1.left = node3;
        node1.right = node4;
        TreeNode res = LinkedTreeUtil.searchBST(root, 2);
        Assertions.assertEquals(2, res.val);
        Assertions.assertEquals(3, res.left.val);
        Assertions.assertEquals(4, res.right.val);
    }

    /**
     * 98. 验证二叉搜索树（中序或递归：prev思想，处理当前和之前节点的值）
     * 给你一个二叉树的根节点 root ，判断其是否是一个有效的二叉搜索树。
     * 有效 二叉搜索树定义如下：
     * 节点的左子树只包含 严格小于 当前节点的数。
     * 节点的右子树只包含 严格大于 当前节点的数。
     * 所有左子树和右子树自身必须也是二叉搜索树。
     * <p>
     * 示例 1：
     * 输入：root = [2,1,3]
     * 输出：true
     * <p>
     * 示例 2：
     * 输入：root = [5,1,4,null,null,3,6]
     * 输出：false
     * 解释：根节点的值是 5 ，但是右子节点的值是 4 。
     */
    @Test
    void isValidBST() {
        TreeNode root = new TreeNode(5);
        TreeNode node1 = new TreeNode(1);
        TreeNode node2 = new TreeNode(6);
        TreeNode node3 = new TreeNode(3);
        TreeNode node4 = new TreeNode(7);
        root.left = node1;
        root.right = node2;
        node2.left = node3;
        node2.right = node4;
        Assertions.assertTrue(LinkedTreeUtil.isValidBSTBFS(root));
        Assertions.assertTrue(LinkedTreeUtil.isValidBSTDFS(root));
    }

    /**
     * 530. 二叉搜索树的最小绝对差（中序或递归：prev思想，处理当前和之前节点的值）
     * 给你一个二叉搜索树的根节点 root ，返回 树中任意两不同节点值之间的最小差值 。
     * 差值是一个正数，其数值等于两值之差的绝对值。
     * <p>
     * 示例 1：
     * 输入：root = [4,2,6,1,3]
     * 输出：1
     * <p>
     * 示例 2：
     * 输入：root = [1,0,48,null,null,12,49]
     * 输出：1
     */
    @Test
    void getMinimumDifference() {
        TreeNode root = new TreeNode(5);
        TreeNode node1 = new TreeNode(1);
        TreeNode node2 = new TreeNode(6);
        TreeNode node3 = new TreeNode(3);
        TreeNode node4 = new TreeNode(7);
        root.left = node1;
        root.right = node2;
        node2.left = node3;
        node2.right = node4;
        Assertions.assertEquals(1, LinkedTreeUtil.getMinimumDifference(root));
        Assertions.assertEquals(1, LinkedTreeUtil.getMinDiffDFS(root));
    }

    /**
     * 501. 二叉搜索树中的众数（中序遍历：prev思想）
     * 给你一个含重复值的二叉搜索树（BST）的根节点 root ，找出并返回 BST 中的所有 众数（即，出现频率最高的元素）。
     * 如果树中有不止一个众数，可以按 任意顺序 返回。
     * 假定 BST 满足如下定义：
     * 结点左子树中所含节点的值 小于等于 当前节点的值
     * 结点右子树中所含节点的值 大于等于 当前节点的值
     * 左子树和右子树都是二叉搜索树
     * <p>
     * 示例 1：
     * 输入：root = [1,null,2,2]
     * 输出：[2]
     * <p>
     * 示例 2：
     * 输入：root = [0]
     * 输出：[0]
     */
    @Test
    void findMode() {
        TreeNode root = new TreeNode(1);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(2);
        root.right = node1;
        node1.left = node2;
        Assertions.assertEquals(2, LinkedTreeUtil.findMode(root));
    }

    /**
     * 236. 二叉树的最近公共祖先（DFS）
     * 给定一个二叉树, 找到该树中两个指定节点的最近公共祖先。
     * 百度百科中最近公共祖先的定义为：“对于有根树 T 的两个节点 p、q，最近公共祖先表示为一个节点 x，
     * 满足 x 是 p、q 的祖先且 x 的深度尽可能大（一个节点也可以是它自己的祖先）。”
     * <p>
     * 示例 1：
     * 输入：root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1
     * 输出：3
     * 解释：节点 5 和节点 1 的最近公共祖先是节点 3 。
     * <p>
     * 示例 2：
     * 输入：root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 4
     * 输出：5
     * 解释：节点 5 和节点 4 的最近公共祖先是节点 5 。因为根据定义最近公共祖先节点可以为节点本身。
     * <p>
     * 示例 3：
     * 输入：root = [1,2], p = 1, q = 2
     * 输出：1
     */
    @Test
    void lowestCommonAncestor() {
        TreeNode root = new TreeNode(3);
        TreeNode node1 = new TreeNode(5);
        TreeNode node2 = new TreeNode(1);
        TreeNode node3 = new TreeNode(6);
        TreeNode node4 = new TreeNode(2);
        TreeNode node5 = new TreeNode(0);
        TreeNode node6 = new TreeNode(8);
        TreeNode node7 = new TreeNode(7);
        TreeNode node8 = new TreeNode(4);
        root.left = node1;
        root.right = node2;
        node2.left = node3;
        node2.right = node4;

        node1.left = node3;
        node1.right = node4;

        node4.left = node7;
        node4.right = node8;

        node2.left = node5;
        node2.right = node6;
        Assertions.assertEquals(5, LinkedTreeUtil.lowestCommonAncestorBackTracking(root, node1, node8).val);
        Assertions.assertEquals(5, LinkedTreeUtil.lowestCommonAncestor(root, node1, node8).val);
    }

    /**
     * 235. 二叉搜索树的最近公共祖先（利用BST特性：如p.val<root.val && q.val <root.val）
     * 给定一个二叉搜索树, 找到该树中两个指定节点的最近公共祖先。
     * 百度百科中最近公共祖先的定义为：“对于有根树 T 的两个结点 p、q，最近公共祖先表示为一个结点 x，
     * 满足 x 是 p、q 的祖先且 x 的深度尽可能大（一个节点也可以是它自己的祖先）。”
     * 例如，给定如下二叉搜索树: root = [6,2,8,0,4,7,9,null,null,3,5]
     * <p>
     * 示例 1:
     * 输入: root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 8
     * 输出: 6
     * 解释: 节点 2 和节点 8 的最近公共祖先是 6。
     * <p>
     * 示例 2:
     * 输入: root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 4
     * 输出: 2
     * 解释: 节点 2 和节点 4 的最近公共祖先是 2, 因为根据定义最近公共祖先节点可以为节点本身。
     */
    @Test
    void lowestCommonAncestorBST() {
        TreeNode root = new TreeNode(6);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(8);
        TreeNode node3 = new TreeNode(0);
        TreeNode node4 = new TreeNode(4);
        TreeNode node5 = new TreeNode(7);
        TreeNode node6 = new TreeNode(9);
        TreeNode node7 = new TreeNode(3);
        TreeNode node8 = new TreeNode(5);
        root.left = node1;
        root.right = node2;

        node1.left = node3;
        node1.right = node4;

        node4.left = node7;
        node4.right = node8;

        node2.left = node5;
        node2.right = node6;
        Assertions.assertEquals(5, LinkedTreeUtil.lowestCommonAncestorBST(root, node1, node8).val);
    }

    /**
     * 701. 二叉搜索树中的插入操作（修改BST结构）
     * 给定二叉搜索树（BST）的根节点 root 和要插入树中的值 value ，将值插入二叉搜索树。 返回插入后二叉搜索树的根节点。
     * 输入数据 保证 ，新值和原始二叉搜索树中的任意节点值都不同。
     * 注意，可能存在多种有效的插入方式，只要树在插入后仍保持为二叉搜索树即可。 你可以返回 任意有效的结果 。
     * <p>
     * 示例 1：
     * 输入：root = [4,2,7,1,3], val = 5
     * 输出：[4,2,7,1,3,5]
     * 解释：另一个满足题目要求可以通过的树是：
     * <p>
     * 示例 2：
     * 输入：root = [40,20,60,10,30,50,70], val = 25
     * 输出：[40,20,60,10,30,50,70,null,null,25]
     * <p>
     * 示例 3：
     * 输入：root = [4,2,7,1,3,null,null,null,null,null,null], val = 5
     * 输出：[4,2,7,1,3,5]
     */
    @Test
    void insertIntoBST() {
        TreeNode root = new TreeNode(4);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(7);
        TreeNode node3 = new TreeNode(1);
        TreeNode node4 = new TreeNode(3);
        root.left = node1;
        root.right = node2;

        node1.left = node3;
        node1.right = node4;
        // 光知道有序数组，无法确定唯一的树结构
        TreeNode res = LinkedTreeUtil.insertIntoBSTLevelOrder(root, 5);
        // TODO ...
    }

    /**
     * 450. 删除二叉搜索树中的节点（修改BST结构）
     * 给定一个二叉搜索树的根节点 root 和一个值 key，删除二叉搜索树中的 key 对应的节点，并保证二叉搜索树的性质不变。
     * 返回二叉搜索树（有可能被更新）的根节点的引用。
     * 一般来说，删除节点可分为两个步骤：
     * 首先找到需要删除的节点；
     * 如果找到了，删除它。
     * <p>
     * 示例 1:
     * 输入：root = [5,3,6,2,4,null,7], key = 3
     * 输出：[5,4,6,2,null,null,7]
     * 解释：给定需要删除的节点值是 3，所以我们首先找到 3 这个节点，然后删除它。
     * 一个正确的答案是 [5,4,6,2,null,null,7], 如下图所示。
     * 另一个正确答案是 [5,2,6,null,4,null,7]。
     * <p>
     * 示例 2:
     * 输入: root = [5,3,6,2,4,null,7], key = 0
     * 输出: [5,3,6,2,4,null,7]
     * 解释: 二叉树不包含值为 0 的节点
     * <p>
     * 示例 3:
     * 输入: root = [], key = 0
     * 输出: []
     */
    @Test
    void deleteNode() {
        TreeNode root = new TreeNode(5);
        TreeNode node1 = new TreeNode(3);
        TreeNode node2 = new TreeNode(6);
        TreeNode node3 = new TreeNode(2);
        TreeNode node4 = new TreeNode(4);
        TreeNode node5 = new TreeNode(7);
        root.left = node1;
        root.right = node2;

        node1.left = node3;
        node1.right = node4;
        node2.right = node5;
        TreeNode res = LinkedTreeUtil.deleteNode(root, 5);
    }

    /**
     * 669. 修剪二叉搜索树（修改BST结构，DFS，值的范围）
     * 给你二叉搜索树的根节点 root ，同时给定最小边界low 和最大边界 high。通过修剪二叉搜索树，使得所有节点的值在[low, high]中。
     * 修剪树 不应该 改变保留在树中的元素的相对结构 (即，如果没有被移除，原有的父代子代关系都应当保留)。 可以证明，存在 唯一的答案 。
     * 所以结果应当返回修剪好的二叉搜索树的新的根节点。注意，根节点可能会根据给定的边界发生改变。
     * <p>
     * 示例 1：
     * 输入：root = [1,0,2], low = 1, high = 2
     * 输出：[1,null,2]
     * <p>
     * 示例 2：
     * 输入：root = [3,0,4,null,2,null,null,1], low = 1, high = 3
     * 输出：[3,2,null,1]
     */
    @Test
    void trimBST() {
        TreeNode root = new TreeNode(1);
        TreeNode node1 = new TreeNode(0);
        TreeNode node2 = new TreeNode(2);
        root.left = node1;
        root.right = node2;

        TreeNode res = LinkedTreeUtil.trimBST(root, 1, 2);
        Assertions.assertEquals(res.val, 1);
        Assertions.assertEquals(res.right.val, 2);
        Assertions.assertEquals(res.left, null);
    }

    /**
     * 538. 把二叉搜索树转换为累加树
     * 给出二叉 搜索 树的根节点，该树的节点值各不相同，请你将其转换为累加树（Greater Sum Tree），
     * 使每个节点 node 的新值等于原树中大于或等于 node.val 的值之和。
     * 提醒一下，二叉搜索树满足下列约束条件：
     * 节点的左子树仅包含键 小于 节点键的节点。
     * 节点的右子树仅包含键 大于 节点键的节点。
     * 左右子树也必须是二叉搜索树。
     * 注意：本题和 1038:
     * https://leetcode-cn.com/problems/binary-search-tree-to-greater-sum-tree/ 相同
     * <p>
     * 示例 1：
     * 输入：[4,1,6,0,2,5,7,null,null,null,3,null,null,null,8]
     * 输出：[30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]
     * <p>
     * 示例 2：
     * 输入：root = [0,null,1]
     * 输出：[1,null,1]
     * <p>
     * 示例 3：
     * 输入：root = [1,0,2]
     * 输出：[3,3,2]
     * <p>
     * 示例 4：
     * 输入：root = [3,2,4,1]
     * 输出：[7,9,4,10]
     */
    @Test
    void convertBST() {
        TreeNode root = new TreeNode(1);
        TreeNode node1 = new TreeNode(0);
        TreeNode node2 = new TreeNode(2);
        root.left = node1;
        root.right = node2;

        TreeNode res = LinkedTreeUtil.convertBST(root);
        Assertions.assertEquals(res.val, 3);
        Assertions.assertEquals(res.left.val, 3);
        Assertions.assertEquals(res.right.val, 2);
    }

    // ====================================BST二叉搜索树
    // END=====================================

}