package org.example.dsa.dp;

import org.example.dsa.tree.TreeNode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;

class DPUtilTest {

    @Test
    void fibRecursive() {
        Assertions.assertEquals(1, DPUtil.fibRecursive(1));
        Assertions.assertEquals(1, DPUtil.fibRecursive(2));
        Assertions.assertEquals(2, DPUtil.fibRecursive(3));
        Assertions.assertEquals(3, DPUtil.fibRecursive(4));
        Assertions.assertEquals(5, DPUtil.fibRecursive(5));

        Assertions.assertEquals(1, DPUtil.fibDP(1));
        Assertions.assertEquals(1, DPUtil.fibDP(2));
        Assertions.assertEquals(2, DPUtil.fibDP(3));
        Assertions.assertEquals(3, DPUtil.fibDP(4));
        Assertions.assertEquals(5, DPUtil.fibDP(5));
    }

    /**
     * 70. 爬楼梯
     * 假设你正在爬楼梯。需要 n 阶你才能到达楼顶。
     * 每次你可以爬 1 或 2 个台阶。你有多少种不同的方法可以爬到楼顶呢？
     * <p>
     * 示例 1：
     * 输入：n = 2
     * 输出：2
     * 解释：有两种方法可以爬到楼顶。
     * 1. 1 阶 + 1 阶
     * 2. 2 阶
     * <p>
     * 示例 2：
     * 输入：n = 3
     * 输出：3
     * 解释：有三种方法可以爬到楼顶。
     * 1. 1 阶 + 1 阶 + 1 阶
     * 2. 1 阶 + 2 阶
     * 3. 2 阶 + 1 阶
     */
    @Test
    void climbStairs() {
        Assertions.assertEquals(2, DPUtil.climbStairs(2));
        Assertions.assertEquals(3, DPUtil.climbStairs(3));

        Assertions.assertEquals(2, DPUtil.climbStairsDP(2));
        Assertions.assertEquals(3, DPUtil.climbStairsDP(3));
    }

    /**
     * 746. 使用最小花费爬楼梯（相当于阶位置为0，1，,2，,3...求的是第n阶值）
     * 给你一个整数数组 cost ，其中 cost[i] 是从楼梯第 i 个台阶向上爬需要支付的费用。一旦你支付此费用，即可选择向上爬一个或者两个台阶。
     * 你可以选择从下标为 0 或下标为 1 的台阶开始爬楼梯。
     * 请你计算并返回达到楼梯顶部的最低花费。
     * <p>
     * 示例 1：
     * 输入：cost = [10,15,20]
     * 输出：15
     * 解释：你将从下标为 1 的台阶开始。
     * - 支付 15 ，向上爬两个台阶，到达楼梯顶部。
     * 总花费为 15 。
     * <p>
     * 示例 2：
     * 输入：cost = [1,100,1,1,1,100,1,1,100,1]
     * 输出：6
     * 解释：你将从下标为 0 的台阶开始。
     * - 支付 1 ，向上爬两个台阶，到达下标为 2 的台阶。
     * - 支付 1 ，向上爬两个台阶，到达下标为 4 的台阶。
     * - 支付 1 ，向上爬两个台阶，到达下标为 6 的台阶。
     * - 支付 1 ，向上爬一个台阶，到达下标为 7 的台阶。
     * - 支付 1 ，向上爬两个台阶，到达下标为 9 的台阶。
     * - 支付 1 ，向上爬一个台阶，到达楼梯顶部。
     * 总花费为 6 。
     */
    @Test
    void minCostClimbingStair() {
        Assertions.assertEquals(15, DPUtil.minCostClimbingStair(new int[]{10, 15, 20}));
        Assertions.assertEquals(6, DPUtil.minCostClimbingStair(new int[]{1, 100, 1, 1, 1, 100, 1, 1, 100, 1}));
    }
    
    /**
     * 给定数组 cost 长度为 n，其中 cost[i] 表示站在第 i 个台阶上时需要支付的费用。
     * 每次你可以从当前台阶向上爬 1 到 k 个台阶（任意一个步长），到达某个台阶时要支付该台阶对应的 cost。
     * 你可以选择从下标 0、1、…、k-1（即前 k 个台阶）中的任意一个开始爬楼（直接踏上那个台阶并支付它的 cost）。
     * 到达楼梯“顶部”指的是到达下标 n（数组外，最后一阶之后）；到达顶部本身不需要支付额外费用。求到达顶部的 最小花费。
     */
    @Test
    void minCostClimbingStairsWithKSteps() {
        Assertions.assertEquals(3, DPUtil.minCostClimbingStairsWithKSteps(new int[]{1, 2, 3, 4, 5}, 3));
        Assertions.assertEquals(15, DPUtil.minCostClimbingStairsWithKSteps(new int[]{10, 15, 20}, 2));
        Assertions.assertEquals(10, DPUtil.minCostClimbingStairsWithKSteps(new int[]{5, 10, 20}, 2));
        Assertions.assertEquals(5, DPUtil.minCostClimbingStairsWithKSteps(new int[]{5}, 3));
        Assertions.assertEquals(1, DPUtil.minCostClimbingStairsWithKSteps(new int[]{2, 1, 3}, 3));
    }

    /**
     * 给定一个长度为 n 的楼梯，每一阶没有花费，只考虑步法组合。每次可以走 1 到 k 步。问有多少种不同的方式到达楼梯顶部（下标 n）。
     * 输入：n（楼梯总阶数）、k（每次最大步长）
     * 输出：从地面到达顶部的最大方案数（即走法总数）
     */
    @Test
    void maxWays() {
        Assertions.assertEquals(3, DPUtil.maxWays(3, 2));
        Assertions.assertEquals(7, DPUtil.maxWays(4, 3));
        Assertions.assertEquals(8, DPUtil.maxWays(5, 2));
        
        Assertions.assertEquals(3, DPUtil.maxWaysBackTracking(3, 2));
        Assertions.assertEquals(7, DPUtil.maxWaysBackTracking(4, 3));
        Assertions.assertEquals(8, DPUtil.maxWaysBackTracking(5, 2));
    }

    /**
     * 62. 不同路径
     * 一个机器人位于一个 m x n 网格的左上角 （起始点在下图中标记为 “Start” ）。
     * 机器人每次只能向下或者向右移动一步。机器人试图达到网格的右下角（在下图中标记为 “Finish” ）。
     * 问总共有多少条不同的路径？
     * <p>
     * 示例 1：
     * 输入：m = 3, n = 7
     * 输出：28
     * <p>
     * 示例 2：
     * 输入：m = 3, n = 2
     * 输出：3
     * 解释：
     * 从左上角开始，总共有 3 条路径可以到达右下角。
     * 1. 向右 -> 向下 -> 向下
     * 2. 向下 -> 向下 -> 向右
     * 3. 向下 -> 向右 -> 向下
     */
    @Test
    void uniquePath() {
        Assertions.assertEquals(28, DPUtil.uniquePath(3, 7));
        Assertions.assertEquals(3, DPUtil.uniquePath(3, 2));
        Assertions.assertEquals(28, DPUtil.uniquePathRecursive(3, 7));
        Assertions.assertEquals(3, DPUtil.uniquePathRecursive(3, 2));
    }

    /**
     * 63. 不同路径 II
     * 给定一个 m x n 的整数数组 grid。一个机器人初始位于 左上角（即 grid[0][0]）。
     * 机器人尝试移动到 右下角（即 grid[m - 1][n - 1]）。机器人每次只能向下或者向右移动一步。
     * 网格中的障碍物和空位置分别用 1 和 0 来表示。机器人的移动路径中不能包含 任何 有障碍物的方格。
     * 返回机器人能够到达右下角的不同路径数量。
     * 测试用例保证答案小于等于 2 * 109。
     * <p>
     * 示例 1：
     * 输入：obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]]
     * 输出：2
     * 解释：3x3 网格的正中间有一个障碍物。
     * 从左上角到右下角一共有 2 条不同的路径：
     * 1. 向右 -> 向右 -> 向下 -> 向下
     * 2. 向下 -> 向下 -> 向右 -> 向右
     * <p>
     * 示例 2：
     * 输入：obstacleGrid = [[0,1],[0,0]]
     * 输出：1
     */
    @Test
    void uniquePathWithObstacles() {
        Assertions.assertEquals(2, DPUtil.uniquePathsWithObstacles(new int[][]{
                {0, 0, 0}, {0, 1, 0}, {0, 0, 0}
        }));
        Assertions.assertEquals(1, DPUtil.uniquePathsWithObstacles(new int[][]{
                {0, 1}, {0, 0}
        }));
        Assertions.assertEquals(0, DPUtil.uniquePathsWithObstacles(new int[][]{
                {0, 1, 0}
        }));
        Assertions.assertEquals(2, DPUtil.uniquePathsWithObstaclesDP(new int[][]{
                {0, 0, 0}, {0, 1, 0}, {0, 0, 0}
        }));
        Assertions.assertEquals(1, DPUtil.uniquePathsWithObstaclesDP(new int[][]{
                {0, 1}, {0, 0}
        }));
        Assertions.assertEquals(0, DPUtil.uniquePathsWithObstaclesDP(new int[][]{
                {0, 1, 0}
        }));
    }

    /**
     * 96. 不同的二叉搜索树（catalan递推）
     * 给你一个整数 n ，求恰由 n 个节点组成且节点值从 1 到 n 互不相同的 二叉搜索树 有多少种？返回满足题意的二叉搜索树的种数。
     * <p>
     * 示例 1：
     * 输入：n = 3
     * 输出：5
     * <p>
     * 示例 2：
     * 输入：n = 1
     * 输出：1
     */
    @Test
    void numTrees() {
        Assertions.assertEquals(5, DPUtil.numTrees(3));
        Assertions.assertEquals(1, DPUtil.numTrees(1));
        Assertions.assertEquals(5, DPUtil.numTreesDP(3));
        Assertions.assertEquals(1, DPUtil.numTreesDP(1));
    }

    /**
     * n对圆括号排列总数：catalan递推计数（点积和）
     * 3->5
     * (())()
     * (()())
     * ((()))
     * ()()()
     * ()(())
     */
    @Test
    void numRoundBrackets() {
        Assertions.assertEquals(5, DPUtil.numRoundBracketsDP(3));
        Assertions.assertEquals(1, DPUtil.numRoundBracketsDP(1));
    }

    /**
     * 198. 打家劫舍
     * 你是一个专业的小偷，计划偷窃沿街的房屋。每间房内都藏有一定的现金，影响你偷窃的唯一制约因素就是相邻的房屋装有相互连通的防盗系统，
     * 如果两间相邻的房屋在同一晚上被小偷闯入，系统会自动报警。
     * 给定一个代表每个房屋存放金额的非负整数数组，计算你 不触动警报装置的情况下 ，一夜之内能够偷窃到的最高金额。
     * <p>
     * 示例 1：
     * 输入：[1,2,3,1]
     * 输出：4
     * 解释：偷窃 1 号房屋 (金额 = 1) ，然后偷窃 3 号房屋 (金额 = 3)。
     * 偷窃到的最高金额 = 1 + 3 = 4 。
     * <p>
     * 示例 2：
     * 输入：[2,7,9,3,1]
     * 输出：12
     * 解释：偷窃 1 号房屋 (金额 = 2), 偷窃 3 号房屋 (金额 = 9)，接着偷窃 5 号房屋 (金额 = 1)。
     * 偷窃到的最高金额 = 2 + 9 + 1 = 12 。
     */
    @Test
    void rob() {
        Assertions.assertEquals(4, DPUtil.rob(new int[]{1, 2, 3, 1}));
        Assertions.assertEquals(12, DPUtil.rob(new int[]{2, 7, 9, 3, 1}));
        Assertions.assertEquals(4, DPUtil.rob2(new int[]{1, 2, 3, 1}));
        Assertions.assertEquals(12, DPUtil.rob2(new int[]{2, 7, 9, 3, 1}));
    }

    /**
     * 213. 打家劫舍 II
     * 你是一个专业的小偷，计划偷窃沿街的房屋，每间房内都藏有一定的现金。这个地方所有的房屋都 围成一圈 ，
     * 这意味着第一个房屋和最后一个房屋是紧挨着的。同时，相邻房屋装有相互连通的防盗系统，若两间相邻房屋在同一晚上被小偷闯入，系统会自动报警。
     * 给定一个代表每个房屋存放金额的非负整数数组，计算你 在不触动警报装置的情况下 ，今晚能够偷窃到的最高金额。
     * <p>
     * 示例 1：
     * 输入：nums = [2,3,2]
     * 输出：3
     * 解释：你不能先偷窃 1 号房屋（金额 = 2），然后偷窃 3 号房屋（金额 = 2）, 因为他们是相邻的。
     * <p>
     * 示例 2：
     * 输入：nums = [1,2,3,1]
     * 输出：4
     * 解释：你可以先偷窃 1 号房屋（金额 = 1），然后偷窃 3 号房屋（金额 = 3）。
     * 偷窃到的最高金额 = 1 + 3 = 4 。
     * <p>
     * 示例 3：
     * 输入：nums = [1,2,3]
     * 输出：3
     */
    @Test
    void robCircleHouse() {
        Assertions.assertEquals(3, DPUtil.robCircleHouse(new int[]{2, 3, 2}));
        Assertions.assertEquals(4, DPUtil.robCircleHouse(new int[]{1, 2, 3, 1}));
        Assertions.assertEquals(3, DPUtil.robCircleHouse(new int[]{1, 2, 3}));
        Assertions.assertEquals(3, DPUtil.robCircleHouse2(new int[]{2, 3, 2}));
        Assertions.assertEquals(4, DPUtil.robCircleHouse2(new int[]{1, 2, 3, 1}));
        Assertions.assertEquals(3, DPUtil.robCircleHouse2(new int[]{1, 2, 3}));
    }

    /**
     * 337. 打家劫舍 III
     * 小偷又发现了一个新的可行窃的地区。这个地区只有一个入口，我们称之为 root 。
     * 除了 root 之外，每栋房子有且只有一个“父“房子与之相连。一番侦察之后，聪明的小偷意识到“这个地方的所有房屋的排列类似于一棵二叉树”。 如果 两个直接相连的房子在同一天晚上被打劫 ，房屋将自动报警。
     * 给定二叉树的 root 。返回 在不触动警报的情况下 ，小偷能够盗取的最高金额 。
     * <p>
     * 示例 1:
     * 输入: root = [3,2,3,null,3,null,1]
     * 输出: 7
     * 解释: 小偷一晚能够盗取的最高金额 3 + 3 + 1 = 7
     * <p>
     * 示例 2:
     * 输入: root = [3,4,5,1,3,null,1]
     * 输出: 9
     * 解释: 小偷一晚能够盗取的最高金额 4 + 5 = 9
     */
    @Test
    void robTree() {
        TreeNode root = new TreeNode(3);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(3);
        TreeNode node3 = new TreeNode(3);
        TreeNode node4 = new TreeNode(1);
        root.left = node1;
        root.right = node2;
        node1.right = node3;
        node2.right = node4;

        Assertions.assertEquals(7, DPUtil.robTree(root));
        Assertions.assertEquals(7, DPUtil.robMemoRecursive2(root));
        // 掌握这一种即可，容易读一些
        Assertions.assertEquals(7, DPUtil.robRecursive3(root));
    }


    /**
     * 343. 整数拆分
     * 给定一个正整数 n ，将其拆分为 k 个 正整数 的和（ k >= 2 ），并使这些整数的乘积最大化。
     * 返回 你可以获得的最大乘积 。
     * <p>
     * 示例 1:
     * 输入: n = 2
     * 输出: 1
     * 解释: 2 = 1 + 1, 1 × 1 = 1。
     * <p>
     * 示例 2:
     * 输入: n = 10
     * 输出: 36
     * 解释: 10 = 3 + 3 + 4, 3 × 3 × 4 = 36。
     */
    @Test
    void integerBreak() {
        Assertions.assertEquals(1, DPUtil.integerBreak(2));
        Assertions.assertEquals(36, DPUtil.integerBreak(10));
        Assertions.assertEquals(1, DPUtil.integerBreakBackTracking(2));
    }

    /**
     * 139. 单词拆分（属于拆分问题，也可以当做完全背包是否存在问题来看）
     * 给你一个字符串 s 和一个字符串列表 wordDict 作为字典。如果可以利用字典中出现的一个或多个单词拼接出 s 则返回 true。
     * 注意：不要求字典中出现的单词全部都使用，并且字典中的单词可以【重复使用】。
     * <p>
     * 示例 1：
     * 输入: s = "leetcode", wordDict = ["leet", "code"]
     * 输出: true
     * 解释: 返回 true 因为 "leetcode" 可以由 "leet" 和 "code" 拼接成。
     * <p>
     * 示例 2：
     * 输入: s = "applepenapple", wordDict = ["apple", "pen"]
     * 输出: true
     * 解释: 返回 true 因为 "applepenapple" 可以由 "apple" "pen" "apple" 拼接成。
     * 注意，你可以重复使用字典中的单词。
     * <p>
     * 示例 3：
     * 输入: s = "catsandog", wordDict = ["cats", "dog", "sand", "and", "cat"]
     * 输出: false
     */
    @Test
    void wordBreak() {
        Assertions.assertTrue(DPUtil.wordBreak("leetcode", Arrays.asList("leet", "code")));
        Assertions.assertTrue(DPUtil.wordBreak("applepenapple", Arrays.asList("apple", "pen")));
        Assertions.assertFalse(DPUtil.wordBreak("catsandog", Arrays.asList("cats", "dog", "sand", "and", "cat")));
    }

    /**
     * 121. 买卖股票的最佳时机（仅允许1次买卖，只是买入前必须都卖掉）
     * 给定一个数组 prices ，它的第 i 个元素 prices[i] 表示一支给定股票第 i 天的价格。
     * 你只能选择 某一天 买入这只股票，并选择在 未来的某一个不同的日子 卖出该股票。设计一个算法来计算你所能获取的最大利润。
     * 返回你可以从这笔交易中获取的最大利润。如果你不能获取任何利润，返回 0 。
     * <p>
     * 示例 1：
     * 输入：[7,1,5,3,6,4]
     * 输出：5
     * 解释：在第 2 天（股票价格 = 1）的时候买入，在第 5 天（股票价格 = 6）的时候卖出，最大利润 = 6-1 = 5 。
     * 注意利润不能是 7-1 = 6, 因为卖出价格需要大于买入价格；同时，你不能在买入前卖出股票。
     * <p>
     * 示例 2：
     * 输入：prices = [7,6,4,3,1]
     * 输出：0
     * 解释：在这种情况下, 没有交易完成, 所以最大利润为 0。
     */
    @Test
    void maxProfitOnceTransition() {
        Assertions.assertEquals(5, DPUtil.maxProfitOnceTransaction(new int[]{7, 1, 5, 3, 6, 4}));
        Assertions.assertEquals(0, DPUtil.maxProfitOnceTransaction(new int[]{7, 6, 4, 3, 1}));
        // 记录最大值，迭代出最大值的方式
        Assertions.assertEquals(5, DPUtil.maxProfitOnceTransition2(new int[]{7, 1, 5, 3, 6, 4}));
        Assertions.assertEquals(0, DPUtil.maxProfitOnceTransition2(new int[]{7, 6, 4, 3, 1}));
    }

    /**
     * 122. 买卖股票的最佳时机 II（买卖多次）
     * 给你一个整数数组 prices ，其中 prices[i] 表示某支股票第 i 天的价格。
     * 在每一天，你可以决定是否购买和/或出售股票。你在任何时候 最多 只能持有 一股 股票。你也可以先购买，然后在 同一天 出售。
     * 返回 你能获得的 最大 利润 。
     * <p>
     * 示例 1：
     * 输入：prices = [7,1,5,3,6,4]
     * 输出：7
     * 解释：在第 2 天（股票价格 = 1）的时候买入，在第 3 天（股票价格 = 5）的时候卖出, 这笔交易所能获得利润 = 5 - 1 = 4。
     * 随后，在第 4 天（股票价格 = 3）的时候买入，在第 5 天（股票价格 = 6）的时候卖出, 这笔交易所能获得利润 = 6 - 3 = 3。
     * 最大总利润为 4 + 3 = 7 。
     * <p>
     * 示例 2：
     * 输入：prices = [1,2,3,4,5]
     * 输出：4
     * 解释：在第 1 天（股票价格 = 1）的时候买入，在第 5 天 （股票价格 = 5）的时候卖出, 这笔交易所能获得利润 = 5 - 1 = 4。
     * 最大总利润为 4 。
     * <p>
     * 示例 3：
     * 输入：prices = [7,6,4,3,1]
     * 输出：0
     * 解释：在这种情况下, 交易无法获得正利润，所以不参与交易可以获得最大利润，最大利润为 0。
     */
    @Test
    void maxProfit() {
        Assertions.assertEquals(7, DPUtil.maxProfitMultipleTransaction(new int[]{7, 1, 5, 3, 6, 4}));
        Assertions.assertEquals(0, DPUtil.maxProfitMultipleTransaction(new int[]{7, 6, 4, 3, 1}));
        Assertions.assertEquals(0, DPUtil.maxProfitMultipleTransaction(new int[]{3, 3, 3}));
        Assertions.assertEquals(6, DPUtil.maxProfitMultipleTransaction(new int[]{1, 2, 3, 7}));
    }

    /**
     * 714. 买卖股票的最佳时机含手续费
     * 给定一个整数数组 prices，其中 prices[i]表示第 i 天的股票价格 ；整数 fee 代表了交易股票的手续费用。
     * 你可以【无限次】地完成交易，但是你每笔交易都需要付手续费。如果你已经购买了一个股票，在卖出它之前你就不能再继续购买股票了。
     * 返回获得利润的最大值。
     * 注意：这里的一笔交易指买入持有并卖出股票的整个过程，每笔交易你只需要为支付一次手续费。
     * <p>
     * 示例 1：
     * 输入：prices = [1, 3, 2, 8, 4, 9], fee = 2
     * 输出：8
     * 解释：能够达到的最大利润:
     * 在此处买入 prices[0] = 1
     * 在此处卖出 prices[3] = 8
     * 在此处买入 prices[4] = 4
     * 在此处卖出 prices[5] = 9
     * 总利润: ((8 - 1) - 2) + ((9 - 4) - 2) = 8
     * <p>
     * 示例 2：
     * 输入：prices = [1,3,7,5,10,3], fee = 3
     * 输出：6
     */
    @Test
    void maxProfitTransactionsWithFee() {
        Assertions.assertEquals(8, DPUtil.maxProfitTransactionsWithFee(new int[]{1, 3, 2, 8, 4, 9}, 2));
        Assertions.assertEquals(6, DPUtil.maxProfitTransactionsWithFee(new int[]{1, 3, 7, 5, 10, 3}, 3));
    }

    /**
     * 123. 买卖股票的最佳时机 III
     * 给定一个数组，它的第 i 个元素是一支给定的股票在第 i 天的价格。
     * 设计一个算法来计算你所能获取的最大利润。你最多可以完成 两笔 交易。
     * 注意：你不能同时参与多笔交易（你必须在再次购买前出售掉之前的股票）。
     * <p>
     * 示例 1:
     * 输入：prices = [3,3,5,0,0,3,1,4]
     * 输出：6
     * 解释：在第 4 天（股票价格 = 0）的时候买入，在第 6 天（股票价格 = 3）的时候卖出，这笔交易所能获得利润 = 3-0 = 3 。
     * 随后，在第 7 天（股票价格 = 1）的时候买入，在第 8 天 （股票价格 = 4）的时候卖出，这笔交易所能获得利润 = 4-1 = 3 。
     * <p>
     * 示例 2：
     * 输入：prices = [1,2,3,4,5]
     * 输出：4
     * 解释：在第 1 天（股票价格 = 1）的时候买入，在第 5 天 （股票价格 = 5）的时候卖出, 这笔交易所能获得利润 = 5-1 = 4 。
     * 注意你不能在第 1 天和第 2 天接连购买股票，之后再将它们卖出。
     * 因为这样属于同时参与了多笔交易，你必须在再次购买前出售掉之前的股票。
     * <p>
     * 示例 3：
     * 输入：prices = [7,6,4,3,1]
     * 输出：0
     * 解释：在这个情况下, 没有交易完成, 所以最大利润为 0。
     */
    @Test
    void maxProfitTwoTransaction() {
        // 直接三维：最容易想到，且可读性好
        Assertions.assertEquals(6, DPUtil.maxProfitTwoTransactions(new int[]{3, 3, 5, 0, 0, 3, 1, 4}));
        Assertions.assertEquals(4, DPUtil.maxProfitTwoTransactions(new int[]{1, 2, 3, 4, 5}));
        Assertions.assertEquals(0, DPUtil.maxProfitTwoTransactions(new int[]{7, 6, 4, 3, 1}));
        // 根据买卖动作来划分dp，也比较清晰
        Assertions.assertEquals(6, DPUtil.maxProfitTwoTransactions2(new int[]{3, 3, 5, 0, 0, 3, 1, 4}));
        Assertions.assertEquals(4, DPUtil.maxProfitTwoTransactions2(new int[]{1, 2, 3, 4, 5}));
        Assertions.assertEquals(0, DPUtil.maxProfitTwoTransactions2(new int[]{7, 6, 4, 3, 1}));
        // 滚动数组，忽略
        Assertions.assertEquals(6, DPUtil.maxProfitTwoTransactions22(new int[]{3, 3, 5, 0, 0, 3, 1, 4}));
        Assertions.assertEquals(4, DPUtil.maxProfitTwoTransactions22(new int[]{1, 2, 3, 4, 5}));
        Assertions.assertEquals(0, DPUtil.maxProfitTwoTransactions22(new int[]{7, 6, 4, 3, 1}));
        // 记录最大值，迭代出最大值的方式
        Assertions.assertEquals(6, DPUtil.maxProfitTwoTransactions3(new int[]{3, 3, 5, 0, 0, 3, 1, 4}));
        Assertions.assertEquals(4, DPUtil.maxProfitTwoTransactions3(new int[]{1, 2, 3, 4, 5}));
        Assertions.assertEquals(0, DPUtil.maxProfitTwoTransactions3(new int[]{7, 6, 4, 3, 1}));
    }

    /**
     * 188. 买卖股票的最佳时机 IV
     * 给你一个整数数组 prices 和一个整数 k ，其中 prices[i] 是某支给定的股票在第 i 天的价格。
     * 设计一个算法来计算你所能获取的最大利润。你最多可以完成 k 笔交易。也就是说，你最多可以买 k 次，卖 k 次。
     * 注意：你不能同时参与多笔交易（你必须在再次购买前出售掉之前的股票）。
     * <p>
     * 示例 1：
     * 输入：k = 2, prices = [2,4,1]
     * 输出：2
     * 解释：在第 1 天 (股票价格 = 2) 的时候买入，在第 2 天 (股票价格 = 4) 的时候卖出，这笔交易所能获得利润 = 4-2 = 2 。
     * <p>
     * 示例 2：
     * 输入：k = 2, prices = [3,2,6,5,0,3]
     * 输出：7
     * 解释：在第 2 天 (股票价格 = 2) 的时候买入，在第 3 天 (股票价格 = 6) 的时候卖出, 这笔交易所能获得利润 = 6-2 = 4 。
     * 随后，在第 5 天 (股票价格 = 0) 的时候买入，在第 6 天 (股票价格 = 3) 的时候卖出, 这笔交易所能获得利润 = 3-0 = 3 。
     */
    @Test
    void maxProfitLimitedTransaction() {
        // 简单了解即可
        Assertions.assertEquals(2, DPUtil.maxProfitKTransactions(new int[]{2, 4, 1}, 2));
        Assertions.assertEquals(7, DPUtil.maxProfitKTransactions(new int[]{3, 2, 6, 5, 0, 3}, 2));
        // 我更偏向这种方式：可读性强
        Assertions.assertEquals(2, DPUtil.maxProfitKTransactions2(new int[]{2, 4, 1}, 2));
        Assertions.assertEquals(7, DPUtil.maxProfitKTransactions2(new int[]{3, 2, 6, 5, 0, 3}, 2));
    }

    /**
     * 309. 买卖股票的最佳时机含冷冻期（当天内不能卖出后又买入当天）
     * 给定一个整数数组prices，其中第  prices[i] 表示第 i 天的股票价格 。
     * 设计一个算法计算出最大利润。在满足以下约束条件下，你可以尽可能地完成更多的交易（多次买卖一支股票）:
     * 卖出股票后，你无法在第二天买入股票 【即冷冻期为 1 天】。
     * 注意：你不能同时参与多笔交易（你必须在再次购买前出售掉之前的股票）。
     * <p>
     * 示例 1:
     * 输入: prices = [1,2,3,0,2]
     * 输出: 3
     * 解释: 对应的交易状态为: [买入, 卖出, 冷冻期, 买入, 卖出]
     * <p>
     * 示例 2:
     * 输入: prices = [1]
     * 输出: 0
     */
    @Test
    void maxProfitFreezeTransactions() {
        Assertions.assertEquals(3, DPUtil.maxProfitFreezeTransactions(new int[]{1, 2, 3, 0, 2}));
        Assertions.assertEquals(0, DPUtil.maxProfitFreezeTransactions(new int[]{1}));
    }
    /**
     * 647. 回文子串
     * 给你一个字符串 s ，请你统计并返回这个字符串中 回文子串 的数目。
     * 回文字符串 是正着读和倒过来读一样的字符串。
     * 子字符串 是字符串中的由连续字符组成的一个序列。
     * <p>
     * 示例 1：
     * 输入：s = "abc"
     * 输出：3
     * 解释：三个回文子串: "a", "b", "c"
     * <p>
     * 示例 2：
     * 输入：s = "aaa"
     * 输出：6
     * 解释：6个回文子串: "a", "a", "a", "aa", "aa", "aaa"
     */
    @Test
    void countSubstrings() {
        Assertions.assertEquals(3, DPUtil.countSubstrings("abc"));
        Assertions.assertEquals(6, DPUtil.countSubstrings("aaa"));
        Assertions.assertEquals(3, DPUtil.countSubstrings2("abc"));
        Assertions.assertEquals(6, DPUtil.countSubstrings2("aaa"));
    }

    /**
     * 5. 最长回文子串
     * 给你一个字符串 s ，找出其中最长的回文子序列，并返回该序列的长度。
     * 子序列定义为：不改变剩余字符顺序的情况下，删除某些字符或者不删除任何字符形成的一个序列。
     * <p>
     * <p>
     * 示例 1：
     * 输入：s = "bbbab"
     * 输出：4
     * 解释：一个可能的最长回文子序列为 "bbbb" 。
     * <p>
     * 示例 2：
     * 输入：s = "cbbd"
     * 输出：2
     * 解释：一个可能的最长回文子序列为 "bb" 。
     */
    @Test
    void longestPalindromeSubseq() {
        Assertions.assertEquals(4, DPUtil.longestPalindromeSubseq("bbbab"));
        Assertions.assertEquals(1, DPUtil.longestPalindromeSubseq("a"));
    }

    /**
     * 392. 判断子序列（匹配t时，可非连续）
     * 给定字符串 s 和 t ，判断 s 是否为 t 的子序列。
     * 字符串的一个子序列是原始字符串删除一些（也可以不删除）字符而不改变剩余字符相对位置形成的新字符串。
     * （例如，"ace"是"abcde"的一个子序列，而"aec"不是）。
     * 【进阶：如果有大量输入的 S】
     * 称作 S1, S2, ... , Sk 其中k >= 10亿，你需要依次检查它们是否为T的子序列。在这种情况下，你会怎样改变代码？
     * <p>
     * 示例 1：
     * 输入：s = "abc", t = "ahbgdc"
     * 输出：true
     * 示例 2：
     * <p>
     * 输入：s = "axc", t = "ahbgdc"
     * 输出：false
     */
    @Test
    void isSubsequence() {
        // 使用栈
        Assertions.assertTrue(DPUtil.isSubsequence("abc", "ahbgdc"));
        Assertions.assertFalse(DPUtil.isSubsequence("axc", "ahbgdc"));
        // 双指针法
        Assertions.assertTrue(DPUtil.isSubsequence2("abc", "ahbgdc"));
        Assertions.assertFalse(DPUtil.isSubsequence2("axc", "ahbgdc"));
        // 二分查找优化性能
        Assertions.assertTrue(DPUtil.isSubsequence3("abc", "cahbgdc"));
        Assertions.assertFalse(DPUtil.isSubsequence3("axc", "ahbgdc"));
        // dp实现
        Assertions.assertTrue(DPUtil.isSubsequence4("abc", "cahbgdc"));
        Assertions.assertFalse(DPUtil.isSubsequence4("axc", "ahbgdc"));
        // dp优化性能
        Assertions.assertFalse(DPUtil.fastSubsequence("axc", "ahbgdc"));
    }

    /**
     * 583. 两个字符串的删除操作
     * 给定两个单词 word1 和 word2 ，返回使得 word1 和  word2 相同所需的最小步数。
     * 每步 可以删除任意一个字符串中的一个字符。
     * <p>
     * 示例 1：
     * 输入: word1 = "sea", word2 = "eat"
     * 输出: 2
     * 解释: 第一步将 "sea" 变为 "ea" ，第二步将 "eat "变为 "ea"
     * <p>
     * 示例  2:
     * 输入：word1 = "leetcode", word2 = "etco"
     * 输出：4
     * <p>
     * 提示：
     * 1 <= word1.length, word2.length <= 500
     * word1 和 word2 只包含小写英文字母
     */
    @Test
    void minDistance() {
        Assertions.assertEquals(2, DPUtil.minDistance("sea", "eat"));
        Assertions.assertEquals(4, DPUtil.minDistance("leetcode", "etco"));
    }

    /**
     * 115. 不同的子序列（HARD）【匹配s时，可非连续】
     * 给你两个字符串 s 和 t ，统计并返回在 s 的 子序列 中 t 出现的个数。
     * 测试用例保证结果在 32 位有符号整数范围内。
     * <p>
     * 示例 1：
     * 输入：s = "rabbbit", t = "rabbit"
     * 输出：3
     * 解释：
     * 如下所示, 有 3 种可以从 s 中得到 "rabbit" 的方案。
     * rabb_it
     * rab_bit
     * ra_bbit
     * <p>
     * 示例 2：
     * 输入：s = "babgbag", t = "bag"
     * 输出：5
     * 解释：
     * 如下所示, 有 5 种可以从 s 中得到 "bag" 的方案。
     * bab_bag
     * b____ag
     * ba____g
     * __b__ag
     * ____bag
     */
    @Test
    void numDistinct() {
        Assertions.assertEquals(3, DPUtil.numDistinct("rabbbit", "rabbit"));
        Assertions.assertEquals(5, DPUtil.numDistinct("babgbag", "bag"));
    }

    /**
     * 72. 编辑距离
     * 给你两个单词 word1 和 word2， 请返回将 word1 转换成 word2 所使用的最少操作数。
     * 你可以对一个单词进行如下三种操作：
     * 插入一个字符
     * 删除一个字符
     * 替换一个字符
     * <p>
     * 示例 1：
     * 输入：word1 = "horse", word2 = "ros"
     * 输出：3
     * 解释：
     * horse -> rorse (将 'h' 替换为 'r')
     * rorse -> rose (删除 'r')
     * rose -> ros (删除 'e')
     * <p>
     * 示例 2：
     * 输入：word1 = "intention", word2 = "execution"
     * 输出：5
     * 解释：
     * intention -> inention (删除 't')
     * inention -> enention (将 'i' 替换为 'e')
     * enention -> exention (将 'n' 替换为 'x')
     * exention -> exection (将 'n' 替换为 'c')
     * exection -> execution (插入 'u')
     */
    @Test
    void minDistanceWithDifferentOp() {
        Assertions.assertEquals(3, DPUtil.minDistanceWithDifferentOp("horse", "ros"));
        Assertions.assertEquals(5, DPUtil.minDistanceWithDifferentOp("intention", "execution"));
    }

    /**
     * 300. 最长递增子序列【可以非连续】
     * 给你一个整数数组 nums ，找到其中最长严格递增子序列的长度。
     * 子序列 是由数组派生而来的序列，删除（或不删除）数组中的元素而不改变其余元素的顺序。例如，[3,6,2,7] 是数组 [0,3,1,6,2,2,7] 的子序列。
     * <p>
     * 示例 1：
     * 输入：nums = [10,9,2,5,3,7,101,18]
     * 输出：4
     * 解释：最长递增子序列是 [2,3,7,101]，因此长度为 4 。
     * <p>
     * 示例 2：
     * 输入：nums = [0,1,0,3,2,3]
     * 输出：4
     * <p>
     * 示例 3：
     * 输入：nums = [7,7,7,7,7,7,7]
     * 输出：1
     */
    @Test
    void lengthOfLIS() {
        Assertions.assertEquals(4, DPUtil.lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
        Assertions.assertEquals(4, DPUtil.lengthOfLIS(new int[]{0, 1, 0, 3, 2, 3}));
        Assertions.assertEquals(1, DPUtil.lengthOfLIS(new int[]{7, 7, 7, 7, 7, 7, 7}));
        Assertions.assertEquals(6, DPUtil.lengthOfLIS(new int[]{1, 3, 6, 7, 9, 4, 10, 5, 6}));
    }

    /**
     * 674. 最长连续递增序列
     * 给定一个未经排序的整数数组，找到最长且 连续递增的子序列，并返回该序列的长度。
     * 连续递增的子序列 可以由两个下标 l 和 r（l < r）确定，如果对于每个 l <= i < r，都有 nums[i] < nums[i + 1] ，
     * 那么子序列 [nums[l], nums[l + 1], ..., nums[r - 1], nums[r]] 就是连续递增子序列。
     * <p>
     * 示例 1：
     * 输入：nums = [1,3,5,4,7]
     * 输出：3
     * 解释：最长连续递增序列是 [1,3,5], 长度为3。
     * 尽管 [1,3,5,7] 也是升序的子序列, 但它不是连续的，因为 5 和 7 在原数组里被 4 隔开。
     * <p>
     * 示例 2：
     * 输入：nums = [2,2,2,2,2]
     * 输出：1
     * 解释：最长连续递增序列是 [2], 长度为1。
     */
    @Test
    void findLengthOfLIS() {
        Assertions.assertEquals(3, DPUtil.findLengthOfLIS(new int[]{1, 3, 5, 4, 7}));
        Assertions.assertEquals(1, DPUtil.findLengthOfLIS(new int[]{2, 2, 2, 2, 2}));
        Assertions.assertEquals(3, DPUtil.findLengthOfLIS2(new int[]{1, 3, 5, 4, 7}));
        Assertions.assertEquals(1, DPUtil.findLengthOfLIS2(new int[]{2, 2, 2, 2, 2}));
    }

    /**
     * 718. 最长重复子数组（连续）
     * 给两个整数数组 nums1 和 nums2 ，返回 两个数组中 公共的 、长度最长的子数组的长度 。
     * <p>
     * 示例 1：
     * 输入：nums1 = [1,2,3,2,1], nums2 = [3,2,1,4,7]
     * 输出：3
     * 解释：长度最长的公共子数组是 [3,2,1] 。
     * <p>
     * 示例 2：
     * 输入：nums1 = [0,0,0,0,0], nums2 = [0,0,0,0,0]
     * 输出：5
     */
    @Test
    void findLength() {
        Assertions.assertEquals(3, DPUtil.findLength(new int[]{1, 2, 3, 2, 1}, new int[]{3, 2, 1, 4, 7}));
        Assertions.assertEquals(5, DPUtil.findLength(new int[]{0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0}));
        Assertions.assertEquals(3, DPUtil.findLength3(new int[]{1, 2, 3, 2, 1}, new int[]{3, 2, 1, 4, 7}));
        Assertions.assertEquals(5, DPUtil.findLength3(new int[]{0, 0, 0, 0, 0}, new int[]{0, 0, 0, 0, 0}));
    }

    /**
     * 1143. 最长公共子序列
     * 给定两个字符串 text1 和 text2，返回这两个字符串的最长 公共子序列 的长度。如果不存在 公共子序列 ，返回 0 。
     * 一个字符串的 子序列 是由原字符串在【不改变字符的相对顺序】的情况下删除某些字符（也可以不删除任何字符）后组成的新字符串。
     * <p>
     * 示例 1：
     * 输入：text1 = "abcde", text2 = "ace"
     * 输出：3
     * 解释：最长公共子序列是 "ace" ，它的长度为 3 。
     * <p>
     * 示例 2：
     * 输入：text1 = "abc", text2 = "abc"
     * 输出：3
     * 解释：最长公共子序列是 "abc" ，它的长度为 3 。
     * <p>
     * 示例 3：
     * 输入：text1 = "abc", text2 = "def"
     * 输出：0
     * 解释：两个字符串没有公共子序列，返回 0 。
     */
    @Test
    void longestCommonSubsequence() {
        Assertions.assertEquals(3, DPUtil.longestCommonSubsequence("abcde", "ace"));
        Assertions.assertEquals(3, DPUtil.longestCommonSubsequence("abc", "abc"));
        Assertions.assertEquals(0, DPUtil.longestCommonSubsequence("abc", "def"));
        Assertions.assertEquals(1, DPUtil.longestCommonSubsequence("aba", "a"));
    }

    /**
     * 1035. 不相交的线（就是1143. 最长公共子序列的数字数组版本）
     * 在两条独立的水平线上按给定的顺序写下 nums1 和 nums2 中的整数。
     * 现在，可以绘制一些连接两个数字 nums1[i] 和 nums2[j] 的直线，这些直线需要同时满足：
     * nums1[i] == nums2[j]
     * 且绘制的直线不与任何其他连线（非水平线）相交。
     * 请注意，连线即使在端点也不能相交：每个数字只能属于一条连线。
     * 以这种方法绘制线条，并返回可以绘制的最大连线数。
     * <p>
     * 示例 1：
     * 输入：nums1 = [1,4,2], nums2 = [1,2,4]
     * 输出：2
     * 解释：可以画出两条不交叉的线，如上图所示。
     * 但无法画出第三条不相交的直线，因为从 nums1[1]=4 到 nums2[2]=4 的直线将与从 nums1[2]=2 到 nums2[1]=2 的直线相交。
     * <p>
     * 示例 2：
     * 输入：nums1 = [2,5,1,2,5], nums2 = [10,5,2,1,5,2]
     * 输出：3
     * <p>
     * 示例 3：
     * 输入：nums1 = [1,3,7,1,7,5], nums2 = [1,9,2,5,1]
     * 输出：2
     */
    @Test
    void maxUncrossedLines() {
        Assertions.assertEquals(2, DPUtil.maxUncrossedLines(new int[]{1, 4, 2}, new int[]{1, 2, 4}));
        Assertions.assertEquals(3, DPUtil.maxUncrossedLines(new int[]{2, 5, 1, 2, 5}, new int[]{10, 5, 2, 1, 5, 2}));
        Assertions.assertEquals(2, DPUtil.maxUncrossedLines(new int[]{1, 3, 7, 1, 7, 5}, new int[]{1, 9, 2, 5, 1}));
    }

    /**
     * 53. 最大子数组和(连续)
     * 给你一个整数数组 nums ，请你找出一个具有最大和的连续子数组（子数组最少包含一个元素），返回其最大和。
     * 子数组是数组中的一个连续部分。
     * <p>
     * 示例 1：
     * 输入：nums = [-2,1,-3,4,-1,2,1,-5,4]
     * 输出：6
     * 解释：连续子数组 [4,-1,2,1] 的和最大，为 6 。
     * <p>
     * 示例 2：
     * 输入：nums = [1]
     * 输出：1
     * <p>
     * 示例 3：
     * 输入：nums = [5,4,-1,7,8]
     * 输出：23
     */
    @Test
    void maxSubArray() {
        Assertions.assertEquals(6, DPUtil.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        Assertions.assertEquals(1, DPUtil.maxSubArray(new int[]{1}));
        Assertions.assertEquals(23, DPUtil.maxSubArray(new int[]{5, 4, -1, 7, 8}));
    }

    /**
     * 0-1背包问题: 有一组具有不同价值的物品，如何放入到最大承重的背包中，使得价值最大，每个物品最多加入一个到背包中
     */
    @Test
    void simpleBag() {
        // 1 3 4
        int[] weights = new int[]{1, 3, 4};
        int[] values = new int[]{10, 20, 30};
        int weightLimit = 7;
        Assertions.assertEquals(50, DPUtil.simpleBag(weights, values, weightLimit));
        Assertions.assertEquals(30, DPUtil.simpleBag(new int[]{1, 3, 5}, new int[]{10, 20, 30}, 4));
        Assertions.assertEquals(60, DPUtil.simpleBagByRollArray(new int[]{1, 3, 5}, new int[]{10, 20, 30}, 9));
        Assertions.assertEquals(0, DPUtil.simpleBagByRollArray(new int[]{1, 3, 5}, new int[]{10, 20, 30}, 0));
    }

    /**
     * 416. 分割等和子集（01背包是否可行的问题，容量sum/2）
     * 给你一个 只包含正整数 的 非空 数组 nums 。请你判断是否可以将这个数组分割成两个子集，使得两个子集的元素和相等。
     * <p>
     * 示例 1：
     * 输入：nums = [1,5,11,5]
     * 输出：true
     * 解释：数组可以分割成 [1, 5, 5] 和 [11] 。
     * <p>
     * 示例 2：
     * 输入：nums = [1,2,3,5]
     * 输出：false
     * 解释：数组不能分割成两个元素和相等的子集。
     */
    @Test
    void canPartition() {
        Assertions.assertTrue(DPUtil.canPartition(new int[]{1, 5, 11, 5}));
        Assertions.assertFalse(DPUtil.canPartition(new int[]{1, 2, 3, 5}));
        Assertions.assertTrue(DPUtil.canPartition(new int[]{1, 2, 1, 3, 1}));
    }

    /**
     * 1049. 最后一块石头的重量 II（01背包最大值问题，容量sum/2，重量和价值都是stone值）
     * 有一堆石头，用整数数组 stones 表示。其中 stones[i] 表示第 i 块石头的重量。
     * 每一回合，从中选出任意两块石头，然后将它们一起粉碎。假设石头的重量分别为 x 和 y，且 x <= y。那么粉碎的可能结果如下：
     * 如果 x == y，那么两块石头都会被完全粉碎；
     * 如果 x != y，那么重量为 x 的石头将会完全粉碎，而重量为 y 的石头新重量为 y-x。
     * 最后，最多只会剩下一块 石头。返回此石头 最小的可能重量 。如果没有石头剩下，就返回 0。
     * <p>
     * 示例 1：
     * 输入：stones = [2,7,4,1,8,1]
     * 输出：1
     * 解释：
     * 组合 2 和 4，得到 2，所以数组转化为 [2,7,1,8,1]，
     * 组合 7 和 8，得到 1，所以数组转化为 [2,1,1,1]，
     * 组合 2 和 1，得到 1，所以数组转化为 [1,1,1]，
     * 组合 1 和 1，得到 0，所以数组转化为 [1]，这就是最优值。
     * <p>
     * 示例 2：
     * 输入：stones = [31,26,33,21,40]
     * 输出：5
     */
    @Test
    void lastStoneWeightII() {
        Assertions.assertEquals(1, DPUtil.lastStoneWeightII(new int[]{2, 7, 4, 1, 8, 1}));
        Assertions.assertEquals(5, DPUtil.lastStoneWeightII(new int[]{31, 26, 33, 21, 40}));
        Assertions.assertEquals(1, DPUtil.lastStoneWeightII2(new int[]{2, 7, 4}));
        Assertions.assertEquals(1, DPUtil.lastStoneWeightII2(new int[]{2, 4, 7}));
    }

    /**
     * 494. 目标和（01背包方案种数问题，容量(sum+target)/2）
     * 给你一个非负整数数组 nums 和一个整数 target 。
     * 向数组中的每个整数前添加 '+' 或 '-' ，然后串联起所有整数，可以构造一个 表达式 ：
     * 例如，nums = [2, 1] ，可以在 2 之前添加 '+' ，在 1 之前添加 '-' ，然后串联起来得到表达式 "+2-1" 。
     * 返回可以通过上述方法构造的、运算结果等于 target 的不同 表达式 的数目。
     * <p>
     * 示例 1：
     * 输入：nums = [1,1,1,1,1], target = 3
     * 输出：5
     * 解释：一共有 5 种方法让最终目标和为 3 。
     * -1 + 1 + 1 + 1 + 1 = 3
     * +1 - 1 + 1 + 1 + 1 = 3
     * +1 + 1 - 1 + 1 + 1 = 3
     * +1 + 1 + 1 - 1 + 1 = 3
     * +1 + 1 + 1 + 1 - 1 = 3
     * <p>
     * 示例 2：
     * 输入：nums = [1], target = 1
     * 输出：1
     */
    @Test
    void findTargetSumWays() {
        Assertions.assertEquals(5, DPUtil.findTargetSumWays(new int[]{1, 1, 1, 1, 1}, 3));
        Assertions.assertEquals(1, DPUtil.findTargetSumWays(new int[]{1}, 1));
        Assertions.assertEquals(1, DPUtil.findTargetSumWays(new int[]{1, 1, 4, 2}, 2));
    }

    /**
     * 322. 零钱兑换 （完全背包最小值问题）
     * 给你一个整数数组 coins ，表示不同面额的硬币；以及一个整数 amount ，表示总金额。
     * 计算并返回可以凑成总金额所需的 【最少的硬币个数】 。如果没有任何一种硬币组合能组成总金额，返回 -1 。
     * 你可以认为【每种硬币的数量是无限的】。
     * <p>
     * 示例 1：
     * 输入：coins = [1, 2, 5], amount = 11
     * 输出：3
     * 解释：11 = 5 + 5 + 1
     * <p>
     * 示例 2：
     * 输入：coins = [2], amount = 3
     * 输出：-1
     * <p>
     * 示例 3：
     * 输入：coins = [1], amount = 0
     * 输出：0
     */
    @Test
    void coinChange() {
        Assertions.assertEquals(3, DPUtil.coinChange(new int[]{1, 2, 5}, 11));
        Assertions.assertEquals(-1, DPUtil.coinChange(new int[]{2}, 3));
        Assertions.assertEquals(0, DPUtil.coinChange(new int[]{1}, 0));
    }


    /**
     * （完全背包combination问题）
     * 自己出题：一个数组无重复元素，每个元素可重复使用，则能拼成target的方式有多少种【组合】
     * 输入：[1,2,3], target = 5
     * 输出：4 （{1+1+1+1+1}, {1+1+1+2}, {1+1+3}, {1+2+2}, {2+3}，组合数即1+2+2和2+1+2就是一种方式）
     * <p>
     * 输入：[7], target = 5
     * 输出：0
     */
    @Test
    void combinationOfSum() {
        Assertions.assertEquals(5, DPUtil.combinationOfSum(new int[]{1, 2, 3}, 5));
        Assertions.assertEquals(2, DPUtil.combinationOfSum(new int[]{1, 2}, 3));
        Assertions.assertEquals(0, DPUtil.combinationOfSum(new int[]{7}, 5));
    }

    /**
     * （完全背包permutation问题）
     * 自己出题：一个数组无重复元素，每个元素可重复使用，则能拼成target的方式有多少种【排列】
     * 输入：[1,2,3], target = 5
     * 输出：13
     * {1+1+1+1+1}, {2+1+1+1}, {1+2+1+1}, {1+1+2+1}, {1+1+1+2}, {3+1+1}, {1+3+1}, {1+1+3}, {1+2+2}, {2+1+2}, {2+2+1},
     * {2+3}, {3+2}
     * (1+2+2和2+1+2就是不同排列）
     *
     * <p>
     * 输入：[7], target = 5
     * 输出：0
     */
    @Test
    void permutationOfSum() {
        Assertions.assertEquals(13, DPUtil.permutationOfSum(new int[]{1, 2, 3}, 5));
        Assertions.assertEquals(7, DPUtil.permutationOfSum(new int[]{1, 2, 3}, 4));
        Assertions.assertEquals(4, DPUtil.permutationOfSum(new int[]{1, 3}, 5));
        Assertions.assertEquals(0, DPUtil.permutationOfSum(new int[]{7}, 5));
    }

    /**
     * 279. 完全平方数（完全背包最小值问题：价值即个数）
     * 给你一个整数 n ，返回 和为 n 的完全平方数的【最少数量】。
     * 完全平方数 是一个整数，其值等于另一个整数的平方；换句话说，其值等于一个整数自乘的积。例如，1、4、9 和 16 都是完全平方数，而 3 和 11 不是。
     * <p>
     * 示例 1：
     * 输入：n = 12
     * 输出：3
     * 解释：12 = 4 + 4 + 4
     * <p>
     * 示例 2：
     * 输入：n = 13
     * 输出：2
     * 解释：13 = 4 + 9
     */
    @Test
    void numSquare() {
        Assertions.assertEquals(3, DPUtil.numSquare(12));
        Assertions.assertEquals(2, DPUtil.numSquare(13));
    }

    /**
     * 你有一个背包，容量为 bag。（多重背包问题：leetcode基本不考）
     * <p>
     * 现在有 n 种物品，每种物品有：
     * •	weight[i]：重量
     * •	value[i]：价值
     * •	count[i]：最多可以选的数量
     */
    @Test
    void limitedCountObjectBag() {
        Assertions.assertEquals(36, DPUtil.limitedCountObjectBag(10, new int[]{2, 3, 5}, new int[]{6, 10, 20}, new int[]{2, 3, 1}));
    }

    /**
     * 474. 一和零（多维背包最大值问题）
     * 给你一个二进制字符串数组 strs 和两个整数 m 和 n 。
     * 请你找出并返回 strs 的最大子集的长度，该子集中 最多 有 m 个 0 和 n 个 1 。
     * 如果 x 的所有元素也是 y 的元素，集合 x 是集合 y 的 子集 。
     * <p>
     * 示例 1：
     * 输入：strs = ["10", "0001", "111001", "1", "0"], m = 5, n = 3
     * 输出：4
     * 解释：最多有 5 个 0 和 3 个 1 的最大子集是 {"10","0001","1","0"} ，因此答案是 4 。
     * 其他满足题意但较小的子集包括 {"0001","1"} 和 {"10","1","0"} 。{"111001"} 不满足题意，因为它含 4 个 1 ，大于 n 的值 3 。
     * 示例 2：
     * <p>
     * 输入：strs = ["10", "0", "1"], m = 1, n = 1
     * 输出：2
     * 解释：最大的子集是 {"0", "1"} ，所以答案是 2 。
     */
    @Test
    void findMaxForm() {
        Assertions.assertEquals(4, DPUtil.findMaxForm(new String[]{"10", "0001", "111001", "1", "0"}, 5, 3));
        Assertions.assertEquals(2, DPUtil.findMaxForm(new String[]{"10", "0", "1"}, 1, 1));
    }

    /**
     * 自己出题（分组背包最大值，基本不考分组背包，过一下就行）
     * 总容量：3
     * 物品分组1：
     * 重量：1，价值2
     * 重量：2，价值3
     * 物品分组2：
     * 重量：1，价值5
     * 重量：2，价值3
     * 重量：3，价值1
     * <p>
     * 只允许从每个分组里最多选出1个物品，求最大价值
     */
    @Test
    void groupBag() {
        List<Map<Integer, Integer>> list;
        int result;

// 测试用例1：你原来的例子
        list = new ArrayList<>();
        Map<Integer, Integer> map1 = new HashMap<>();
        Map<Integer, Integer> map2 = new HashMap<>();
        map1.put(1, 2);
        map1.put(2, 3);
        list.add(map1);

        map2.put(1, 5);
        map2.put(2, 3);
        map2.put(3, 1);
        list.add(map2);
        Assertions.assertEquals(8, DPUtil.groupBag(list, 3)); // 最大价值=8

// 测试用例2：总容量刚好能选一组最大价值
        list = new ArrayList<>();
        map1 = new HashMap<>();
        map1.put(1, 10);
        map1.put(2, 20);
        list.add(map1);
        map2 = new HashMap<>();
        map2.put(3, 30);
        map2.put(2, 25);
        list.add(map2);
        Assertions.assertEquals(50, DPUtil.groupBag(list, 5)); // 选重量2(20)+3(30)=50

// 测试用例3：容量小到只能选一件物品
        list = new ArrayList<>();
        map1 = new HashMap<>();
        map1.put(2, 5);
        map1.put(3, 10);
        list.add(map1);
        map2 = new HashMap<>();
        map2.put(2, 8);
        map2.put(3, 12);
        list.add(map2);
        Assertions.assertEquals(12, DPUtil.groupBag(list, 3)); // 容量3只能选第一组的3重量物品

// 测试用例4：只有一组
        list = new ArrayList<>();
        map1 = new HashMap<>();
        map1.put(1, 7);
        map1.put(2, 9);
        list.add(map1);
        Assertions.assertEquals(9, DPUtil.groupBag(list, 2)); // 容量2只能选重量2

// 测试用例5：每组只有一个物品
        list = new ArrayList<>();
        map1 = new HashMap<>();
        map1.put(1, 5);
        list.add(map1);
        map2 = new HashMap<>();
        map2.put(2, 10);
        list.add(map2);
        Map<Integer, Integer> map3 = new HashMap<>();
        map3.put(2, 7);
        list.add(map3);
        Assertions.assertEquals(15, DPUtil.groupBag(list, 3)); // 容量3只能选第1和第3组组合=5+7=12或第2组=10，最大是15? 先算一下
    }

    /**
     * 1155. 掷骰子等于目标和的方法数（不是背包问题；可当做分组背包问题来解决，太难了，忽略背包的思路）
     * 这里有 n 个一样的骰子，每个骰子上都有 k 个面，分别标号为 1 到 k 。
     * 给定三个整数 n、k 和 target，请返回投掷骰子的所有可能得到的结果（共有 kn 种方式），使得骰子面朝上的数字总和等于 target。
     * 由于答案可能很大，你需要对 10^9 + 7【取模】。
     * <p>
     * 示例 1：
     * 输入：n = 1, k = 6, target = 3
     * 输出：1
     * 解释：你掷了一个有 6 个面的骰子。
     * 得到总和为 3 的结果的方式只有一种。
     * <p>
     * 示例 2：
     * 输入：n = 2, k = 6, target = 7
     * 输出：6
     * 解释：你掷了两个骰子，每个骰子有 6 个面。
     * 有 6 种方式得到总和为 7 的结果: 1+6, 2+5, 3+4, 4+3, 5+2, 6+1。
     * <p>
     * 示例 3：
     * 输入：n = 30, k = 30, target = 500
     * 输出：222616187
     * 解释：返回的结果必须对 109 + 7 取模。
     */
    @Test
    void numRollsToTarget() {
        Assertions.assertEquals(1, DPUtil.numRollsToTarget(1, 6, 3));
        Assertions.assertEquals(6, DPUtil.numRollsToTarget(2, 6, 7));
        Assertions.assertEquals(222616187, DPUtil.numRollsToTarget(30, 30, 500));
    }


}