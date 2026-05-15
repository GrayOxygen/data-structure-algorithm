package org.example.dsa.tree;

import java.util.*;
import java.util.stream.Collectors;

public class LinkedTreeUtil {
    /**
     * 后序遍历 + 自底向上
     * tc：O(n)，sc：O(h)
     *
     * @param root
     * @param p
     * @param q
     * @return
     */
    public static TreeNode lowestCommonAncestorBackTracking(TreeNode root, TreeNode p, TreeNode q) {
        if (null == root || root == p || root == q)
            return root;
        TreeNode left = lowestCommonAncestorBackTracking(root.left, p, q);
        TreeNode right = lowestCommonAncestorBackTracking(root.right, p, q);
        if (null != left && null != right)
            return root;
        return null == left ? right : left;
    }

    /**
     * 利用有序性剪枝
     *
     * @param root
     * @param p
     * @param q
     * @return
     */
    public static TreeNode lowestCommonAncestorBST(TreeNode root, TreeNode p, TreeNode q) {
        while (null != root) {
            if (p.val < root.val && q.val < root.val) {
                root = root.left;
            } else if (p.val > root.val && q.val > root.val) {
                root = root.right;
            } else {
                return root;
            }
        }
        return root;
    }

    /**
     * 二分查找法，中点可以确定根
     * *******注意：有序数组（中序数组）中通过中点构建出的树，是平衡的*******
     *
     * @param nums
     * @return
     */
    public static TreeNode sortedArrayToBST(int[] nums) {
        if (null == nums || nums.length < 1)
            return null;
        return sortedArrayToBSTBackTracking(nums, 0, nums.length - 1);
    }

    public static TreeNode sortedArrayToBSTBackTracking(int[] nums, int start, int end) {
        if (start > end)
            return null;
        int mid = start + ((end - start) >> 1);
        TreeNode root = new TreeNode(nums[mid]);
        root.left = sortedArrayToBSTBackTracking(nums, start, mid - 1);
        root.right = sortedArrayToBSTBackTracking(nums, mid + 1, end);
        return root;
    }

    /**
     * 层序遍历，保存每个节点的路径，标记具有两个节点的路径
     *
     * @param root
     * @param p
     * @param q
     * @return
     */
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        Queue<TreeNode> queue = new LinkedList<>();
        parent.put(root, null);
        queue.offer(root);

        // BFS 建立 parent 映射，直到找到 p 和 q
        while (!parent.containsKey(p) || !parent.containsKey(q)) {
            TreeNode node = queue.poll();
            if (node.left != null) {
                parent.put(node.left, node);
                queue.offer(node.left);
            }
            if (node.right != null) {
                parent.put(node.right, node);
                queue.offer(node.right);
            }
        }

        // 用 Set 保存 p 的所有祖先
        Set<TreeNode> ancestors = new HashSet<>();
        while (p != null) {
            ancestors.add(p);
            p = parent.get(p);
        }

        // 从 q 向上找，遇到的第一个公共节点就是最近公共祖先
        while (!ancestors.contains(q)) {
            q = parent.get(q);
        }
        return q;
    }

    /**
     * 中序遍历得到递增数列，最小值一定是相邻两个数之间
     *
     * @param root
     * @return
     */
    public static int getMinimumDifference(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        int min = Integer.MAX_VALUE;
        Integer prev = null;
        TreeNode curNode = root;
        while (null != curNode || !stack.isEmpty()) {
            // 循环压左
            while (null != curNode) {
                stack.push(curNode);
                curNode = curNode.left;
            }
            // 弹出访问根
            TreeNode node = stack.pop();
            // 特定逻辑
            if (null != prev) {// 第一次不计算
                min = Math.min(min, Math.abs(node.val - prev));
            }
            prev = node.val;
            // 然后转向右
            curNode = node.right;
        }
        return min;
    }

    static Integer minDiff = Integer.MIN_VALUE;
    static TreeNode prev = null;

    public static int getMinDiffDFS(TreeNode root) {
        inorderDFS(root);
        return minDiff;
    }

    public static void inorderDFS(TreeNode root) {
        if (null == root)
            return;
        getMinDiffDFS(root.left);

        if (prev != null) {
            minDiff = Math.min(minDiff, root.val - prev.val);
        }
        prev = root;

        getMinDiffDFS(root.right);
    }

    /**
     * 中序遍历处理二叉搜索树：找到重复数字最大个数的那一批，不必用map，因为可以动态确定最大的那一批
     * 相同的值在中序遍历中一定连续出现
     *
     * @param root
     * @return
     */
    public static int[] findMode(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curNode = root;
        int count = 0;
        int maxCount = Integer.MIN_VALUE;
        Integer prev = Integer.MIN_VALUE;
        List<Integer> res = new ArrayList<>();
        while (null != curNode || !stack.isEmpty()) {
            // 循环压左
            while (null != curNode) {
                stack.push(curNode);
                curNode = curNode.left;
            }
            // 弹出访问根
            TreeNode node = stack.pop();

            // 更新计数
            if (node.val == prev) {
                count++;
            } else {
                count = 1;
            }

            // 更新结果
            if (count > maxCount) {
                maxCount = count;
                res.clear();
                res.add(node.val);
            } else if (count == maxCount) {
                res.add(node.val);
            }

            prev = node.val;
            // 然后转向右
            curNode = node.right;
        }

        return res.stream().mapToInt(i -> i).toArray();
    }

    /**
     * 中序遍历：二叉搜索树结果递增
     *
     * @param root
     * @return
     */
    public static boolean isValidBSTBFS(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curNode = root;
        long prev = Long.MIN_VALUE;
        while (!stack.isEmpty() || null != curNode) {
            // 循环压左
            while (null != curNode) {
                stack.push(curNode);
                curNode = curNode.left;
            }
            // 弹出访问根
            TreeNode node = stack.pop();

            // 限制条件
            if (prev >= node.val)
                return false;
            prev = node.val;

            // 然后转向右
            curNode = node.right;
        }
        return true;
    }

    public static boolean isValidBSTDFS(TreeNode root) {
        if (null == root)
            return true;
        return isValidBSTHelper(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public static boolean isValidBSTHelper(TreeNode node, long min, long max) {
        if (null == node)
            return true;
        if (node.val <= min || node.val >= max)
            return false;
        return isValidBSTHelper(node.left, min, node.val) && isValidBSTHelper(node.right, node.val, max);
    }

    /**
     * 二叉搜索树，递归存在可比性，所以可以决定左右分支走向，同样，层序遍历其实找到那个点直接返回也可以
     *
     * @param root
     * @param val
     * @return
     */
    public static TreeNode searchBST(TreeNode root, int val) {
        if (null == root)
            return null;
        if (root.val == val)
            return root;
        if (root.val > val)
            return searchBST(root.left, val);
        return searchBST(root.right, val);
    }

    /**
     * 层序遍历queue，面向对象设计（带有一定逻辑的，就封装成对象放在queue中）
     *
     * @param root1
     * @param root2
     * @return
     */
    public static TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if (null == root1)
            return root2;
        if (null == root2)
            return root1;
        Queue<TreeNode[]> levelQueue = new LinkedList<>();
        levelQueue.offer(new TreeNode[] { root1, root2 });
        while (!levelQueue.isEmpty()) {
            TreeNode[] twoNode = levelQueue.poll();
            TreeNode node1 = twoNode[0];
            TreeNode node2 = twoNode[1];
            node1.val += node2.val;
            if (null != node1.left && null != node2.left) {
                levelQueue.offer(new TreeNode[] { node1.left, node2.left });
            } else if (null == node1.left) {
                node1.left = node2.left;
            }

            if (null != node1.right && null != node2.right) {
                levelQueue.offer(new TreeNode[] { node1.right, node2.right });
            } else if (null == node1.right) {
                node1.right = node2.right;
            }
        }
        return root1;
    }

    public static TreeNode mergeTreesBackTracking(TreeNode root1, TreeNode root2) {
        if (null == root1)
            return root2;
        if (null == root2)
            return root1;
        TreeNode curRootNode = new TreeNode(root1.val + root2.val);
        curRootNode.left = mergeTreesBackTracking(root1.left, root2.left);
        curRootNode.right = mergeTreesBackTracking(root1.right, root2.right);
        return curRootNode;
    }

    public static TreeNode buildTreeWithInPost(int[] inorder, int[] postorder) {
        if (null == inorder || null == postorder || (inorder.length != postorder.length))
            return null;
        Map<Integer, Integer> inMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++)
            inMap.put(inorder[i], i);
        return buildWithPost(inorder, 0, inorder.length - 1,
                postorder, 0, postorder.length - 1, inMap);
    }

    /**
     * 根据中序、后序数组构建数组
     *
     * @param inorder
     * @param inL
     * @param inR
     * @param postorder
     * @param postL
     * @param postR
     * @return
     */
    public static TreeNode buildWithPost(int[] inorder, int inL, int inR,
            int[] postorder, int postL,
            int postR, Map<Integer, Integer> inMap) {
        if (postL > postR || inL > inR)
            return null;
        TreeNode root = new TreeNode(postorder[postR]);
        int idx = inMap.get(root.val);
        int leftSize = idx - inL;
        root.left = buildWithPost(inorder, inL, idx - 1,
                postorder, postL, postL + leftSize - 1, inMap);
        root.right = buildWithPost(inorder, idx + 1, inR,
                postorder, postL + leftSize, postR - 1, inMap);
        return root;
    }

    public static TreeNode buildTreeWithInPre(int[] inorder, int[] preorder) {
        if (inorder == null || preorder == null || inorder.length != preorder.length)
            return null;
        Map<Integer, Integer> inMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++)
            inMap.put(inorder[i], i);
        return buildTreeWithInPreBackTracking(inorder, 0, inorder.length - 1,
                preorder, 0, preorder.length - 1, inMap);
    }

    /**
     * 根据中序、前序数组构建数组
     *
     * @param inorder
     * @param inL
     * @param inR
     * @param preorder
     * @param preL
     * @param preR
     * @param inMap    优化查询根节点
     * @return
     */
    private static TreeNode buildTreeWithInPreBackTracking(int[] inorder, int inL, int inR,
            int[] preorder, int preL, int preR,
            Map<Integer, Integer> inMap) {
        if (preL > preR)
            return null;
        TreeNode root = new TreeNode(preorder[preL]);
        int idx = inMap.get(root.val); // 根在中序里的位置
        int leftSize = idx - inL;
        root.left = buildTreeWithInPreBackTracking(inorder, inL, idx - 1,
                preorder, preL + 1, preL + leftSize, inMap);
        root.right = buildTreeWithInPreBackTracking(inorder, idx + 1, inR,
                preorder, preL + leftSize + 1, preR, inMap);
        return root;
    }

    /**
     * DFS深度搜索
     * tc: O(n), sc: O(n)，平衡二叉树时，sc: O(logn)
     * 
     * @param p
     * @param q
     * @return
     */
    public static boolean isSameTree(TreeNode p, TreeNode q) {
        if (null == p && null == q)
            return true;
        if (null == p ^ null == q)
            return false;
        if (p.val != q.val)
            return false;
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    /**
     * BFS广度搜索
     *
     * @param p
     * @param q
     * @return
     */
    public static boolean isSameTreeBFS(TreeNode p, TreeNode q) {
        if (null == p && null == q)
            return true;
        if (null == p ^ null == q)
            return false;
        Queue<TreeNode> pLevelQueue = new LinkedList<>();
        Queue<TreeNode> qLevelQueue = new LinkedList<>();
        pLevelQueue.offer(p);
        qLevelQueue.offer(q);
        while (!pLevelQueue.isEmpty() && !qLevelQueue.isEmpty()) {
            int size1 = pLevelQueue.size();
            int size2 = qLevelQueue.size();
            if (size1 != size2)
                return false;
            for (int i = 0; i < size1; i++) {
                TreeNode pNode = pLevelQueue.poll();
                TreeNode qNode = qLevelQueue.poll();
                if (pNode.val != qNode.val)
                    return false;
                // 必须要判断左右节点，否则后面offer，对于null 2, 2 null这种分支就相等了
                if (null == pNode.left ^ null == qNode.left)
                    return false;
                if (null == pNode.right ^ null == qNode.right)
                    return false;

                if (null != pNode.left)
                    pLevelQueue.offer(pNode.left);
                if (null != pNode.right)
                    pLevelQueue.offer(pNode.right);
                if (null != qNode.left)
                    qLevelQueue.offer(qNode.left);
                if (null != qNode.right)
                    qLevelQueue.offer(qNode.right);
            }
        }
        return true;
    }

    /**
     * *********利用二叉搜索树的大小特性*********
     *
     * @param root
     * @param val
     * @return
     */
    public static TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode cur = root;
        while (true) {
            if (val < cur.val) {
                if (null == cur.left) {
                    cur.left = new TreeNode(val);
                    break;
                } else {
                    cur = cur.left;
                }
            } else if (val > cur.val) {
                if (null == cur.right) {
                    cur.right = new TreeNode(val);
                    break;
                } else {
                    cur = cur.right;
                }
            }
        }
        return root;
    }

    /**
     * 层序遍历找到第一个符合条件插入的就插入，就能得到一个（任意的）二叉搜索树；
     * *******要保证是平衡的，就要通过有序数组中二分查找来做。*******
     *
     * @param root
     * @param val
     * @return
     */
    public static TreeNode insertIntoBSTLevelOrder(TreeNode root, int val) {
        if (root == null)
            return new TreeNode(val);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (val < node.val) {
                if (node.left == null) {
                    node.left = new TreeNode(val);
                    break;
                } else {
                    queue.offer(node.left);
                }
            } else { // val > node.val
                if (node.right == null) {
                    node.right = new TreeNode(val);
                    break;
                } else {
                    queue.offer(node.right);
                }
            }
        }
        return root;
    }

    /**
     * *********利用大小特性*********
     *
     * @param root
     * @param key
     * @return
     */
    public static TreeNode deleteNode(TreeNode root, int key) {
        if (null == root)
            return root;
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        } else {
            if (null == root.left)
                return root.right;
            if (null == root.right)
                root = root.left;
            // 重组左右子树
            // 将右子树最小节点作为新root
            TreeNode minNode = getMin(root.right);
            root.val = minNode.val;
            root.right = deleteNode(root, key);
        }
        return root;
    }

    public static TreeNode getMin(TreeNode root) {
        while (null != root.left)
            root = root.left;
        return root;
    }

    /**
     * *********利用大小特性*********
     *
     * @param root
     * @param low
     * @param high
     * @return
     */
    public static TreeNode trimBST(TreeNode root, int low, int high) {
        if (null == root)
            return null;
        if (root.val < low)
            return root.right;
        if (root.val > high)
            return root.left;
        // 在范围内
        root.left = trimBST(root.left, low, high);
        root.right = trimBST(root.right, low, high);
        return root;
    }

    /**
     * *********也是根据大小特性来做：用右-根-左的方式遍历，可以逐步算出sum*********
     *
     * @param root
     * @return
     */
    public static TreeNode convertBST(TreeNode root) {
        convertBSTBackTracking(root, 0);
        return root;
    }

    public static int convertBSTBackTracking(TreeNode root, int sum) {
        if (null == root)
            return sum;
        sum = convertBSTBackTracking(root.right, sum);
        root.val += sum;
        sum = root.val;
        sum = convertBSTBackTracking(root.left, sum);
        return sum;
    }

    public static List<TreeNode> generateBST(int n) {
        if (0 == n)
            return new ArrayList<>();
        return buildBST(n, 1, n);
    }

    public static List<TreeNode> buildBST(int n, int l, int r) {
        List<TreeNode> res = new ArrayList<>();
        if (l > r) {
            res.add(null);
            return res;
        }

        for (int root = l; root <= r; root++) {
            List<TreeNode> leftNodes = buildBST(n, l, root - 1);
            List<TreeNode> rightNodes = buildBST(n, root + 1, r);
            // 这里就相当于catalan点积的形式，只不过是拼接为node
            for (TreeNode left : leftNodes) {
                for (TreeNode right : rightNodes) {
                    TreeNode e = new TreeNode(root);
                    e.left = left;
                    e.right = right;
                    res.add(e);
                }
            }
        }

        return res;
    }

    public static List<String> generateBracket(int n) {
        if (0 == n)
            return new ArrayList<>();
        List<String> res = new ArrayList<>();
        generateBracketTrack(n, 0, 0, "", res);
        return res;
    }

    /**
     * @param n
     * @param l 使用了几个(
     * @param r 使用了几个)
     * @return
     */
    public static void generateBracketTrack(int n, int l, int r, String path, List<String> res) {
        if (path.length() == 2 * n) {
            res.add(path);
            return;
        }
        if (l < n)
            generateBracketTrack(n, l + 1, r, path + "(", res);
        if (r < l)
            generateBracketTrack(n, l, r + 1, path + ")", res);
    }

    /**
     * 递归实现前序遍历
     * time complexity: O(n), space complexity: 虽然没用到额外变量，但这里的空间复杂度就是auxiliary space
     * 但是auxiliary space，最好（如balanced binary tree，log₂(n)
     * <=h<=log₂(n)+1，所以只要logn次）O(logn), 最坏O(n)
     * 在这里，auxiliary space是递归深度带来的额外内存开销
     *
     * @param root
     * @param res
     */
    public void preorderBackTracking(TreeNode root, List<Integer> res) {
        if (null == root)
            return;
        res.add(root.val);
        preorderBackTracking(root.left, res);
        preorderBackTracking(root.right, res);
    }

    /**
     * 递归实现中序遍历
     * time complexity: O(n)
     * space complexity: 虽然没用到额外变量，但这里的空间复杂度就是auxiliary space：
     * 最好情况（完全平衡树）：栈最大深度 ~ O(log n)
     * 最坏情况（单链树）：栈最大深度 ~ O(n)
     *
     * @param root
     * @param res
     */
    public void inorderBackTracking(TreeNode root, List<Integer> res) {
        if (null == root)
            return;
        inorderBackTracking(root.left, res);
        res.add(root.val);
        inorderBackTracking(root.right, res);
    }

    /**
     * 递归实现后序遍历
     * time complexity: O(n)
     * space complexity: 虽然没用到额外变量，但这里的空间复杂度就是auxiliary space：
     * 最好情况（完全平衡树）：栈最大深度 ~ O(log n)
     * 最坏情况（单链树）：栈最大深度 ~ O(n)
     *
     * @param root
     * @param res
     */
    public void postorderBackTracking(TreeNode root, List<Integer> res) {
        if (null == root)
            return;
        postorderBackTracking(root.left, res);
        postorderBackTracking(root.right, res);
        res.add(root.val);
    }

    /**
     * 非递归实现层序遍历: 遍历queue，存单层节点，取完继续存左右节点
     * <p>
     * time complexity: O(n)
     * space complexity: 虽然没用到额外变量，但这里的空间复杂度就是auxiliary space：
     * 最好情况（完全平衡树）：栈最大深度 ~ O(log n)
     * 最坏情况（单链树）：栈最大深度 ~ O(n)
     *
     * @param root
     * @return
     */
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (null == root)
            return res;
        // 使用队列记录同一层元素
        Queue<TreeNode> levelQueue = new LinkedList<>();
        levelQueue.offer(root);
        while (!levelQueue.isEmpty()) {
            int size = levelQueue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode node = levelQueue.poll();
                level.add(node.val);
                if (null != node.left)
                    levelQueue.offer(node.left);
                if (null != node.right)
                    levelQueue.offer(node.right);
            }
            res.add(level);
        }
        return res;
    }

    /**
     * 非递归实现前序遍历：
     * time complexity: O(n)
     * space complexity: 虽然没用到额外变量，但这里的空间复杂度就是auxiliary space：
     * 最好情况（完全平衡树）：栈最大深度 ~ O(log n)
     * 最坏情况（单链树）：栈最大深度 ~ O(n)
     *
     * @param root
     */
    public List<Integer> preorder(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);

        List<Integer> res = new ArrayList<>();
        while (!stack.isEmpty()) {
            // 弹出
            TreeNode node = stack.pop();
            // 访问根
            res.add(node.val);
            // 压右再压左
            if (node.right != null)
                stack.push(node.right);
            if (node.left != null)
                stack.push(node.left);
        }
        return res;
    }

    /**
     * 非递归实现中序遍历
     * time complexity: O(n)
     * space complexity: 虽然没用到额外变量，但这里的空间复杂度就是auxiliary space：
     * 最好情况（完全平衡树）：栈最大深度 ~ O(log n)
     * 最坏情况（单链树）：栈最大深度 ~ O(n)
     *
     * @param root
     */
    public List<Integer> inorder(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root;
        while (!stack.isEmpty() || cur != null) {
            // 一直压完左
            while (null != cur) {
                stack.push(cur);
                cur = cur.left;
            }

            // 弹出
            TreeNode node = stack.pop();
            // 访问根
            res.add(node.val);

            // 然后转向右
            cur = node.right;
        }
        return res;
    }

    /**
     * 非递归实现后序遍历
     *
     * @param root
     */
    public List<Integer> postorder2(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);

        LinkedList<Integer> resQueue = new LinkedList<>();
        while (!stack.isEmpty()) {
            // 弹出
            TreeNode node = stack.pop();
            // 访问根：相当于倒序
            resQueue.addFirst(node.val);
            // 先压左再压右
            if (node.left != null)
                stack.push(node.left);
            if (node.right != null)
                stack.push(node.right);
        }
        return resQueue;
    }

    /**
     * 多节点树前序遍历：递归
     *
     * @param root
     * @param res
     */
    public void multiNodeTreePreorderBackTracking(MultiTreeNode root, List<Integer> res) {
        if (null == root)
            return;
        res.add(root.val);
        for (MultiTreeNode child : root.children)
            multiNodeTreePreorderBackTracking(child, res);
    }

    /**
     * 多节点数前序遍历：非递归
     *
     * @param root
     * @return
     */
    public static List<Integer> multiNodeTreePreorder(MultiTreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (null == root)
            return res;
        Stack<MultiTreeNode> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            // 弹出访问根
            MultiTreeNode node = stack.pop();
            res.add(node.val);

            // 压右再压左
            List<MultiTreeNode> children = node.children;
            if (!children.isEmpty()) {
                for (int i = children.size() - 1; i >= 0; i--) {
                    MultiTreeNode nd = children.get(i);
                    if (null != nd) {
                        stack.push(nd);
                    }
                }
            }
        }
        return res;
    }

    /**
     * 多节点树层序遍历：非递归
     *
     * @param root
     * @return
     */
    public static List<List<Integer>> multiNodeTreeLevelOrder(MultiTreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (null == root)
            return res;
        LinkedList<MultiTreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                MultiTreeNode node = queue.poll();
                level.add(node.val);
                if (null != node.children && !node.children.isEmpty()) {
                    for (int j = 0; j < node.children.size(); j++) {
                        queue.offer(node.children.get(j));
                    }
                }
            }
            res.add(level);
        }
        return res;
    }

    /**
     * 还是层序遍历的方式，每个节点只会offer和poll到队列一次
     * tc: O(n), sc: O(n)
     *
     * @param root
     * @return
     */
    public static List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (null == root)
            return res;
        Queue<TreeNode> level = new LinkedList<>();
        level.offer(root);
        while (!level.isEmpty()) {
            int size = level.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = level.poll();
                if (i == size - 1)
                    res.add(node.val);
                if (null != node.left)
                    level.offer(node.left);
                if (null != node.right)
                    level.offer(node.right);
            }
        }
        return res;
    }

    /**
     * 还是层序遍历的方式，每个节点只会offer和poll到队列一次
     * tc: O(n), sc: O(n)
     *
     * @param root
     * @return
     */
    public static List<Double> averageOfLevels(TreeNode root) {
        List<Double> res = new ArrayList<>();
        if (null == root)
            return res;
        pLevelQueue<TreeNode> queue = new LinkedList();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            long sum = 0;
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                sum += node.val;
                if (null != node.left)
                    queue.offer(node.left);
                if (null != node.right)
                    queue.offer(node.right);
            }
            res.add(sum * 1.0 / size);
        }
        return res;
    }

    /**
     * 还是层序遍历的方式，每个节点只会offer和poll到队列一次
     * tc: O(n), sc: O(n)
     *
     * @param root
     * @return
     */
    public static List<List<Integer>> levelOrderBottom(TreeNode root) {
        // 用队列存储结果，保持逆序
        LinkedList<List<Integer>> res = new LinkedList<>();
        if (null == root)
            return res;
        // 层队列
        LinkedList<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (null != node.left)
                    queue.offer(node.left);
                if (null != node.right)
                    queue.offer(node.right);
            }
            res.addFirst(level);
        }
        return res;
    }

    public static List<Integer> largestValue(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (null == root)
            return res;
        LinkedList<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            int max = Integer.MIN_VALUE;
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (node.val > max)
                    max = node.val;
                if (null != node.left)
                    queue.offer(node.left);
                if (null != node.right)
                    queue.offer(node.right);
            }
            res.add(max);
        }
        return res;
    }

    /**
     * 还是BFS的层序遍历
     * tc: O(n), sc: O(n)
     *
     * @param root
     * @return
     */
    public static Node connect(Node root) {
        LinkedList<Node> queue = new LinkedList<>();
        if (null == root)
            return root;
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            Node prev = null;
            for (int i = 0; i < size; i++) {
                Node node = queue.poll();
                if (i != 0) {
                    prev.next = node;
                }
                prev = node;
                if (null != node.left)
                    queue.offer(node.left);
                if (null != node.right)
                    queue.offer(node.right);
            }
        }
        return root;
    }

    /**
     * 还是BFS的层序遍历
     * tc: O(n), sc: O(n)
     *
     * @param root
     * @return
     */
    public static int maxDepth(TreeNode root) {
        int depth = 0;
        if (null == root)
            return depth;
        LinkedList<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (null != node.left)
                    queue.offer(node.left);
                if (null != node.right)
                    queue.offer(node.right);
            }
            depth++;
        }
        return depth;
    }

    /**
     * tc：O(n) 因为每个节点只访问一次
     * sc：O(h)，h 为树高（最坏 O(n)，平均 O(log n)）
     * <p>
     * 最坏情况（退化为链表）：递归深度 = n → 空间复杂度 O(n)。
     * 平衡二叉树：递归深度 = log n → 空间复杂度 O(log n)。
     *
     * @param root
     * @return
     */
    public static int maxDepthBackTracking(TreeNode root) {
        if (null == root)
            return 0;
        return Math.max(maxDepthBackTracking(root.left), maxDepthBackTracking(root.right)) + 1;
    }

    public static int nTreeMaxDepth(MultiTreeNode root) {
        if (null == root)
            return 0;
        Queue<MultiTreeNode> levelQueue = new LinkedList<>();
        levelQueue.offer(root);
        int depth = 0;
        while (!levelQueue.isEmpty()) {
            int size = levelQueue.size();
            for (int i = 0; i < size; i++) {
                MultiTreeNode multiTreeNode = levelQueue.poll();
                if (null != multiTreeNode && null != multiTreeNode.children) {
                    for (MultiTreeNode child : multiTreeNode.children) {
                        levelQueue.offer(child);
                    }
                }
            }
            depth++;
        }
        return depth;
    }

    /**
     * 层序遍历法(DFS)
     * tc: O(n),
     * sc: O(h)，h 是树的高度（递归栈）
     * 最坏退化成链表 → O(n)
     * 平衡二叉树 → O(log n)
     *
     * @param root
     * @return
     */
    public static int nTreeMaxDepthBackTracking(MultiTreeNode root) {
        if (null == root)
            return 0;

        int max = 0;
        if (null != root.children) {
            for (MultiTreeNode child : root.children) {
                max = Math.max(max, nTreeMaxDepthBackTracking(child));
            }
        }
        return max + 1;
    }

    /**
     * 还是BFS的层序遍历
     * tc: O(n), sc: O(n)
     *
     * @param root
     * @return
     */
    public static int minDepth(TreeNode root) {
        int depth = 0;
        if (null == root)
            return depth;
        LinkedList<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            depth++;
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (null == node.left && null == node.right)
                    return depth;
                if (null != node.left)
                    queue.offer(node.left);
                if (null != node.right)
                    queue.offer(node.right);
            }
        }
        return depth;
    }

    /**
     * 层序递归法(DFS)：注意如果null分支，就不能纳入比较中
     * tc: O(n),
     * sc: O(h)，h 是树的高度（递归栈）
     * 最坏退化成链表 → O(n)
     * 平衡二叉树 → O(log n)
     * <p>
     * 稍微不太能想到
     *
     * @param root
     * @return
     */
    public static int minDepthDFS(TreeNode root) {
        if (null == root)
            return 0;

        if (null == root.left)
            return minDepthDFS(root.right) + 1;
        if (null == root.right)
            return minDepthDFS(root.left) + 1;

        // 两边都有，才取最小
        return Math.min(minDepth(root.left), minDepth(root.right)) + 1;
    }

    /**
     * 层序遍历的方式：查到没子节点的层即最小层
     *
     * @param root
     * @return
     */
    public static int nTreeMinDepth(MultiTreeNode root) {
        if (null == root)
            return 0;
        int minDepth = 0;
        Queue<MultiTreeNode> levelQueue = new LinkedList<>();
        levelQueue.offer(root);
        while (!levelQueue.isEmpty()) {
            int size = levelQueue.size();
            for (int i = 0; i < size; i++) {
                MultiTreeNode node = levelQueue.poll();
                if (null == node.children) {
                    minDepth++;
                    return minDepth;
                }
                for (MultiTreeNode nd : node.children) {
                    levelQueue.offer(nd);
                }
            }
            minDepth++;
        }
        return minDepth;
    }

    /**
     * 递归方式
     *
     * @param root
     * @return
     */
    public static int nTreeMinDepthBackTracking(MultiTreeNode root) {
        if (null == root)
            return 0;
        if (null == root.children || root.children.isEmpty())
            return 1;
        int minDepth = Integer.MAX_VALUE;
        for (MultiTreeNode child : root.children) {
            minDepth = Math.min(minDepth, nTreeMinDepthBackTracking(child));
        }
        return minDepth + 1;
    }

    /**
     * 层序遍历求和
     *
     * @param root
     * @return
     */
    public static int countNodes(TreeNode root) {
        if (null == root)
            return 0;
        Queue<TreeNode> levelQueue = new LinkedList<>();
        levelQueue.offer(root);
        int count = 0;
        while (!levelQueue.isEmpty()) {
            int size = levelQueue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = levelQueue.poll();
                count++;
                if (null != node.left)
                    levelQueue.offer(node.left);
                if (null != node.right)
                    levelQueue.offer(node.right);
            }
        }
        return count;
    }

    public static int countNodesBackTracking(TreeNode root) {
        if (null == root)
            return 0;
        return countNodesBackTracking(root.left) + countNodesBackTracking(root.right) + 1;
    }

    public static boolean isBalanced(TreeNode root) {
        return isBalancedBackTracking(root);
    }

    /**
     * tc: O(n^2) 因为要计算深度，sc: O(n)
     *
     * @param root
     * @return
     */
    public static boolean isBalancedBackTracking(TreeNode root) {
        if (null == root)
            return true;
        int lHeight = getDepth(root.left);
        int rHeight = getDepth(root.right);
        if (Math.abs(lHeight - rHeight) > 1)
            return false;
        return isBalancedBackTracking(root.left) && isBalancedBackTracking(root.right);
    }

    private static int getDepth(TreeNode root) {
        if (root == null)
            return 0;
        return Math.max(getDepth(root.left), getDepth(root.right)) + 1;
    }

    public static boolean isBalanced2(TreeNode root) {
        return isBalancedBackTracking2(root) != -1;
    }

    /**
     * 比内计算深度更高效，即在计算高度的过程中标记当前层是否平衡
     * tc: O(n)，sc: O(n)
     * -1 表示不平衡
     *
     * @param root
     * @return
     */
    public static int isBalancedBackTracking2(TreeNode root) {
        if (null == root)
            return 0;
        int leftDepth = isBalancedBackTracking2(root.left);
        if (leftDepth == -1)
            return -1;
        int rightDepth = isBalancedBackTracking2(root.right);
        if (rightDepth == -1)
            return -1;
        // 左右深度差不平衡
        if (Math.abs(leftDepth - rightDepth) > 1)
            return -1;
        // 这里是求最大深度的方式，即当前深度
        return Math.max(leftDepth, rightDepth) + 1;
    }

    /**
     * 层序遍历方式
     * tc: O(n), sc: O(n)
     *
     * @param root
     * @return
     */
    public static boolean isBalancedLevelOrder(TreeNode root) {
        if (null == root)
            return true;
        Queue<TreeNode> levelQueue = new LinkedList<>();
        levelQueue.offer(root);
        int minDepth = 0, curDepth = 0;
        boolean finishedMinDepth = false;
        while (!levelQueue.isEmpty()) {
            int size = levelQueue.size();
            curDepth++;
            for (int i = 0; i < size; i++) {
                TreeNode node = levelQueue.poll();
                // 记录最小深度
                if (!finishedMinDepth && null == node.left && null == node.right) {
                    minDepth = curDepth;
                    finishedMinDepth = true;
                }
                if (Math.abs(curDepth - minDepth) > 1)
                    return false;
                if (null != node.left)
                    levelQueue.offer(node.left);
                if (null != node.right)
                    levelQueue.offer(node.right);
            }
        }
        return true;
    }

    public static List<String> binaryTreePaths(TreeNode root) {
        List<String> res = new ArrayList<>();
        binaryTreePaths(root, new ArrayList<>(), res);
        return res;
    }

    /**
     * h为树高
     * tc: O(n*h), sc: O(h)
     *
     * @param root
     * @param path
     * @param res
     */
    public static void binaryTreePaths(TreeNode root, List<Integer> path, List<String> res) {
        if (null == root)
            return;
        path.add(root.val);
        if (null == root.left && null == root.right) {// 叶子节点
            res.add(path.stream().map(e -> String.valueOf(e)).collect(Collectors.joining("->")));
        } else {
            binaryTreePaths(root.left, path, res);
            binaryTreePaths(root.right, path, res);
        }
        // 回溯
        path.remove(path.size() - 1);
    }

    public static List<String> binaryTreePaths2(TreeNode root) {
        String path = "";
        List<String> res = new ArrayList<>();
        binaryTreePaths2(root, path, res);
        return res;
    }

    /**
     * h为树高，直接用path记录数据，不用集合，因为传进来的path是String，不用考虑回溯撤销
     * tc: O(n*h), sc: O(h)
     *
     * @param root
     * @param res
     */
    public static void binaryTreePaths2(TreeNode root, String path, List<String> res) {
        if (null == root)
            return;
        path += root.val;
        if (null == root.left && null == root.right) {
            res.add(path);
            return;
        }
        path += "->";
        binaryTreePaths2(root.left, path, res);
        binaryTreePaths2(root.right, path, res);
    }

    /**
     * 用层序遍历的方式也可以解，一般常规的树的递归解法，都可以考虑层序遍历
     * +++因为遍历到每个节点都要保存当前的路径，所以queue采用一个nodepath，其他题都可以依此面向对象设计+++
     *
     * @param root
     * @return
     */
    public static List<String> binaryTreePathsBFS(TreeNode root) {
        List<String> res = new ArrayList<>();
        Queue<NodePath> queue = new LinkedList<>();
        queue.offer(new NodePath(root, ""));

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                NodePath p = queue.poll();
                TreeNode node = p.node;
                String path = p.path;
                path += node.val;
                // 叶子节点
                if (node.left == null && node.right == null) {
                    res.add(path);
                } else {
                    path += "->";
                    if (node.left != null)
                        queue.offer(new NodePath(node.left, path));
                    if (node.right != null)
                        queue.offer(new NodePath(node.right, path));
                }
            }
        }
        return res;
    }

    static class NodePath {
        TreeNode node;
        String path;

        public NodePath(TreeNode node, String path) {
            this.node = node;
            this.path = path;
        }
    }

    /**
     * 还是BFS（广度搜索）的层序遍历
     * tc: O(n), sc: O(n)
     *
     * @param root
     * @return
     */
    public static TreeNode invertTree(TreeNode root) {
        if (root == null)
            return null;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();

            // 交换左右孩子（直接对当前层做双指针法交换也可以）
            TreeNode tmp = node.left;
            node.left = node.right;
            node.right = tmp;

            if (node.left != null)
                queue.offer(node.left);
            if (node.right != null)
                queue.offer(node.right);
        }
        return root;
    }

    /**
     * 层序递归法(DFS)
     * tc: O(n),
     * sc: O(h)，h 是树的高度（递归栈）
     * 最坏退化成链表 → O(n)
     * 平衡二叉树 → O(log n)
     *
     * @param root
     * @return
     */
    public static TreeNode invertTreeDFS(TreeNode root) {
        if (null == root)
            return null;
        TreeNode tmp = root.left;
        root.left = invertTreeDFS(root.right);
        root.right = invertTreeDFS(tmp);
        return root;
    }

    /**
     * 使用单调递减栈，1，遇到比顶大，顶做当前左，2，遇到比顶小，当前做顶右，3，入栈
     * tc: O(n), sc: O(n)
     *
     * @param nums
     * @return
     */
    public static TreeNode constructTree(int[] nums) {
        if (null == nums || nums.length == 0)
            return null;
        Deque<TreeNode> stack = new ArrayDeque<>();
        for (int num : nums) {
            TreeNode cur = new TreeNode(num);
            while (!stack.isEmpty() && (stack.peek().val < num)) {
                cur.left = stack.pop();
            }
            if (!stack.isEmpty()) {
                stack.peek().right = cur;
            }
            stack.push(cur);
        }
        TreeNode root = null;
        while (!stack.isEmpty()) {
            root = stack.pop();
        }
        return root;
    }

    public static TreeNode constructCompleteTree(int[] nums) {
        if (null == nums || nums.length == 0)
            return null;
        return constructCompleteTreeBackTracking(nums, 0);
    }
    
    /**
     * 根据数组构建完全二叉树，也是堆
     *
     * @param nums
     * @param index
     */
    public static TreeNode constructCompleteTreeBackTracking(int[] nums, int index) {
        if (index < 0 || index >= nums.length)
            return null;
        TreeNode root = new TreeNode(nums[index]);
        root.left = constructCompleteTreeBackTracking(nums, 2 * index + 1);
        root.right = constructCompleteTreeBackTracking(nums, 2 * index + 2);
        return root;
    }
    
    /**
     * 迭代版本：用队列层序构建完全二叉树，避免递归栈深度问题
     * tc: O(n), sc: O(n)
     *
     * @param nums
     * @return
     */
    public static TreeNode constructCompleteTreeIterative(int[] nums) {
        if (null == nums || nums.length == 0)
            return null;
        TreeNode root = new TreeNode(nums[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;
        while (!queue.isEmpty() && i < nums.length) {
            TreeNode node = queue.poll();
            // left child
            if (i < nums.length) {
                node.left = new TreeNode(nums[i++]);
                queue.offer(node.left);
            }
            // right child
            if (i < nums.length) {
                node.right = new TreeNode(nums[i++]);
                queue.offer(node.right);
            }
        }
        return root;
    }

    /**
     * 因为有null值，无法按下标构建树，这里用层序遍历的方式，但queue是用来存储每次的根节点
     * tc: O(n), sc: O(n)
     *
     * @param nums
     * @return
     */
    public static TreeNode constructTreeWithLevelOrder(Integer[] nums) {
        if (null == nums || nums.length < 1 || nums[0] == null)
            return null;
        // 层序遍历的思路
        Queue<TreeNode> levelQueue = new LinkedList<>();
        TreeNode root = new TreeNode(nums[0]);
        levelQueue.offer(root);
        int i = 1;
        while (!levelQueue.isEmpty() && i < nums.length) {
            TreeNode node = levelQueue.poll();
            // left
            if (nums[i] != null) {
                node.left = new TreeNode(nums[i]);
                levelQueue.offer(node.left);
            }
            i++;

            // right
            if (i < nums.length && nums[i] != null) {
                node.right = new TreeNode(nums[i]);
                levelQueue.offer(node.right);
            }
            i++;
        }
        return root;
    }

    /**
     * 层序数组
     * 
     * @param nums
     * @return
     */
    public static MultiTreeNode constructTreeWithNTree(Integer[] nums) {
        if (null == nums || nums.length < 1)
            return null;
        int i = 0;
        Queue<MultiTreeNode> levelQueue = new LinkedList<>();
        MultiTreeNode root = new MultiTreeNode(nums[0]);
        levelQueue.offer(root);
        i = 1;
        while (!levelQueue.isEmpty() && i < nums.length) {
            MultiTreeNode node = levelQueue.poll();
            while (i < nums.length && null != nums[i]) {// 加入children
                MultiTreeNode newNode = new MultiTreeNode(nums[i]);
                node.children.add(newNode);
                levelQueue.offer(newNode);
                i++;
            }
            i++;// 跳过分隔符null
        }
        return root;
    }

    // if (null == nums || nums.length < 1 || nums[0] == null) return null;
    // Queue<MultiTreeNode> levelQueue = new LinkedList<>();
    // MultiTreeNode root = new MultiTreeNode(nums[0]);
    // levelQueue.offer(root);
    // int i = 1;
    // while (!levelQueue.isEmpty() && i < nums.length) {
    // MultiTreeNode node = levelQueue.poll();
    // node.children = new ArrayList<>();
    // while (i < nums.length && null != nums[i]) {
    // MultiTreeNode child = new MultiTreeNode(nums[i]);
    // node.children.add(child);
    // levelQueue.offer(child);
    // i++;
    // }
    // i++;// 跳过下一个null
    // }
    // return root;

    /**
     * 递归（分治法）
     * 时间复杂度：
     * 平均 O(n log n)（每次划分较均匀）
     * 最坏 O(n²)（数组有序时，每次都只能分一边）
     * 空间复杂度：O(n)（递归栈深度）
     *
     * @param nums
     * @return
     */
    public static TreeNode constructTree2(int[] nums) {
        if (null == nums || nums.length == 0)
            return null;
        return buildMaxTreeBackTracking(nums, 0, nums.length - 1);
    }

    public static TreeNode buildMaxTreeBackTracking(int[] nums, int start, int end) {
        if (start > end)
            return null;
        int maxIndex = start;
        for (int i = start; i <= end; i++) {
            if (nums[i] > nums[maxIndex])
                maxIndex = i;
        }
        TreeNode root = new TreeNode(nums[maxIndex]);
        root.left = buildMaxTreeBackTracking(nums, start, maxIndex - 1);
        root.right = buildMaxTreeBackTracking(nums, maxIndex + 1, end);
        return root;
    }
    
    /**
     * 层序遍历的方式：通过进出队列的顺序来检查对称性
     * <p>
     * 每个节点最多出入队列一次，所以时间复杂度是O(n)
     * tc: O(n), sc: O(n)
     * 
     * @param root
     * @return
     */
    public static boolean isSymmetric2(TreeNode root) {
        if (null == root)
            return false;
        Queue<TreeNode> levelQueue = new LinkedList<>();
        levelQueue.offer(root.left);
        levelQueue.offer(root.right);
        while (!levelQueue.isEmpty()) {
            TreeNode left = levelQueue.poll();
            TreeNode right = levelQueue.poll();
            if (null == left && null == right)
                continue;
            if (null == left || null == right)
                return false;
            if (left.val != right.val)
                return false;
            levelQueue.offer(left.left);
            levelQueue.offer(right.right);
            levelQueue.offer(left.right);
            levelQueue.offer(right.left);
        }
        return true;
    }

    /**
     * 代码最简洁
     * tc: O(n), sc: O(h)，平衡树时，O(logn)，比层序遍历更优
     */
    public static boolean isSymmetric3(TreeNode root) {
        if (null == root)
            return true;
        return symTrack(root.left, root.right);
    }

    /**
     * 判断两个节点对称性（画个3层的例子，就可以当做递归核心逻辑了）
     * 注意参数不用1个，而是左右节点两个
     *
     * @param left
     * @param right
     * @return
     */
    public static boolean symTrack(TreeNode left, TreeNode right) {
        if (null == left && null == right)
            return true;
        if (null == left || null == right)
            return false;
        return left.val == right.val && symTrack(left.left, right.right) && symTrack(left.right, right.left);
    }

    public static int sumOfLeftLeaves(TreeNode root) {
        if (null == root)
            return 0;
        if (null == root.left && null == root.right)
            return 0;
        Queue<TreeNode> levelQueue = new LinkedList<>();
        levelQueue.offer(root);
        int res = 0;
        while (!levelQueue.isEmpty()) {
            int size = levelQueue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = levelQueue.poll();
                if (i == 0 && null == node.left && null == node.right)
                    res += node.val;
                if (null != node.left)
                    levelQueue.offer(node.left);
                if (null != node.right)
                    levelQueue.offer(node.right);
            }
        }
        return res;
    }

    public static int findBottomLeft(TreeNode root) {
        if (null == root)
            return 0;
        Queue<TreeNode> levelQueue = new LinkedList<>();
        levelQueue.offer(root);
        int res = 0;
        while (!levelQueue.isEmpty()) {
            int size = levelQueue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = levelQueue.poll();
                if (i == 0)
                    res = node.val;
                if (null != node.left)
                    levelQueue.offer(node.left);
                if (null != node.right)
                    levelQueue.offer(node.right);
            }
        }
        return res;
    }

    public static boolean hasPathSum(TreeNode root, int targetSum) {
        if (null == root)
            return false;
        // 到叶子节点才终止
        if (root.left == null && root.right == null)
            return targetSum == root.val;
        targetSum -= root.val;
        return hasPathSum(root.left, targetSum) || hasPathSum(root.right, targetSum);
    }

}