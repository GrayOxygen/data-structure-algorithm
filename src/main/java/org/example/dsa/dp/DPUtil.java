package org.example.dsa.dp;

import org.example.dsa.tree.TreeNode;

import java.util.*;

/**
 * Dynamic Programming动态规划
 * <p>
 * 关键几点：定义dp，确定遍历顺序，初始化值
 */
public class DPUtil {
    /**
     * tc: O(2^n), sc: O(n)
     * 因为调用深度是n，所以空间复杂度是O(n)
     *
     * @param n 数字个数，从1开始
     * @return
     */
    public static int fibRecursive(int n) {
        if (n <= 0)
            return 0;
        if (n <= 2)
            return 1;
        return fibRecursive(n - 1) + fibRecursive(n - 2);
    }

    /**
     * tc: O(n), sc: O(1)
     *
     * @param n
     * @return
     */
    public static int fibDP(int n) {
        if (n <= 0)
            return 0;
        if (n <= 2)
            return 1;
        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 1;
        for (int i = 3; i <= n; i++)
            dp[i] = dp[i - 1] + dp[i - 2];
        return dp[n];
    }

    /**
     * 递归实现
     *
     * @param n
     * @return
     */
    public static int climbStairs(int n) {
        if (n <= 1)
            return 1;
        // 爬楼梯，每次可爬1-2阶
        return climbStairs(n - 1) + climbStairs(n - 2);
    }

    /**
     * @param n
     * @return
     */
    public static int climbStairsDP(int n) {
        if (n <= 2)
            return n;
        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 2;
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 2] + dp[i - 1];
        }
        return dp[n];
    }

    public static int minCostClimbingStair(int[] cost) {
        if (null == cost || cost.length < 1)
            return 0;
        int n = cost.length;
        // 到达第n阶所需花费
        int[] dp = new int[n + 1];
        for (int i = 2; i <= n; i++) {
            dp[i] = Math.min(dp[i - 2] + cost[i - 2], dp[i - 1] + cost[i - 1]);
        }
        return dp[n];
    }

    public static int minCostClimbingStairsWithKSteps(int[] cost, int k) {
        if (null == cost || cost.length < 1)
            return 0;
        int n = cost.length;
        int[] dp = new int[n + 1];

        // dp[i] = 到达第 i 阶并支付 cost[i] 的最小总花费
        // 可以从地面（下标 < 0，花费 0）直接起步，因此前 k 阶天然覆盖
        for (int i = 0; i < n; i++) {
            int minPrev = Integer.MAX_VALUE;
            for (int j = 1; j <= k; j++) {
                int prev = i - j;
                int prevCost = prev < 0 ? 0 : dp[prev];
                minPrev = Math.min(minPrev, prevCost);
            }
            dp[i] = cost[i] + minPrev;
        }

        // 第 n 阶是顶部，到达顶部无需再付费
        int minPrev = Integer.MAX_VALUE;
        for (int j = 1; j <= k; j++) {
            int prev = n - j;
            int prevCost = prev < 0 ? 0 : dp[prev];
            minPrev = Math.min(minPrev, prevCost);
        }
        dp[n] = minPrev;

        return dp[n];
    }

    /**
     * 思路1：状态移动表达式：dp[i] = dp[i-1] + dp[i-2] + ... + dp[i-k]
     * 思路2：转为完全背包问题，那么就有k个物品，选出若干数，拼成容量为n
     *
     * @param n
     * @param k
     * @return
     */
    public static int maxWays(int n, int k) {
        if (0 == n)
            return 0;
        int[] dp = new int[n + 1];
        dp[0] = 1;// 地面也算一种
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= k; j++) {
                if (j > i)
                    continue;// 比如k大于n，则可能得到负数
                dp[i] += dp[i - j];
            }
        }
        return dp[n];
    }

    /**
     * 相当于从1,2,3,...,k中选若干个数，使得和为n，求方案数
     * 它们的时间复杂度都是 O(nk)，空间复杂度都是 O(n)。
     * 
     * @param n
     * @param k
     * @return
     */
    public static int maxWaysBackTracking(int n, int k) {
        memo.clear(); // 每次调用前清空
        return maxWaysTrack(n, k, n);
    }
    
    // 加个缓存
    public static Map<Integer, Integer> memo = new HashMap<>();

    public static int maxWaysTrack(int n, int k, int remain) {
        if (remain == 0)
            return 1;
        if (remain < 0)
            return 0;
        
        // 查缓存
        if (memo.containsKey(remain)) {
            return memo.get(remain);
        }

        int count = 0;
        for (int i = 1; i <= k; i++) {
            count += maxWaysTrack(n, k, remain - i);
        }

        // 存缓存
        memo.put(remain, count);
        return count;
    }

    public static int longestStr(int n) {
        if (n <= 0)
            return 0;
        if (n == 1)
            return 1;
        if (n == 2)
            return 2;
        if (n == 3)
            return 3;
        int first = 1;
        int second = 2;
        int third = 3;
        int res = 0;
        for (int i = 2; i < n; i++) {
            res = first + second + third;
            first = second;
            second = third;
            third = res;
        }
        return res;
    }

    /**
     * @param s
     * @return
     */
    public static int countSubstrings(String s) {
        int n = s.length();
        // dp[i][j]定义i-j区间内回文子序列个数
        boolean[][] dp = new boolean[n + 1][n + 1];
        int count = 0;
        // 先遍历长度，再遍历起点，保证了dp[i + 1][j - 1]在dp[i][j]前计算完（因为前者长度比后者短，所以长度升序遍历会保证长度短的先算好）
        for (int len = 1; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                if (len == 1) {
                    dp[i][j] = true; // 单字符必是回文
                } else if (len == 2) {
                    dp[i][j] = (s.charAt(i) == s.charAt(j));
                } else {
                    dp[i][j] = (s.charAt(i) == s.charAt(j)) && dp[i + 1][j - 1];
                }

                if (dp[i][j])
                    count++;
            }
        }
        return count;
    }

    /**
     * 掌握这种方法即可：dp[i][j]表示从i到j的子字符串是否为回文
     * 如果两头相等，且（中间长度小于3，或dp[i+1][j-1]为true），那么dp[i][j]为true
     * 遍历到回文时，计数即可
     * 因为dp[i][j]要依赖dp[i+1][j-1]，所以i从后面向前遍历，j从左边往右边遍历
     *
     * @param s
     * @return
     */
    public static int countSubstrings2(String s) {
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        int count = 0;
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j <= n - 1; j++) {
                if (s.charAt(i) == s.charAt(j) && (j - i <= 2 || dp[i + 1][j - 1])) {
                    dp[i][j] = true;
                    count++;
                }
            }
        }
        return count;
    }

    public static int longestPalindromeSubseq(String s) {
        if (null == s || s == "")
            return 0;
        int n = s.length();
        int[][] dp = new int[n][n];
        for (int i = n - 1; i >= 0; i--) {
            dp[i][i] = 1;
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = dp[i + 1][j - 1] + 2;
                } else {
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[0][n - 1];
    }

    /**
     * 求公共子字符串：核心是针对新遍历的元素做状态区分
     * s=abc和t=ab，比到最后，如果舍弃t，结果为1，舍弃s，结果为2
     * s=ab和t=abc，比到最后，如果舍弃t，结果为2，舍弃s，结果为1
     * 所以如果比较时，不相等，则Math.max(dp[i - 1][j], dp[i][j - 1])取最大值
     *
     * @param a
     * @param b
     * @return
     */
    public static int longestCommonSubsequence(String a, String b) {
        int m = a.length();
        int n = b.length();
        // 前i个 对应 前j个 得到的最大公共序列长度
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) { // 最后一个相等
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else { // 最后一个不等
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }

    /**
     * tc: O(m+n), tc: O(m)
     * 使用栈还行
     *
     * @param s
     * @param t
     * @return
     */
    public static boolean isSubsequence(String s, String t) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            stack.push(c);
        }
        for (int i = t.length() - 1; i >= 0; i--) {
            if (t.charAt(i) == stack.peek()) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /**
     * 双指针法，tc:O(m+n)
     *
     * @param s
     * @param t
     * @return
     */
    public static boolean isSubsequence2(String s, String t) {
        int i = 0, j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == s.length();
    }

    /**
     * 优化性能
     * abc cabdecj
     * 遍历s时，t中同字符的charIndex一定会>=s中同字符的charIndex，所以存储t中每个字符的下标
     * 所以遍历大量s，单次判断是否满足单个字符条件，只需要O(log2(n))
     * 所以tc为O(|s| log |t|), sc: O(t)
     *
     * @param s
     * @param t
     * @return
     */
    public static boolean isSubsequence3(String s, String t) {
        // value: 所有同字符的位置（按出现顺序排列）
        Map<Character, List<Integer>> indexMap = new HashMap<>();
        // 记录每个字母的所有位置
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            indexMap.computeIfAbsent(c, k -> new ArrayList<>()).add(i);
        }
        int prevIndex = -1; // 上一次匹配到的位置
        for (char c : s.toCharArray()) {
            if (!indexMap.containsKey(c))
                return false;
            List<Integer> pos = indexMap.get(c);
            // 在 pos 里二分查找 > prev 的最小值 （就是最近的同字符位置）
            int idx = upperBound(pos, prevIndex);
            if (idx == pos.size())
                return false; // 没找到
            prevIndex = pos.get(idx); // 更新 prev
        }
        return true;
    }

    // 二分查找：返回第一个 > target 的下标
    private static int upperBound(List<Integer> list, int target) {
        int l = 0, r = list.size() - 1;
        while (l <= r) {
            int mid = (l + r) / 2;
            if (list.get(mid) > target) {
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return r + 1;
    }

    /**
     * 这和计算最长公共序列长度题目一样，只是将结果与s长度判断是否相等
     * tc: O(m·n)，sc: O(m·n)
     *
     * @param s
     * @param t
     * @return
     */
    public static boolean isSubsequence4(String s, String t) {
        int m = s.length(), n = t.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        // 空字符串都是子串
        for (int i = 0; i < n; i++)
            dp[0][i] = true;
        for (int i = 1; i <= m; i++) {
            for (int j = i; j <= n; j++) {
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {// i不能变，因为要保证s被匹配完
                    dp[i][j] = dp[i][j - 1];
                }
            }
        }
        return dp[m][n];
    }

    /**
     * dp优化性能：将t预处理，则遍历s时，只需从t中查询即可
     *
     * @param s
     * @param t
     * @return
     */
    public static boolean fastSubsequence(String s, String t) {
        int n = t.length();
        // 从当前位置能否找到指定字母，如next[5]['c'-'a']=5, next[3]['c'-'a']=5表示从下标3开始，最近的c出现在下标为5的位置
        int[][] next = new int[n + 1][26];
        // 初始化：末尾为结束位置
        for (int i = 0; i < 26; i++) {
            next[n][i] = -1;
        }
        // 初始化：后续字母是否存在，保存最近的位置
        for (int i = n - 1; i >= 0; i--) {
            for (int j = 0; j < 26; j++) {
                next[i][j] = next[i + 1][j];
            }
            next[i][t.charAt(i) - 'a'] = i;
        }
        // 查询
        int pos = 0;
        for (char c : s.toCharArray()) {
            // 找最近出现的字母
            pos = next[pos][c - 'a'];
            if (-1 == pos)
                return false;
            pos++;
        }
        return true;
    }

    /**
     * 最难的是找到dp公式，尾部相等时，有两种情况
     * s = rabbitddit
     * t = rabbit
     * 比如遍历到s最后一个t，dp[i-1][j-1]值代表rabbitddi构成rabbit的种数，
     * 因为字母可以重复出现，所以，rabbitddi还可以构成rabbit，要加上这个，相当于是否使用s那个最后的t
     * rabbi____t：用的s最后的t，那么前面只需要看rabbi构成的情况，相当于dp[i-1][j-1]
     * rabbit____：没用s最后的t，那么用了前面的t，来构成t=rabbit，相当于dp[i-1][j]
     *
     * @param s
     * @param t
     * @return
     */
    public static int numDistinct(String s, String t) {
        int m = s.length(), n = t.length();
        // dp[i][j] 表示s的前i个，t的前j个，
        int[][] dp = new int[m + 1][n + 1];
        // t为空字符串，则s任何子序列都有一种表示方式
        for (int i = 0; i <= m; i++) {
            dp[i][0] = 1;
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    // 选用第i个 + 不选用第i个
                    dp[i][j] = dp[i - 1][j - 1] + dp[i - 1][j];
                } else {// t不能少，所以只有dp[i-1][j]，而没有dp[i][j-1]
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        return dp[m][n];
    }

    /**
     * 仍然是按两个序列的前i, j个元素来定义dp
     *
     * @param word1
     * @param word2
     * @return
     */
    public static int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[][] dp = new int[m + 1][n + 1];
        // 有空字符串的情况，初始化为另一个字符串长度
        for (int i = 1; i <= m; i++)
            dp[i][0] = i;
        for (int i = 1; i <= n; i++)
            dp[0][i] = i;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {// 两种不同的删除
                    dp[i][j] = Math.min(dp[i - 1][j], dp[i][j - 1]) + 1;
                }
            }
        }
        return dp[m][n];
    }

    public static int minDistanceWithDifferentOp(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[][] dp = new int[m + 1][n + 1];
        // 初始化
        for (int k = 0; k <= n; k++)
            dp[0][k] = k;
        for (int k = 0; k <= n; k++)
            dp[k][0] = k;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {// 依次为新增、替换、删除
                    dp[i][j] = Math.min(Math.min(dp[i - 1][j] + 1, dp[i - 1][j - 1] + 1), dp[i][j - 1] + 1);
                }
            }
        }
        return dp[m][n];
    }

    /**
     * 相交问题，实际上就是求不必连续的最大公共子字符串序列
     *
     * @param nums1
     * @param nums2
     * @return
     */
    public static int maxUncrossedLines(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (nums1[i - 1] == nums2[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }

    /**
     * 但凡是连续的要求，dp好像都简单一些
     *
     * @param nums1
     * @param nums2
     * @return
     */
    public static int findLength(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        int[][] dp = new int[m][n];
        int max = 0;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (nums1[i - 1] == nums2[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    max = Math.max(max, dp[i][j]);
                }
            }
        }
        return max;
    }

    /**
     * 滑动窗口实现
     * 例子
     * // 1 2 3 4 5
     * //2 3 4 5
     *
     * @param nums1
     * @param nums2
     * @return
     */
    public static int findLength3(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        int ans = 0;
        // nums2偏移到左边，最后一个元素和nums1数组第一个元素对齐
        for (int offset = -n + 1; offset < m; offset++) {
            int count = 0;
            // 窗口大小 0 - (n+offset)
            for (int i = 0; i < m && i < n + offset; i++) {
                int j = i - offset;
                if (j >= 0) {
                    if (nums1[i] == nums2[j]) {
                        count++;
                        ans = Math.max(ans, count);
                    } else { // 重置窗口
                        count = 0;
                    }
                }
            }
        }
        return ans;
    }

    /**
     * 这里不是用dp直接代表最终结果，而是迭代值的记录，然后从dp中求最值
     *
     * @param nums
     * @return
     */
    public static int lengthOfLIS(int[] nums) {
        if (null == nums)
            return 0;
        if (nums.length <= 1)
            return 1;

        int n = nums.length;
        int[] dp = new int[n];
        // 初始化
        for (int i = 0; i < n; i++)
            dp[i] = 1;

        int max = 0;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            max = Math.max(max, dp[i]);
        }
        return max;
    }

    /**
     * 反而更简单，因为只要挨个将后面与前面元素比较即可
     * tc: O(n), sc: O(n)
     *
     * @param nums
     * @return
     */
    public static int findLengthOfLIS(int[] nums) {
        if (null == nums || nums.length <= 0)
            return 0;
        int n = nums.length;
        int[] dp = new int[n];
        int max = 0;
        // 初始化为1
        for (int i = 0; i < n; i++)
            dp[i] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] > nums[i - 1]) {
                dp[i] = dp[i - 1] + 1;
            }
            max = Math.max(max, dp[i]);
        }
        return max;
    }

    /**
     * 优化下上面findLengthOfLIS的空间复杂度
     * tc: O(n), sc: O(1)
     *
     * @param nums
     * @return
     */
    public static int findLengthOfLIS2(int[] nums) {
        if (null == nums || nums.length <= 0)
            return 0;
        int n = nums.length;
        // dp[i] 第i个元素结尾时，最长连续子序列长度
        int cur = 1, max = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] > nums[i - 1]) {
                cur++;
            } else {
                cur = 1;
            }
            max = Math.max(cur, max);
        }
        return max;
    }

    /**
     * 和【674. 最长连续递增序列】要求连续性一样，初始化设置好了，问题就解决了
     * 这里设置为自己，最大值要么是前面的加上当前值，要么就是当前值（相当于能够区分子段了，674中则是通过单调性变化来判断）
     *
     * @param nums
     * @return
     */
    public static int maxSubArray(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n + 1];
        int max = nums[0];
        // 初始化为自己
        for (int i = 1; i <= n; i++)
            dp[i] = nums[i - 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = Math.max(dp[i - 1] + nums[i - 1], nums[i - 1]);
            max = Math.max(max, dp[i]);
        }
        return max;
    }

    /**
     * 采用二维定义状态: 01背包问题
     * <p>
     * 解释：如从重量1价值15，重量3价值20，重量4价值30中选出若干物品的最大价值，要求总重量不超过5
     * 先看只选a，在若干价值下的最大值，然后在选a的基础上，再选个b，会发现结果要判断是否选b
     * 0 1 2 3 4 5
     * a 15 15 15 15 15 15
     * b 15 15 15 20 35 35
     * c
     *
     * @param weights
     * @param values
     * @param weightLimit
     * @return
     */
    public static int simpleBag(int[] weights, int[] values, int weightLimit) {
        int n = weights.length;
        if (n == 0 || 0 == weightLimit)
            return 0;
        // dp[i][j]:dp[前i个物品][背包承重]的最大价值
        int[][] dp = new int[n + 1][weightLimit + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= weightLimit; w++) {
                // 分情况状态转移：当前物品超出当前承重，无法放入
                if (w < weights[i - 1]) {
                    dp[i][w] = dp[i - 1][w];
                } else {
                    // 不选当前物品：dp[i-1][w]
                    dp[i][w] = Math.max(dp[i - 1][w], dp[i - 1][w - weights[i - 1]] + values[i - 1]);
                }
            }
        }
        return dp[n][weightLimit];
    }

    /**
     * 记住这种解法即可
     * 改为滚动数组，用一维代替二维（不容易想到），01背包问题
     * tc: O(n*w), sc: O(w)
     * 之所以倒序，直接靠记忆了：原因是像二维那样升序处理，就无法保证dp[j-w]=dp[i-1][j-w]
     * 只有一维才有这个问题，如果weight升序遍历，读取左边 → 左边更新 → 新值，导致dp[j-w]会包含一些重复计算的值
     *
     * @param weights
     * @param values
     * @param bag
     * @return
     */
    public static int simpleBagByRollArray(int[] weights, int[] values, int bag) {
        int n = weights.length;
        if (n == 0 || 0 == bag)
            return 0;

        int[] dp = new int[bag + 1];

        for (int i = 0; i < n; i++) {
            // 每次都计算出当前物品（加上前i-1个的总价值）在各个承重下的最大价值，即每个物品只会被算一次
            for (int w = bag; w >= weights[i]; w--) {
                // 不选，或选当前物品
                dp[w] = Math.max(dp[w], dp[w - weights[i]] + values[i]);
            }
        }
        return dp[bag];
    }

    /**
     * 完全背包，最好的办法就是用例子模拟一遍
     *
     * @param weights
     * @param values
     * @param weightLimit
     * @return
     */
    public static int simpleBagWithCountlessObj(int[] weights, int[] values, int weightLimit) {
        int n = weights.length;
        if (n == 0 || 0 == weightLimit)
            return 0;

        int[] dp = new int[weightLimit + 1];

        for (int i = 1; i <= n; i++) {
            // 每次计算物品在不同承重下的价值，都会被累积到下一个计算中，即dp[1]会叠加到dp[2]，以此类推
            for (int w = weights[i - 1]; w <= weightLimit; w++) {
                dp[w] = Math.max(dp[w], dp[w - weights[i - 1]] + values[i - 1]);
            }
        }
        return dp[weightLimit];
    }

    /**
     * 转为完全背包min问题：
     * 这里的价值相当于每个物品都是1，即选用了1个硬币
     *
     * @param coins
     * @param bag
     * @return
     */
    public static int coinChange(int[] coins, int bag) {
        int[] dp = new int[bag + 1];
        // 避免 + 1 后溢出，变为负数
        Arrays.fill(dp, Integer.MAX_VALUE / 2);
        dp[0] = 0;

        for (int i = 0; i < coins.length; i++) {// 物品
            for (int w = coins[i]; w <= bag; w++) {// 重量
                dp[w] = Math.min(dp[w], dp[w - coins[i]] + 1);
            }
        }
        return dp[bag] >= Integer.MAX_VALUE / 2 ? -1 : dp[bag];
    }

    /**
     * 转为0-1背包问题：
     * nums就是重量，values都是1，sum/2就是bag，只要能装满这个bag，那么肯定能平分
     *
     * @param nums
     * @return
     */
    public static boolean canPartition(int[] nums) {
        if (null == nums || nums.length <= 0)
            return false;
        int sum = 0;
        for (int temp : nums)
            sum += temp;
        if (sum % 2 != 0)
            return false;
        int bag = sum / 2;
        boolean[] dp = new boolean[bag + 1];
        dp[0] = true;
        for (int i = 0; i < nums.length; i++) {
            for (int j = bag; j >= nums[i]; j--) {
                dp[j] = dp[j] || dp[j - nums[i]];
            }
        }
        return dp[bag];
    }

    /**
     * 转为背包问题：
     * 粉碎石头是y-x，数组每个元素仅被用到一次，所以最终就是有一堆数是正，一堆数是负，这就是划分等和子集问题
     * 容量：sum/2
     * 物品：数组
     * 价值：数组中的数值
     * 0/1背包最值问题，求装包中价值最大的情况（即最接近sum/2）
     *
     * @param stones
     * @return
     */
    public static int lastStoneWeightII(int[] stones) {
        if (null == stones || stones.length <= 0)
            return 0;
        int sum = 0;
        for (int num : stones)
            sum += num;
        int bag = sum / 2;// 11: 2, 7, 4, 1, 8, 1
        int[] dp = new int[bag + 1];
        for (int i = 0; i < stones.length; i++) {
            for (int w = bag; w >= stones[i]; w--) {
                dp[w] = Math.max(dp[w], dp[w - stones[i]] + stones[i]);
            }
        }
        return sum - 2 * dp[bag];
    }

    /**
     * 本质问题还是划分为正负两部分数，这个解法非常妙
     *
     * @param stones
     * @return
     */
    public static int lastStoneWeightII2(int[] stones) {
        // 存储了所有加减的情况：stone[i] +/- stone[i+1] +/- stone[i+2]...
        Set<Integer> set = new HashSet<>();
        set.add(0);
        for (int stone : stones) {
            Set<Integer> next = new HashSet<>();
            for (int s : set) {
                next.add(s + stone); // 全是正(未击碎过的)情况：把 num 加到正堆
                next.add(Math.abs(s - stone)); // 前面有正有负(击碎过的)情况：把 stone 加到负堆
            }
            set = next;
        }
        return Collections.min(set);
    }

    /**
     * 转为01背包问题：
     * 如果target为目标和，则
     * P + N = sum
     * P - N = target
     * 所以P = (sum + target)/2, P为所有标记+的数字，N为所有标记-的数字, sum总数组和
     * 也就是说这是在选出若干个数，凑够(sum + target)/2, 就是一个符合的表达式。
     * <p>
     * 这里没有价值，且每个数字只能用1次，所以是01背包问题
     * 容量：(sum+target)/2
     * 物品：数组内的数字
     *
     * @param nums
     * @param target
     * @return
     */
    public static int findTargetSumWays(int[] nums, int target) {
        if (null == nums || nums.length <= 0)
            return 0;
        int sum = 0;
        for (int n : nums)
            sum += n;
        int bag = (sum + target) / 2;
        // dp[i]表示从nums找选出一些数，凑成capacity容量的方式
        int[] dp = new int[bag + 1];
        dp[0] = 1;

        for (int i = 0; i < nums.length; i++) {// 物品
            for (int w = bag; w >= nums[i]; w--) {// 重量
                dp[w] += dp[w - nums[i]];
            }
        }
        return dp[bag];
    }

    /**
     * 完全背包组合数
     *
     * @param nums
     * @param target
     * @return
     */
    public static int combinationOfSum(int[] nums, int target) {
        int[] dp = new int[target + 1];
        dp[0] = 1;
        for (int i = 0; i < nums.length; i++) {// 物品
            for (int w = nums[i]; w <= target; w++) {// 重量
                // 与顺序无关，去重复：因为每个物品只会计算一次
                dp[w] = dp[w] + dp[w - nums[i]];
            }
        }
        return dp[target];
    }

    /**
     * 完全背包排列数
     * 组合和排列关于顺序的区别：
     * <p>
     * 组合：每个物品在不同重量下，每次都会算出某物品下的所有组合，就不会重复
     * 排列：每个重量下找所有物品，满足特定重量，所以相同组合的不同顺序，会出现
     * 比如爬梯子问题，capacity=3爬到第3阶, objs=2物品即步长1-2，dp[i]就是到第i阶的路径总数
     * 组合遍历：for(int i=1;i<=2;i++)物品 for(int w=1;w<=3;w++)重量 ...状态迁移...
     * 物品1
     * dp[1] = dp[1] + dp[0] = 1 相当于1步步走，到第1阶的最多走法
     * dp[2] = dp[2] + dp[1] = 1 相当于1步步走，到第2阶的最多走法
     * dp[3] = dp[3] + dp[2] = 1 相当于1步步走，到第3阶的最多走法
     * 物品2
     * dp[2] = dp[2] + dp[0] = 2 相当于1步步走，和2步2步走，到第2阶的最多走法
     * dp[3] = dp[3] + dp[1] = 2 相当于1步步走，和2步2步走，到第3阶的最多走法
     * 排列遍历：for(int w=1;w<=3;w++)重量 for(int i=1;i<=2;i++)物品 if(w>=i) ...状态迁移...
     * dp[1] = dp[1] + dp[0] = 1
     * dp[2] = dp[2] + dp[1] = 1
     * dp[2] = dp[2] + dp[0] = 2
     * dp[3] = dp[3] + dp[2] = 2
     * dp[3] = dp[3] + dp[1] = 3
     *
     * @param nums
     * @param target
     * @return
     */
    public static int permutationOfSum(int[] nums, int target) {
        // dp[i]: 构成i总和的排列方式
        int[] dp = new int[target + 1];
        dp[0] = 1;
        // 改变遍历顺序，结果则完全不同，结果的顺序敏感，如12就会重复统计，共为2次
        // 与顺序有关，重复数据不同顺序也是一种：因为针对每个重量，内层nums可以重复出现
        for (int w = 1; w <= target; w++) {
            for (int i = 0; i < nums.length; i++) {
                if (w >= nums[i]) {
                    dp[w] = dp[w] + dp[w - nums[i]];
                }
            }
        }
        return dp[target];
    }

    /**
     * 转为完全背包最小值问题：
     * 容量：bag，物品：数组中整数，价值：一个整数相当于个数，所有都固定为1
     *
     * @param bag
     * @return
     */
    public static int numSquare(int bag) {
        int[] dp = new int[bag + 1];

        for (int i = 1; i <= bag; i++) {
            dp[i] = Integer.MAX_VALUE / 2;
        }
        // 物品个数
        for (int i = 1; i * i <= bag; i++) { // 枚举平方数
            int square = i * i;
            // 重量
            for (int j = square; j <= bag; j++) {
                dp[j] = Math.min(dp[j], dp[j - square] + 1);
            }
        }

        return dp[bag];
    }

    public static int limitedCountObjectBag(int bag, int[] weights, int[] values, int[] counts) {
        int[] dp = new int[bag + 1];
        for (int i = 0; i < weights.length; i++) {
            for (int j = bag; j >= 0; j--) {
                for (int k = 1; k <= counts[i]; k++) {
                    if (j >= k * weights[i]) {
                        dp[j] = Math.max(dp[j], dp[j - k * weights[i]] + k * values[i]);
                    }
                }
            }
        }
        return dp[bag];
    }

    public static int groupBag(List<Map<Integer, Integer>> list, int bag) {
        int[] dp = new int[bag + 1];

        for (int i = 0; i < list.size(); i++) {// 分组数
            // one group: weights, values
            Map<Integer, Integer> group = list.get(i);
            for (Map.Entry<Integer, Integer> entry : group.entrySet()) {// 遍历组内元素
                Integer weight = entry.getKey();
                Integer value = entry.getValue();
                for (int j = bag; j >= weight; j--) {// 遍历重量
                    dp[j] = Math.max(dp[j], dp[j - weight] + value);
                }
            }
        }
        return dp[bag];
    }

    /**
     * 不当做背包问题来思考
     * dp[i][j] = dp[i-1][j - 1] + dp[i-1][j - 2] + dp[i-1][j - 3] + ... + dp[i-1][j
     * - k]
     *
     * @param n
     * @param k
     * @param target
     * @return
     */
    public static int numRollsToTarget(int n, int k, int target) {
        // dp[i][j] i个骰子，j个目标大小
        int[][] dp = new int[n + 1][target + 1];
        dp[0][0] = 1;
        int MOD = (int) (Math.pow(10, 9) + 7);
        for (int i = 1; i <= n; i++) {// 必须正序，因为dp[i][]依赖dp[i-1][]
            for (int j = 1; j <= target; j++) {// 正序或倒序都可以，因为无依赖关系
                for (int x = 1; x <= k; x++) {
                    if (j >= x) {
                        dp[i][j] = (dp[i][j] + dp[i - 1][j - x]) % MOD;
                    }
                }
            }
        }
        return dp[n][target];
    }

    /**
     * transition：当前终点路径数就是上方和左方来的路径数
     *
     * @param m
     * @param n
     * @return
     */
    public static int uniquePath(int m, int n) {
        int[][] dp = new int[m][n];
        // 初始化首行首列
        for (int i = 0; i < m; i++)
            dp[i][0] = 1;
        for (int j = 0; j < n; j++)
            dp[0][j] = 1;
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[m - 1][n - 1];
    }

    /**
     * 递归：从起点走到终点的路径
     *
     * @param m
     * @param n
     * @return
     */
    public static int uniquePathRecursive(int m, int n) {
        return uniquePathTrack(0, 0, m, n);
    }

    public static int uniquePathTrack(int i, int j, int m, int n) {
        if (i >= m || j >= n)
            return 0;
        if (i == m - 1 && j == n - 1) {// 到达边界
            return 1;
        }
        // 向下 + 向右
        return uniquePathTrack(i + 1, j, m, n) + uniquePathTrack(i, j + 1, m, n);
    }

    /**
     * @param nums
     * @return
     */
    public static int uniquePathsWithObstaclesDP(int[][] nums) {
        int m = nums.length, n = nums[0].length;
        int[][] dp = new int[m][n];
        dp[0][0] = 1;// 不能像是无障碍那样，初始化首行首列为1，因为可能有障碍物
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0)
                    continue;
                if (nums[i][j] == 1) {
                    dp[i][j] = 0;
                    continue;
                }
                if (i > 0) {
                    dp[i][j] += dp[i - 1][j];
                }
                if (j > 0) {
                    dp[i][j] += dp[i][j - 1];
                }
            }
        }
        return dp[m - 1][n - 1];
    }

    // if (nums == null || nums.length == 0) return 0;
    // int m = nums.length, n = nums[0].length;
    // int[][] dp = new int[m + 1][n + 1];
    //
    // // 起点
    // dp[1][1] = 1;
    //
    // for (int i = 1; i <= m; i++) {
    // for (int j = 1; j <= n; j++) {
    // if (nums[i - 1][j - 1] == 1) {
    // dp[i][j] = 0; // 障碍物
    // } else if (!(i == 1 && j == 1)) {
    // dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
    // }
    // }
    // }
    // return dp[m][n];

    /**
     * 递归实现：
     * 类似二叉树，每个节点都有下和右两种走法，所以满二叉树时，2*2*2...*2, 所以tc时间 O(2^(m+n))，
     * 另外，因为递归最深就是m+n，所以空间 O(m+n)
     * tc: O(m*n), sc: O(m+n)
     * 如果m=10, n=10则会完全不可用
     * <p>
     * 存在重复计算：如(5,5)算(4,5),(5,4)，而这两个都算了(4,4)，可以加缓存去重复
     *
     * @param nums
     * @return
     */
    public static int uniquePathsWithObstacles(int[][] nums) {
        return uniquePathsWithObstaclesTrack(nums, 0, 0, nums.length, nums[0].length);
    }

    public static int uniquePathsWithObstaclesTrack(int[][] nums, int i, int j, int m, int n) {
        if (i >= m || j >= n)
            return 0;
        if (i == m - 1 && j == n - 1)
            return 1;
        if (nums[i][j] == 1)
            return 0;
        return uniquePathsWithObstaclesTrack(nums, i + 1, j, m, n)
                + uniquePathsWithObstaclesTrack(nums, i, j + 1, m, n);
    }

    /**
     * 拆分为多个数：x = y * (x-y)那么只要遍历完y的情况就行
     * tc: O(n*n), sc: O(n)
     *
     * @param n
     * @return
     */
    public static int integerBreak(int n) {
        // dp[i] 表示将i拆成的最大乘积
        int[] dp = new int[n + 1];
        dp[2] = 1;
        for (int i = 3; i <= n; i++) {
            for (int j = 1; j < i; j++) {
                // 拆成2个数的乘积，和拆成两个数后继续拆分的最大乘积
                dp[i] = Math.max(dp[i], Math.max(j * (i - j), j * dp[i - j]));
            }
        }
        return dp[n];
    }

    /**
     * tc: O(2^(n))过高了
     *
     * @param n
     * @return
     */
    public static int integerBreakBackTracking(int n) {
        return integerBreakTrack(n, n, new ArrayList<Integer>());
    }

    public static int integerBreakTrack(int n, int remain, List<Integer> path) {
        // 满足和条件的点积
        if (remain == 0 && path.size() > 1) {
            return path.stream().reduce(1, (a, b) -> a * b);
        }
        int max = 0;
        for (int i = 1; i <= n; i++) {
            if (remain - i < 0)
                continue;
            remain -= i;
            path.add(i);
            // 所有路径中找最大的
            max = Math.max(max, integerBreakTrack(n, remain, path));
            remain += i;
            path.remove(path.size() - 1);
        }
        return max;
    }

    /**
     * tc: O(n*n*n), sc: O(n*n)
     * <p>
     * (start,end)区间个数有n*n个，即子问题个数，而每个子问题都会遍历end-start+1，所以时间复杂度O(n^3)
     * 递归深度：最深是 O(n)（完全不平衡的情况）。
     * 记忆化存储表 memo：一共存储 O(n²) 个区间结果。
     *
     * @param n
     * @return
     */
    public static int numTrees(int n) {
        Map<String, Integer> memo = new HashMap<>();
        return numTreesRecursive(0, n - 1, memo);
    }

    /**
     * 1,2,3,...,n是有序数组，所以nums[i]作为根节点时，左子树就是1...i-1构成，右子树则是i+1...n构成
     *
     * @param startIndex 数组下标0开始
     * @param endIndex   数组下标0开始
     * @param cache      已记录的数据
     * @return
     */
    public static int numTreesRecursive(int startIndex, int endIndex, Map<String, Integer> cache) {
        // 空树算一种形式
        if (endIndex < startIndex)
            return 1;
        String key = startIndex + "," + endIndex;
        if (cache.containsKey(key))
            return cache.get(key);

        int res = 0;
        for (int i = startIndex; i <= endIndex; i++) {
            int left = numTreesRecursive(startIndex, i - 1, cache);
            int right = numTreesRecursive(i + 1, endIndex, cache);
            res += left * right; // 左右子树组合
        }
        cache.put(key, res);
        return res;
    }

    /**
     * 1-(2 3)当1作为根节点，其余节点在右侧，种数可写成f(0)*f(2)，即左侧0个节点的树个数*右侧2个节点二叉树的种数
     * 1-2-3当2为根节点，两侧分别有一个节点，种数可写成f(1)*f(1)
     * (1 2)-3当3为根节点，其余节点在左侧，种数可写成f(2)*f(1)
     * 那么3个节点构造的种数就是f(3)=f(0)*f(2)+f(1)*f(1)+f(2)*f(1)，f(2)=f(0)*f(1)+f(1)*f(0)
     * 所以，这个公式就是catalan递推（有直接公式计算，但作为算法题按dp实现即可）
     *
     * @param n
     * @return
     */
    public static int numTreesDP(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;// 空树算一种
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            int sum = 0;
            for (int j = 0; j < i; j++) {
                sum += dp[j] * dp[i - j - 1];
            }
            dp[i] = sum;
        }
        return dp[n];
    }

    /**
     * catalan递推公式：
     * 任何括号都能写成(A)B，相当于()是二叉树根，A是左子树，B是右子树，那么和二叉搜索树一样，求和即
     *
     * @param n
     * @return
     */
    public static int numRoundBracketsDP(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            int sum = 0;
            for (int j = 0; j < i; j++) {
                sum += dp[j] * dp[i - j - 1];
            }
            dp[i] = sum;
        }
        return dp[n];
    }

    /**
     * 转为背包问题：
     * 容量：(m,n)
     * 物品:(i,j)数组，每个str元素的0和1的个数
     * 价值：一个物品占1个长度，价值固定为1
     * 求01背包的价值最大值
     * <p>
     * 相当于一个二维01背包问题
     * <p>
     * 时间复杂度：O(L \times m \times n)，其中 L 是字符串数组长度。
     * 空间复杂度：O(m \times n)。
     *
     * @param strs
     * @param m
     * @param n
     * @return
     */
    public static int findMaxForm(String[] strs, int m, int n) {
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i < strs.length; i++) {// 遍历物品
            int zeros = 0;
            int ones = 0;
            for (char c : strs[i].toCharArray()) {
                if (c == '0')
                    zeros++;
                if (c == '1')
                    ones++;
            }

            for (int w1 = m; w1 >= zeros; w1--) {// 遍历两维重量（两个维度资源）
                for (int w2 = n; w2 >= ones; w2--) {
                    dp[w1][w2] = Math.max(dp[w1][w2], dp[w1 - zeros][w2 - ones] + 1);
                }
            }
        }
        return dp[m][n];
    }

    /**
     * 状态转移：
     * dp[i]为true则0<=j<i时, dp[j]=true时, substring(j,i)也能用dict拼凑出来
     * 反过来，只要满足后面的条件，就说明dp[i]可以完成拆分
     *
     * @param str
     * @param dict
     * @return
     */
    public static boolean wordBreak(String str, List<String> dict) {
        int n = str.length();
        // dp[i] 表示第i个结尾的子字符串，在dict中是否匹配的结果
        boolean[] dp = new boolean[n + 1];
        // 设置一个特定初始化值
        dp[0] = true;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && dict.contains(str.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[n];
    }

    /**
     * tc: O(n), sc: O(n)
     *
     * @param nums
     * @return
     */
    public static int rob(int[] nums) {
        if (null == nums || nums.length <= 0)
            return 0;
        int n = nums.length;
        int[] dp = new int[n + 1];
        dp[1] = nums[0];
        for (int i = 2; i <= n; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i - 1]);
        }
        return dp[n];
    }

    /**
     * 优化了空间复杂度
     * tc: O(n), sc: O(1)
     *
     * @param nums
     * @return
     */
    public static int rob2(int[] nums) {
        if (nums == null || nums.length == 0)
            return 0;
        int prev1 = 0, prev2 = 0;
        for (int num : nums) {
            int temp = prev1;
            prev1 = Math.max(prev1, prev2 + num);
            prev2 = temp;
        }
        return prev1;
    }

    /**
     * 复杂度比算两次高一点（不推荐:因为可读性不好）
     *
     * @param nums
     * @return
     */
    public static int robCircleHouse(int[] nums) {
        if (null == nums || nums.length < 1)
            return 0;
        int n = nums.length;
        // dp[][0]不选中第一个，dp[][1]选中第一个
        int[][] dp = new int[n + 1][2];
        dp[1][1] = nums[0];
        for (int i = 2; i <= n; i++) {
            // 且不选中当前，和选中当前
            dp[i][0] = Math.max(dp[i - 1][0], dp[i - 2][0] + nums[i - 1]);
            // 最后一个元素需要特殊处理
            if (i == n) {
                // 且不选中当前
                dp[i][1] = dp[i - 1][1];
            } else {
                // 且不选中当前，和选中当前
                dp[i][1] = Math.max(dp[i - 1][1], dp[i - 2][1] + nums[i - 1]);
            }
        }
        return Math.max(dp[n][0], dp[n][1]);
    }

    public static int robCircleHouse2(int[] nums) {
        if (null == nums || nums.length <= 0)
            return 0;
        // 分两种情况考虑
        return Math.max(robCommon(nums, 0, nums.length - 2), robCommon(nums, 1, nums.length - 1));
    }

    public static int robCommon(int[] nums, int start, int end) {
        if (null == nums || nums.length <= 0)
            return 0;
        int n = end - start + 1;
        // dp[i] 表示前i个偷得最大金额
        int[] dp = new int[n + 1];
        dp[1] = nums[start];
        for (int i = 2; i <= n; i++) {
            // 偷到i-1最大金额，偷到i-2最大金额+下一个间隔的房间金额
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[start + i - 1]);
        }
        return dp[n];
    }

    /**
     * dp(root) = dp(left), dp(root.left) , dp(right), dp(root.right)中最大值
     *
     * @param root
     * @return
     */
    public static int robTree(TreeNode root) {
        int[] res = robTreeRecursive(root);
        return Math.max(res[0], res[1]);
    }

    /**
     * @param root
     * @return [0]: 偷当前节点的最大偷取金额，[1]: 不偷当前节点最大偷取金额
     */
    public static int[] robTreeRecursive(TreeNode root) {
        if (root == null)
            return new int[2];
        int[] left = robTreeRecursive(root.left);
        int[] right = robTreeRecursive(root.right);

        int[] res = new int[2];
        res[0] = root.val + left[1] + right[1]; // 偷当前节点
        res[1] = Math.max(left[0], left[1]) + Math.max(right[0], right[1]); // 不偷当前节点
        return res;
    }

    /**
     * 每个节点只会计算一次
     * tc: O(n)
     *
     * @param root
     * @return
     */
    public static int robMemoRecursive2(TreeNode root) {
        Map<TreeNode, Integer> memo = new HashMap<>();
        return robMemo(root, memo);
    }

    /**
     * @param root
     * @return 返回最大值（包含偷当前根节点和不偷当前根节点两种情况）
     */
    public static int robMemo(TreeNode root, Map<TreeNode, Integer> cache) {
        if (root == null)
            return 0;
        if (cache.containsKey(root))
            return cache.get(root);
        int valWithRoot = root.val
                + (root.left != null ? robMemo(root.left.left, cache) + robMemo(root.left.right, cache) : 0)
                + (root.right != null ? robMemo(root.right.left, cache) + robMemo(root.right.right, cache) : 0);
        int valWithoutRoot = robMemo(root.left, cache) + robMemo(root.right, cache);

        int res = Math.max(valWithRoot, valWithoutRoot);
        cache.put(root, res);
        return res;
    }

    /**
     * 这一种解法，是第一反应能想到的，但是有个问题，就是存在节点被重复计算的情况，耗时较长
     * tc: O(2^n)
     *
     * @param root
     * @return
     */
    public static int robRecursive3(TreeNode root) {
        return robRecursiveTrack3(root);
    }

    public static int robRecursiveTrack3(TreeNode root) {
        if (null == root)
            return 0;
        boolean existLeft = root.left != null;
        boolean existRight = root.right != null;
        int valWithRoot = root.val
                + (existLeft ? robRecursiveTrack3(root.left.left) + robRecursiveTrack3(root.left.right) : 0)
                + (existRight ? robRecursiveTrack3(root.right.left) + robRecursiveTrack3(root.right.right) : 0);
        int valWithoutRoot = robRecursiveTrack3(root.left) + robRecursiveTrack3(root.right);
        return Math.max(valWithRoot, valWithoutRoot);
    }

    static class Bag {
        private int m, n;

        public Bag(int m, int n) {
            this.m = m;
            this.n = n;
        }
    }

    static class Point {
        private int x, y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o)
                return true;
            if (!(o instanceof Point))
                return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }

    /**
     * tc: o(n)
     *
     * @param prices
     * @return
     */
    public static int maxProfitOnceTransaction(int[] prices) {
        int n = prices.length;
        // dp[i][0]第i天没持股，dp[i][1]第i天持股
        int[][] dp = new int[n + 1][2];

        dp[0][0] = 0;
        dp[0][1] = Integer.MIN_VALUE; // 不可能持股

        for (int i = 1; i <= n; i++) {
            // 第i天未持有：1, 第i-1天未持有，2, 第i-1天持有，但第i天卖掉了
            dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][1] + prices[i - 1]);
            // 第i天持有：1, 第i-1天持有，次日继续持有，2, 第i-1天未持有，但第i天买入(只允许一次买卖，所以这是第一次买入)
            dp[i][1] = Math.max(dp[i - 1][1], -prices[i - 1]);
        }
        return dp[n][0];
    }

    /**
     * 贪心算法：求左边最小，右边最大，差值就是最大利润值
     * tc: O(n), sc: O(1)
     * 这个解法很妙
     *
     * @param prices
     * @return
     */
    public static int maxProfitOnceTransition2(int[] prices) {
        int maxProfit = 0;
        int minPrice = Integer.MAX_VALUE;

        for (int price : prices) {
            minPrice = Math.min(minPrice, price);
            maxProfit = Math.max(maxProfit, price - minPrice);
        }
        return maxProfit;
    }

    /**
     * dp[i][0], dp[i][1]: 第i(1开始)天，未持有，持有的状态
     *
     * @param prices
     * @return
     */
    public static int maxProfitMultipleTransaction(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n + 1][2];

        dp[0][0] = 0;
        dp[0][1] = Integer.MIN_VALUE / 2; // 不可能持股，除2避免加减法溢出

        for (int i = 1; i <= n; i++) {
            // 第i天未持有：1, 第i-1天未持有，2, 第i-1天持有，但第i天卖掉了
            dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][1] + prices[i - 1]);
            // 第i天持有：1, 第i-1天持有，次日继续持有，2, 第i-1天未持有，但第i天买入
            dp[i][1] = Math.max(dp[i - 1][1], dp[i - 1][0] - prices[i - 1]);
        }
        return dp[n][0];
    }

    /**
     * 限制最多完成两次交易
     * dp[i][j][k] 到第i天为止，j=0,1，未持有或持有，k=0,1,2，已完成了0次，1次，2次交易
     * dp[i][0][1]
     * dp[i][0][2]
     * dp[i][1][1]
     * dp[i][1][2]
     *
     * @param prices
     * @return
     */
    public static int maxProfitTwoTransactions(int[] prices) {
        final int MIN = Integer.MIN_VALUE / 2; // 防止溢出
        int n = prices.length;
        // dp[i][0][0], dp[i][0][1], dp[i][1][0], dp[i][1][1]，dp[i][2][0], dp[i][2][1]，
        // 分别是第i天当前不持股，持股，之前还没完成交易，之前已完成1次交易，之前已完成2次交易
        int[][][] dp = new int[n + 1][3][2];
        dp[0][0][0] = 0;
        // 不可能的情况
        dp[0][0][1] = MIN;
        dp[0][1][0] = MIN;
        dp[0][1][1] = MIN;
        dp[0][2][0] = MIN;
        dp[0][2][1] = MIN;
        for (int i = 1; i <= n; i++) {
            dp[i][0][0] = dp[i - 1][0][0];
            dp[i][0][1] = Math.max(dp[i - 1][0][1], dp[i - 1][0][0] - prices[i - 1]);

            dp[i][1][0] = Math.max(dp[i - 1][1][0], dp[i - 1][0][1] + prices[i - 1]);
            dp[i][1][1] = Math.max(dp[i - 1][1][1], dp[i - 1][1][0] - prices[i - 1]);

            dp[i][2][0] = Math.max(dp[i - 1][2][0], dp[i - 1][1][1] + prices[i - 1]);
            dp[i][2][1] = MIN;
        }
        // 没有交易完成，则不考虑，只看交易过1或2次的情况
        return Math.max(dp[n][1][0], dp[n][2][0]);
    }

    /**
     * 二维数组实现交易次数限制买卖；可读性不强，忽略
     *
     * @param prices
     * @return
     */
    public static int maxProfitTwoTransactions2(int[] prices) {
        int n = prices.length;
        if (n == 0)
            return 0;

        int[][] dp = new int[n + 1][5];
        final int MIN = Integer.MIN_VALUE / 2;

        // j = 0 → 什么都没做（初始状态）
        // j = 1 → 第一次买入（持股）
        // j = 2 → 第一次卖出（不持股）
        // j = 3 → 第二次买入（持股）
        // j = 4 → 第二次卖出（不持股）
        dp[0][0] = 0;
        dp[0][1] = MIN;
        dp[0][2] = MIN;
        dp[0][3] = MIN;
        dp[0][4] = MIN;

        for (int i = 1; i <= n; i++) {
            int price = prices[i - 1];
            dp[i][0] = 0; // 始终为0
            dp[i][1] = Math.max(dp[i - 1][1], dp[i - 1][0] - price);
            dp[i][2] = Math.max(dp[i - 1][2], dp[i - 1][1] + price);
            dp[i][3] = Math.max(dp[i - 1][3], dp[i - 1][2] - price);
            dp[i][4] = Math.max(dp[i - 1][4], dp[i - 1][3] + price);
        }

        return Math.max(0, Math.max(dp[n][2], dp[n][4]));
    }

    /**
     * 另一种划分方式：但是很难理解，看起来是滚动数组的方式，每次都计算dp各个状态，每次都会叠加起来...
     *
     * @param prices
     * @return
     */
    public static int maxProfitTwoTransactions22(int[] prices) {
        int n = prices.length;
        if (n == 0)
            return 0;
        int[][] dp = new int[3][2]; // [0,1,2 次交易][0未持有,1持有]
        final int MIN = Integer.MIN_VALUE / 2;

        for (int j = 0; j <= 2; j++) {
            dp[j][0] = 0;
            dp[j][1] = MIN;
        }

        for (int price : prices) {
            for (int j = 2; j >= 1; j--) { // 必须倒序
                dp[j][0] = Math.max(dp[j][0], dp[j][1] + price); // 卖出
                dp[j][1] = Math.max(dp[j][1], dp[j - 1][0] - price); // 买入
            }
        }
        return dp[2][0];
    }

    /**
     * 这种方式相当于状态压缩，用4个状态(buy1, sell1, buy2, sell2)代替3维数组
     * tc: O(n), sc: O(1)
     *
     * @param prices
     * @return
     */
    public static int maxProfitTwoTransactions3(int[] prices) {
        if (null == prices || prices.length == 0)
            return 0;
        int firstBuy = Integer.MIN_VALUE;
        int firstSell = 0;
        int secondBuy = Integer.MIN_VALUE;
        int secondSell = 0;
        for (int price : prices) {
            firstBuy = Math.max(firstBuy, -price);
            firstSell = Math.max(firstSell, firstBuy + price);
            secondBuy = Math.max(secondBuy, firstSell - price);
            secondSell = Math.max(secondSell, secondBuy + price);
        }
        // secondSell包含了firstSell，所以只考虑一个，但最终可能卖出为负数
        return Math.max(0, secondSell);
    }

    public static int maxProfitKTransactions(int[] prices, int k) {
        if (prices == null || prices.length == 0)
            return 0;
        int[] buy = new int[k];
        int[] sell = new int[k];
        // 初始化为不可能购买的情况
        Arrays.fill(buy, Integer.MIN_VALUE / 2);

        int max = 0;
        for (int price : prices) {
            // 滚动叠加
            for (int i = 1; i < k; i++) {
                // 转换为2次买卖操作最值问题
                // 前一次买卖操作
                buy[i - 1] = Math.max(buy[i - 1], -price);
                sell[i - 1] = Math.max(sell[i - 1], buy[i - 1] + price);
                // 当前买卖操作
                buy[i] = Math.max(buy[i], sell[i - 1] - price);
                sell[i] = Math.max(sell[i], buy[i] + price);
                max = Math.max(max, sell[i]);
            }
        }
        return max;
    }

    public static int maxProfitKTransactions2(int[] prices, int k) {
        final int MIN = Integer.MIN_VALUE / 2;
        int n = prices.length;
        // dp[i][k][2]: k表示0 1 2 3...k-1，k，表示之前还没完成交易，之前完成了第1, 2, 3, ..., k-1，k 次交易，
        int[][][] dp = new int[n + 1][k + 1][2];
        dp[0][0][0] = 0;
        dp[0][0][1] = MIN;
        for (int i = 1; i < k; i++) {
            dp[0][i][0] = MIN;
            dp[0][i][1] = MIN;
        }

        int max = Integer.MIN_VALUE;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= k; j++) {
                // 1，当前没持股
                if (j == 0) {// 还没完成交易，没持股，永远等于前面的没持股
                    dp[i][j][0] = dp[i - 1][0][0];
                } else {
                    dp[i][j][0] = Math.max(dp[i - 1][j][0], dp[i - 1][j - 1][1] + prices[i - 1]);
                }

                // 2，当前持股
                if (j == k) {// 不可能的情况：完成了k次，还持股
                    dp[i][j][1] = MIN;
                } else {
                    dp[i][j][1] = Math.max(dp[i - 1][j][1], dp[i - 1][j][0] - prices[i - 1]);
                }
                max = Math.max(max, dp[i][j][0]);
            }
        }
        return max;
    }

    /**
     * 分三种情况定义transition
     *
     * @param prices
     * @return
     */
    public static int maxProfitFreezeTransactions(int[] prices) {
        int n = prices.length;
        // dp[i][0/1/2]: 0, 当前非冷冻，无持股，1，当前非冷冻，持股，2，当前冷冻，无持股，(当前冷冻，持股，不可能，所以忽略）
        int MIN = Integer.MIN_VALUE / 2;
        int[][] dp = new int[n + 1][3];
        dp[0][0] = 0;
        dp[0][1] = MIN;
        dp[0][2] = MIN;
        dp[1][0] = 0;
        dp[1][1] = -prices[0];
        dp[1][2] = MIN;
        for (int i = 2; i <= n; i++) {
            // 注意这里，前一个冷冻，无持股，也可以继续无持股
            dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][2]);
            dp[i][1] = Math.max(dp[i - 1][1], dp[i - 1][0] - prices[i - 1]);
            dp[i][2] = dp[i - 1][1] + prices[i - 1];
        }
        return Math.max(dp[n][0], dp[n][2]);
    }

    public static int maxProfitTransactionsWithFee(int[] prices, int fee) {
        int n = prices.length;
        int[][] dp = new int[n + 1][2];

        dp[0][0] = 0;
        dp[0][1] = Integer.MIN_VALUE / 2; // 防止减法溢出

        for (int i = 1; i <= n; i++) {
            // 分情况状态迁移方程
            // 第i天未持有：1, 第i-1天未持有，2, 第i-1天持有，但第i天卖掉了（卖出时扣手续费）
            dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][1] + prices[i - 1] - fee);
            // 第i天持有：1, 第i-1天持有，次日继续持有，2, 第i-1天未持有，但第i天买入
            dp[i][1] = Math.max(dp[i - 1][1], dp[i - 1][0] - prices[i - 1]);
        }
        // 只返回交易完（都套现）的情况
        return dp[n][0];
    }

}