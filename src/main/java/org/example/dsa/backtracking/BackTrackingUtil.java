package org.example.dsa.backtracking;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 回溯算法，实际上就是递归，包含如下要素：
 * 1，确认函数返回值和参数（是否将结果作为参数修改）
 * 2，确认终止条件
 * 3，确认递归过程
 * 4，确认是否撤销（回溯，剔除数据，即只存某个分支的数据）
 * <p>
 * 回溯法（Backtracking）本质就是 “在解空间树中遍历所有可能解”，所以时间复杂度就与树高有关。
 * 做组合题、排列题、子集题时，都可以考虑回溯法。
 * <p>
 * 通过树去思考：若干选择的for循环对应广度，单个选择的组合搜索对应递归深度
 */
public class BackTrackingUtil {
    // 组合问题：参数中都有一个comb和res，终止条件都是构成一个comb时

    /**
     * tc: O(logn), sc: O(n)
     *
     * @param n
     * @param k
     * @return
     */
    public static List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(1, n, k, new ArrayList<>(), res);
        return res;
    }

    private static void backtrack(int start, int n, int k, List<Integer> comb, List<List<Integer>> res) {
        if (comb.size() == k) {
            res.add(new ArrayList<>(comb));
            return;
        }
        for (int i = start; i <= n; i++) {
            comb.add(i);                  // 选择 i
            backtrack(i + 1, n, k, comb, res); // i+1 递归去重（当前不再使用）
            comb.remove(comb.size() - 1); // 撤销选择
        }
    }

    /**
     * 求01背包组合子集，内层需要再加一层集合
     *
     * @param n
     * @param k
     * @return
     */
    public static List<List<Integer>> combineSimpleBag(int n, int k) {
        List<List<Integer>>[] dp = new ArrayList[k + 1];
        for (int i = 0; i <= k; i++) dp[i] = new ArrayList<>();
        dp[0].add(new ArrayList<>()); // 选0个元素的空子集

        for (int i = 1; i <= n; i++) {
            for (int w = k; w >= 1; w--) {
                // 遍历之前物品
                for (List<Integer> subset : dp[w - 1]) {
                    List<Integer> newSubset = new ArrayList<>(subset);
                    // 新增物品
                    newSubset.add(i);
                    // 设置当前重量的物品列表
                    dp[w].add(newSubset);
                }
            }
        }
        return dp[k];
    }

    /**
     * 01背包问题
     * 容量：k
     * 物品：1,2,3,...,n，每个物品都重为1
     * 求最大能装满的组合数combination
     * <p>
     * tc: O(n*k), sc: O(k)
     *
     * @param n
     * @param k
     * @return
     */
    public static int simpleBagComb(int n, int k) {
        int[] dp = new int[k + 1];
        dp[0] = 1; // 选0个元素只有1种方法

        for (int i = 1; i <= n; i++) {
            // 倒序更新，防止重复使用同一个元素
            for (int j = k; j >= 1; j--) {
                // 不选dp[j]（因为dp[j]还没更新）+选当前数dp[j-1]（选了相当于固定了，种数就是dp[j-1]）
                dp[j] = dp[j] + dp[j - 1];
            }
        }

        return dp[k];
    }

    /**
     * 无重复元素的数组，求组合数
     *
     * @param n
     * @param k
     * @return
     */
    public static int countCombination(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        countCombinationTrack(1, n, k);
        return res.size();
    }

    public static int countCombinationTrack(int start, int n, int k) {
        if (k == 0) return 1;
        int count = 0;
        for (int i = start; i <= n; i++) {
            count += countCombinationTrack(i + 1, n, k - 1);
        }
        return count;
    }

    public static List<List<Integer>> combinationSum(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> comb = new ArrayList<>();
        combSum(1, n, k, comb, res);
        return res;
    }

    /**
     * 要求的答案是不允许重复选择的组合种数，所以，n=7,k=3，就只有1,2,4一种解法
     * <p>
     * 从1开始遍历时，首个数字，最大不超过Math.floor(sum / (k - comb.size())，因此，可用这个作为剪纸条件
     *
     * @param start
     * @param comb
     * @param res
     */
    public static void combSum(int start, int remain, int k, List<Integer> comb, List<List<Integer>> res) {
        if (remain == 0 && comb.size() == k) {
            res.add(new ArrayList<>(comb));
            return;
        }
        if (remain < 0) return;
        if (comb.size() > k) return;
        for (int i = start; i <= 9; i++) {
            if (i > remain) continue;
            comb.add(i);
            combSum(i + 1, remain - i, k, comb, res);
            comb.remove(comb.size() - 1);
        }
    }

//    public static void combSum(int start, int end, int k, int targetSum, List<Integer> comb, List<List<Integer>> res) {
//        if (comb.size() == k) {
//            if (targetSum != 0) {
//                return;
//            }
//            res.add(new ArrayList<>(comb));
//            return;
//        }
//        for (int i = start; i <= end; i++) {
//            comb.add(i);
//            targetSum = targetSum - i;
//            // 剪纸
//            int nextEnd = comb.size() != k ? (int) Math.floor(targetSum / (k - comb.size())) : targetSum;
//            combSum(i + 1, nextEnd, k, targetSum, comb, res);
//            // 剪纸操作：撤销
//            comb.remove(comb.size() - 1);
//            targetSum = targetSum + i;
//        }
//    }

    public static List<String> letterCombinations(String digits) {
        final Map<Character, String> phoneMap = new HashMap<>();
        phoneMap.put('2', "abc");
        phoneMap.put('3', "def");
        phoneMap.put('4', "ghi");
        phoneMap.put('5', "jkl");
        phoneMap.put('6', "mno");
        phoneMap.put('7', "pqrs");
        phoneMap.put('8', "tuv");
        phoneMap.put('9', "wxyz");

        StringBuilder comb = new StringBuilder();
        List<String> res = new ArrayList<>();
        letterComb(digits, 0, phoneMap, comb, res);
        return res;
    }

    public static void letterComb(String digits, int index, Map<Character, String> phoneMap, StringBuilder comb, List<String> res) {
        if (digits.length() == index) {
            res.add(comb.toString());
            return;
        }
        String letter = phoneMap.get(digits.charAt(index));
        for (char c : letter.toCharArray()) {
            comb.append(c);
            letterComb(digits, index + 1, phoneMap, comb, res);
            comb.deleteCharAt(comb.length() - 1);
        }
    }


    public static List<List<Integer>> combinationSumUnlimitedNum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> comb = new ArrayList<>();

        combinationSumUnlimitedNumBackTracking(candidates, target, comb, res);
        return res;
    }

    /**
     * 重点：涉及对排列去重（startIndex可解决，前提是树节点无重复），得到组合数
     * 和求39的组合数唯一区别在于每次都从i=0开始遍历，保证相同组合数多次出现（就有了不同顺序，即不同排列）
     *
     * @param candidates
     * @param remain
     * @param comb
     * @param res
     */
    private static void combinationSumUnlimitedNumBackTracking(int[] candidates, int remain, List<Integer> comb, List<List<Integer>> res) {
        if (remain == 0) {
            res.add(new ArrayList<>(comb));
            return;
        }
        if (remain < 0) return;
        for (int i = 0; i < candidates.length; i++) {
            // 剪枝
            if (remain < candidates[i]) break;
            comb.add(candidates[i]);
            combinationSumUnlimitedNumBackTracking(candidates, remain - candidates[i], comb, res);
            comb.remove(comb.size() - 1);
        }
    }

    public static List<List<Integer>> combinationSumLimitedNum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> comb = new ArrayList<>();
        Arrays.sort(candidates); // 排序保证相同数值相邻
        combinationSumLimitedNumBackTracking(candidates, 0, target, comb, res);
        return res;
    }

    /**
     * 重点：涉及对排列去重（startIndex可解决，前提是树节点无重复），得到组合数，此时的重复是因为同层重复导致，必须对数组排序才能解决
     * 关键步骤：数组排序 + (startIndex+1表示下一层就不再重复使用当前分支已使用过的数)
     *
     * @param candidates
     * @param remain
     * @param start
     * @param comb
     * @param res
     */
    private static void combinationSumLimitedNumBackTracking(int[] candidates, int start, int remain,
                                                             List<Integer> comb, List<List<Integer>> res) {
        if (remain == 0) {
            res.add(new ArrayList<>(comb));
            return;
        }
        if (remain < 0) return;
        for (int i = start; i < candidates.length; i++) {
            // 同层不重复
            if (i > start && candidates[i] == candidates[i - 1]) continue;
            comb.add(candidates[i]);
            // 深度：直到找到符合target sum才终止
            combinationSumLimitedNumBackTracking(candidates, i + 1, remain - candidates[i], comb, res);
            comb.remove(comb.size() - 1);
        }
    }

    public static List<List<Integer>> permutationSumUnlimitedNum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> comb = new ArrayList<>();

        permutationSumUnlimitedNumBackTracking(candidates, target, comb, res);
        return res;
    }

    private static void permutationSumUnlimitedNumBackTracking(int[] candidates, int target, List<Integer> comb, List<List<Integer>> res) {
        if (target < 0) return;
        if (target == 0) {
            res.add(new ArrayList<>(comb));
        }
        // 广度
        for (int c : candidates) {
            comb.add(c);
            target -= c;
            // 深度：直到找到符合target sum才终止
            permutationSumUnlimitedNumBackTracking(candidates, target, comb, res);
            target += c;
            comb.remove(comb.size() - 1);
        }
    }

    public static List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        List<String> comb = new ArrayList<>();
        partitionBackTracking(s, 0, comb, res);
        return res;
    }

    /**
     * @param s
     * @param start
     * @param path
     * @param res
     */
    private static void partitionBackTracking(String s, int start, List<String> path, List<List<String>> res) {
        if (start >= s.length()) {
            res.add(new ArrayList<>(path));
            return;
        }
        // 遍历每种划分位置
        for (int end = start; end < s.length(); end++) {
            if (isPalindrome(s, start, end)) {
                path.add(s.substring(start, end + 1));
                partitionBackTracking(s, end + 1, path, res);
                path.remove(path.size() - 1);
            }
        }
    }

    private static boolean isPalindrome(String s, int start, int end) {
        while (start <= end) {
            if (s.charAt(start) != s.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }

    public static List<String> restoreIPAddress(String s) {
        List<String> res = new ArrayList<>();
        List<String> path = new ArrayList<>();
        restoreIPAddressBackTracking(s, 0, path, res);
        return res;
    }

    private static void restoreIPAddressBackTracking(String s, int start, List<String> path, List<String> res) {
        if (path.size() == 4 && start == s.length()) {
            res.add(path.stream().collect(Collectors.joining(".")));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            String seg = s.substring(start, end + 1);
            if ((seg.startsWith("0") && s.length() > 1) || Long.valueOf(seg) > 255) {
                continue;
            }
            path.add(seg);
            restoreIPAddressBackTracking(s, end + 1, path, res);
            path.remove(path.size() - 1);
        }
    }

    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        subsetsBackTracking(nums, 0, new ArrayList<>(), res);
        return res;
    }

    private static void subsetsBackTracking(int[] nums, int start, List<Integer> path, List<List<Integer>> res) {
        res.add(new ArrayList<>(path));// 将每一步都记录下来即结果

        for (int i = start; i < nums.length; i++) {// for里面start判断本身就是终止条件了
            path.add(nums[i]);
            subsetsBackTracking(nums, i + 1, path, res);
            path.remove(path.size() - 1);
        }
    }

    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        subsetsWithDupBackTracking(nums, 0, new ArrayList<>(), res);
        return res;
    }

    private static void subsetsWithDupBackTracking(int[] nums, int start, ArrayList<Integer> comb, List<List<Integer>> res) {
        res.add(new ArrayList<>(comb));
        for (int i = start; i < nums.length; i++) {
            // 同层去重
            if (i > start && nums[i] == nums[i - 1]) continue;
            comb.add(nums[i]);
            subsetsWithDupBackTracking(nums, i + 1, comb, res);
            comb.remove(comb.size() - 1);
        }
    }

    public static List<List<Integer>> findSubsequences(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> comb = new ArrayList<>();
        findSubsequencesBackTracking(nums, 0, comb, res);
        return res;
    }

    /**
     * 因为nums必须保持原有顺序，所以不能通过排序，来对同层进行去重，可以用set去重复
     *
     * @param nums
     * @param start
     * @param path
     * @param res
     */
    private static void findSubsequencesBackTracking(int[] nums, int start, List<Integer> path, List<List<Integer>> res) {
        if (path.size() >= 2) {
            res.add(new ArrayList<>(path));
        }
        Set<Integer> usedSet = new HashSet<>();
        for (int i = start; i < nums.length; i++) {
            // 剪枝：非递增序列
            if (!path.isEmpty() && nums[i] < path.get(path.size() - 1)) {
                continue;
            }
            // 同层去重
            if (usedSet.contains(nums[i])) {
                continue;
            }
            path.add(nums[i]);
            usedSet.add(nums[i]);
            findSubsequencesBackTracking(nums, i + 1, path, res);
            path.remove(path.size() - 1);
        }
    }

    // if (start >= nums.length) return;
//    // 记录同层使用过的元素，只要同层不重复使用，就不出现重复的组合数
//    Set<Integer> usedSet = new HashSet<>();
//        for (int i = start; i < nums.length; i++) {
//        // 去重复
//        if (usedSet.contains(nums[i])) continue;
//        // 组合的条件：递增
//        if (comb.isEmpty() || (nums[i] >= comb.get(comb.size() - 1))) {
//            comb.add(nums[i]);
//            usedSet.add(nums[i]);
//        } else {
//            continue;
//        }
//        // 组合的条件：至少2个元素
//        if (comb.size() > 1) res.add(new ArrayList<>(comb));
//        findSubsequencesBackTracking(nums, i + 1, comb, res);
//        // 回溯
//        comb.remove(comb.size() - 1);
//    }
    public static List<List<Integer>> permute1(int[] nums) {
        List<Integer> n = new ArrayList<>(nums.length);
        for (int i : nums) n.add(i);
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> comb = new ArrayList<>();
        permuteBackTracking1(n, comb, res);
        return res;
    }

    /**
     * 通过逐步缩小nums范围来实现，如1,2,3
     * 遍历到1时，接下来就递归2,3，接着2之后就只有3（保证使用过的数据被剔除），以及3之后只有2，得到1-2-3, 1-3-2
     * 因为remove时间复杂度是O(n)，所以单层时间复杂度是O(n^2)，深度则是O(n!)
     * <p>
     * tc: O(n^2*n!), sc: O(n)
     *
     * @param nums
     * @param path
     * @param res
     */
    private static void permuteBackTracking1(List<Integer> nums, List<Integer> path, List<List<Integer>> res) {
        if (nums.isEmpty()) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.size(); i++) {
            int n = nums.get(i);
            path.add(n);
            List<Integer> nextNums = new ArrayList<>(nums);
            nextNums.remove(i);
            permuteBackTracking1(nextNums, path, res);
            path.remove(path.size() - 1);
        }
    }

    public static List<List<Integer>> permute2(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> comb = new ArrayList<>();
        // 存下标
        boolean[] usedVertical = new boolean[nums.length];
        permuteBackTracking2(nums, usedVertical, comb, res);
        return res;
    }

    /**
     * 节点无重复数的排列数，只要保证每层不适用纵深分支上使用过的数（因为每次循环所有选择项）
     * <p>
     * 相当于同层遍历所有数字，但是每一层都通过used过滤掉纵深分支上使用过的数字
     * <p>
     * tc: O(n*n!), sc: O(n)
     *
     * @param nums
     * @param comb
     * @param res
     */
    private static void permuteBackTracking2(int[] nums, boolean[] usedInPath, List<Integer> comb, List<List<Integer>> res) {
        if (comb.size() == nums.length) {
            res.add(new ArrayList<>(comb));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            // 纵深维度上是否使用过数字
            if (usedInPath[i]) continue;
            comb.add(nums[i]);
            usedInPath[i] = true;
            permuteBackTracking2(nums, usedInPath, comb, res);
            // 回溯
            comb.remove(comb.size() - 1);
            usedInPath[i] = false;
        }
    }

    public static List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> comb = new ArrayList<>();
        boolean[] usedVertical = new boolean[nums.length];
        permuteUniqueBackTracking(nums, usedVertical, comb, res);
        return res;
    }

    /**
     * 存在节点重复数的排列数，主要保证同层不重复，另外，每层不适用纵深分支上使用过的数（因为每次循环所有选择项）
     *
     * @param nums
     * @param usedInPath
     * @param comb
     * @param res
     */
    private static void permuteUniqueBackTracking(int[] nums, boolean[] usedInPath, List<Integer> comb, List<List<Integer>> res) {
        if (comb.size() == nums.length) {
            res.add(new ArrayList<>(comb));
            return;
        }
        // 因为start必须从0开始，所以只能用set做同层去重
        Set<Integer> usedHorizontal = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            // 防止同层重复
            if (usedHorizontal.contains(nums[i])) continue;
            // 纵深去重：path去重
            if (usedInPath[i]) continue;
            comb.add(nums[i]);
            usedInPath[i] = true;
            usedHorizontal.add(nums[i]);
            permuteUniqueBackTracking(nums, usedInPath, comb, res);
            // 回溯
            usedInPath[i] = false;
            comb.remove(comb.size() - 1);
        }
    }

    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char[][] path = new char[n][n];
        for (char[] c : path) Arrays.fill(c, '.');
        solveNQueensBackTracking(n, 0, path, res);
        return res;
    }

    private static void solveNQueensBackTracking(int n, int row, char[][] path, List<List<String>> res) {
        if (row == n) {
            List<String> list = new ArrayList<>();
            for (char[] c : path) {
                list.add(String.valueOf(c));
            }
            res.add(list);
            return;
        }
        for (int col = 0; col < n; col++) {
            if (isValid(row, col, n, path)) {
                path[row][col] = 'Q';
                solveNQueensBackTracking(n, row + 1, path, res);
                path[row][col] = '.';
            }
        }
    }

    private static boolean isValid(int row, int col, int n, char[][] path) {
        // 检查列
        for (int i = 0; i < row; i++) {
            if (path[i][col] == 'Q') {
                return false;
            }
        }
        // 检查左斜线上方
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (path[i][j] == 'Q') return false;
        }
        // 检查右斜线上方
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (path[i][j] == 'Q') return false;
        }
        return true;
    }

    public static void solveSudoku(char[][] board) {
        // board就是combination
        solveSudokuBackTracking(board);
    }

    private static boolean solveSudokuBackTracking(char[][] board) {
        // 每次都从行列首遍历，可以优化为遍历单行的各个列，到了行尾就换行
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row][col] != '.') continue;
                for (char c = '1'; c <= '9'; c++) {// 遍历可选择的数字
                    if (isValidSudoku(row, col, c, board)) {// 剪纸：过滤掉不符合规则的数字
                        board[row][col] = c;
                        if (solveSudokuBackTracking(board)) {
                            return true;
                        }
                        board[row][col] = '.';
                    }
                }
                return false;
            }
        }
        return true;
    }

    private static boolean isValidSudoku(int row, int col, char c, char[][] board) {
        for (int i = 0; i < 9; i++) if (board[i][col] == c) return false;// 同列是否重复
        for (int i = 0; i < 9; i++) if (board[row][i] == c) return false;// 同行是否重复

        // 同矩阵是否重复
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (board[i][j] == c) return false;
            }
        }
        return true;
    }
}