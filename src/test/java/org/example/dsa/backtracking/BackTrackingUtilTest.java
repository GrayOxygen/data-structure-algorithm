package org.example.dsa.backtracking;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;

class BackTrackingUtilTest {
    /**
     * 77. 组合
     * 给定两个整数 n 和 k，返回范围 [1, n] 中所有可能的 k 个数的组合。
     * 你可以按 任何顺序 返回答案。
     * <p>
     * 示例 1：
     * 输入：n = 4, k = 2
     * 输出：
     * [
     * [2,4}
     * [3,4}
     * [2,3}
     * [1,2}
     * [1,3}
     * [1,4}
     * ]
     * <p>
     * 示例 2：
     * 输入：n = 1, k = 1
     * 输出：[[1]]
     */
    @Test
    void combine() {
//        List<List<Integer>> result = BackTrackingUtil.combineSimpleBag(4, 2);
        List<List<Integer>> result = BackTrackingUtil.combine(4, 2);
        // 构造期望值
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(2, 4),
                Arrays.asList(3, 4),
                Arrays.asList(2, 3),
                Arrays.asList(1, 2),
                Arrays.asList(1, 3),
                Arrays.asList(1, 4)
        );

        // 转 Set 方便比较（忽略顺序）
        Set<Set<Integer>> resultSet = new HashSet<>();
        for (List<Integer> list : result) {
            resultSet.add(new HashSet<>(list));
        }

        Set<Set<Integer>> expectedSet = new HashSet<>();
        for (List<Integer> list : expected) {
            expectedSet.add(new HashSet<>(list));
        }

        Assertions.assertEquals(expectedSet, resultSet);
    }


    /**
     * 39. 组合总和
     * 给你一个 无重复元素 的整数数组 candidates 和一个目标整数 target ，找出 candidates 中可以使数字和为目标数target的所有不同组合，
     * 并以列表形式返回。你可以按 任意顺序 返回这些组合。
     * candidates 中的 同一个 数字可以 【无限制重复被选取】 。如果至少一个数字的被选数量不同，则两种组合是不同的。
     * 对于给定的输入，保证和为 target 的不同组合数少于 150 个。
     * <p>
     * 示例 1：
     * 输入：candidates = [2,3,6,7} target = 7
     * 输出：[[2,2,3}[7]]
     * 解释：
     * 2 和 3 可以形成一组候选，2 + 2 + 3 = 7 。注意 2 可以使用多次。
     * 7 也是一个候选， 7 = 7 。
     * 仅有这两种组合。
     * <p>
     * 示例 2：
     * 输入: candidates = [2,3,5} target = 8
     * 输出: [[2,2,2,2}[2,3,3}[3,5]]
     * <p>
     * 示例 3：
     * 输入: candidates = [2} target = 1
     * 输出: []
     */
    @Test
    void combinationSumUnlimitedNum() {
        List<List<Integer>> result = BackTrackingUtil.combinationSumUnlimitedNum(new int[]{2, 3, 6, 7}, 7);
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(2, 2, 3),
                Collections.singletonList(7)
        );

        Set<Set<Integer>> resultSet = new HashSet<>();
        Set<Set<Integer>> expectedSet = new HashSet<>();

        for (List<Integer> item : result) {
            resultSet.add(new HashSet<>(item));
        }

        for (List<Integer> item : expected) {
            expectedSet.add(new HashSet<>(item));
        }
        Assertions.assertEquals(expectedSet, resultSet);
    }

    /**
     * 40. 组合总和 II
     * 给定一个候选人编号的集合 candidates 和一个目标数 target ，找出 candidates 中所有可以使数字和为 target 的组合。
     * candidates 中的每个数字在每个组合中只能使用 一次 。
     * 注意：解集不能包含重复的组合。
     * <p>
     * 示例 1:
     * 输入: candidates = [10,1,2,7,6,1,5} target = 8,
     * 输出:
     * [
     * [1,1,6}
     * [1,2,5}
     * [1,7}
     * [2,6]
     * ]
     * <p>
     * 示例 2:
     * 输入: candidates = [2,5,2,1,2} target = 5,
     * 输出:
     * [
     * [1,2,2}
     * [5]
     * ]
     */
    @Test
    void combinationSumLimitedNum() {
        List<List<Integer>> result = BackTrackingUtil.combinationSumLimitedNum(new int[]{2, 5, 2, 1, 2}, 5);
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(1, 2, 2),
                Collections.singletonList(5)
        );

        Set<List<Integer>> resultSet = new HashSet<>();
        Set<List<Integer>> expectedSet = new HashSet<>();

        for (List<Integer> item : result) {
            List<Integer> sorted = new ArrayList<>(item);
            Collections.sort(sorted);
            resultSet.add(new ArrayList<>(sorted));
        }

        for (List<Integer> item : expected) {
            List<Integer> sorted = new ArrayList<>(item);
            Collections.sort(sorted);
            expectedSet.add(new ArrayList<>(sorted));
        }
        Assertions.assertEquals(expectedSet, resultSet);
    }

    /**
     * 216. 组合总和 III
     * 找出所有相加之和为 n 的 k 个数的组合，且满足下列条件：
     * 只使用数字1到9
     * 每个数字 最多使用一次
     * 返回 所有可能的有效组合的列表 。该列表不能包含相同的组合两次，组合可以以任何顺序返回。
     * <p>
     * 示例 1:
     * 输入: k = 3, n = 7
     * 输出: [[1,2,4]]
     * 解释:
     * 1 + 2 + 4 = 7
     * 没有其他符合的组合了。
     * <p>
     * 示例 2:
     * 输入: k = 3, n = 9
     * 输出: [[1,2,6} [1,3,5} [2,3,4]]
     * 解释:
     * 1 + 2 + 6 = 9
     * 1 + 3 + 5 = 9
     * 2 + 3 + 4 = 9
     * 没有其他符合的组合了。
     * <p>
     * 示例 3:
     * 输入: k = 4, n = 1
     * 输出: []
     * 解释: 不存在有效的组合。
     * 在[1,9]范围内使用4个不同的数字，我们可以得到的最小和是1+2+3+4 = 10，因为10 > 1，没有有效的组合。
     */
    @Test
    void combinationSum() {
        List<List<Integer>> result = BackTrackingUtil.combinationSum(7, 3);
        // 构造期望值
        List<List<Integer>> expected = Collections.singletonList(
                Arrays.asList(1, 2, 4)
        );
        Set<Set<Integer>> set = new HashSet<>();
        for (List<Integer> r : result) {
            set.add(new HashSet<>(r));
        }
        Set<Set<Integer>> expectedSet = new HashSet<>();
        for (List<Integer> list : expected) {
            expectedSet.add(new HashSet<>(list));
        }
        Assertions.assertEquals(expectedSet, set);
    }

    /**
     * 自己出题，从1 2 3 ... n 中找k个数，求一共有多少组合的种类
     * 实际上就是01背包问题
     */
    @Test
    void combinationCountOptimized() {
        Assertions.assertEquals(6, BackTrackingUtil.simpleBagComb(4, 2));
        Assertions.assertEquals(10, BackTrackingUtil.simpleBagComb(5, 3));
        Assertions.assertEquals(6, BackTrackingUtil.countCombination(4, 2));
        Assertions.assertEquals(10, BackTrackingUtil.countCombination(5, 3));
    }

    /**
     * 自己出题：参考39. 组合总和，数可无限次使用，但是求目标和的【排列数】
     */
    @Test
    void permutationSumUnlimitedNum() {
        List<List<Integer>> result = BackTrackingUtil.combinationSumUnlimitedNum(new int[]{2, 3, 6, 7}, 7);
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(2, 2, 3),
                Arrays.asList(3, 2, 2),
                Arrays.asList(2, 3, 2),
                Collections.singletonList(7)
        );

        Set<Set<Integer>> resultSet = new HashSet<>();
        Set<Set<Integer>> expectedSet = new HashSet<>();

        for (List<Integer> item : result) {
            resultSet.add(new HashSet<>(item));
        }

        for (List<Integer> item : expected) {
            expectedSet.add(new HashSet<>(item));
        }
        Assertions.assertEquals(expectedSet, resultSet);
    }

    /**
     * 17. 电话号码的字母组合（关键看如何理解递归的纵深关系）
     * 给定一个仅包含数字 2-9 的字符串，返回所有它能表示的字母组合。答案可以按 任意顺序 返回。
     * 给出数字到字母的映射如下（与电话按键相同）。注意 1 不对应任何字母。
     * <p>
     * 示例 1：
     * 输入：digits = "23"
     * 输出：["ad","ae","af","bd","be","bf","cd","ce","cf"]
     * <p>
     * 示例 2：
     * 输入：digits = ""
     * 输出：[]
     * <p>
     * 示例 3：
     * 输入：digits = "2"
     * 输出：["a","b","c"]
     * <p>
     * 电话数字和字母对应表：
     * 0：，1：，2: abc，3：def
     * 4：ghi，5：jkl，6：mno
     * 7：pqrs，8：tuv，9：wxyz
     */
    @Test
    void letterCombinations() {
        List<String> result = BackTrackingUtil.letterCombinations("23");
        List<String> expected = Arrays.asList(
                "ad", "ae", "af",
                "bd", "be", "bf",
                "cd", "ce", "cf"
        );
        Assertions.assertEquals(new HashSet<>(expected), new HashSet<>(result));
    }

    /**
     * 131. 分割回文串
     * 给你一个字符串 s，请你将 s 分割成一些 子串，使每个子串都是 回文串 。返回 s 所有可能的分割方案。
     * <p>
     * 示例 1：
     * 输入：s = "aab"
     * 输出：[["a","a","b"}["aa","b"]]
     * <p>
     * 示例 2：
     * 输入：s = "a"
     * 输出：[["a"]]
     * <p>
     * 思考：递归的结构是什么？是不是每层缩小范围，循环不同划分长度的子字符串？
     */
    @Test
    void partition() {
        List<List<String>> result = BackTrackingUtil.partition("aab");

        Set<Set<String>> resultSet = new HashSet<>();
        for (List<String> r : result) {
            resultSet.add(new HashSet<>(r));
        }

        List<List<String>> expected = Arrays.asList(
                Arrays.asList("a", "a", "b"),
                Arrays.asList("aa", "b")
        );

        Set<Set<String>> expectedSet = new HashSet<>();
        for (List<String> r : expected) {
            expectedSet.add(new HashSet<>(r));
        }
        Assertions.assertEquals(resultSet, expectedSet);
    }

    /**
     * 93. 复原 IP 地址
     * 有效 IP 地址 正好由四个整数（每个整数位于 0 到 255 之间组成，且不能含有前导 0），整数之间用 '.' 分隔。
     * 例如："0.1.2.201" 和 "192.168.1.1" 是 有效 IP 地址，但是 "0.011.255.245"、"192.168.1.312" 和 "192.168@1.1" 无效。
     * 给定一个只包含数字的字符串 s ，用以表示一个 IP 地址，返回所有可能的有效 IP 地址，这些地址可以通过在 s 中插入 '.' 来形成。
     * 你 不能 重新排序或删除 s 中的任何数字。你可以按 任何 顺序返回答案。
     * <p>
     * 示例 1：
     * 输入：s = "25525511135"
     * 输出：["255.255.11.135","255.255.111.35"]
     * <p>
     * 示例 2：
     * 输入：s = "0000"
     * 输出：["0.0.0.0"]
     * <p>
     * 示例 3：
     * 输入：s = "101023"
     * 输出：["1.0.10.23","1.0.102.3","10.1.0.23","10.10.2.3","101.0.2.3"]
     */
    @Test
    void restoreIPAddress() {
        List<String> result = BackTrackingUtil.restoreIPAddress("25525511135");

        List<String> expected = Arrays.asList("255.255.11.135", "255.255.111.35");
        Collections.sort(result);
        Collections.sort(expected);
        Assertions.assertEquals(result, expected);
    }

    /**
     * 78. 子集
     * 给你一个整数数组 nums ，【数组中的元素 互不相同】 。返回该数组所有可能的子集（幂集）。
     * 解集 不能 包含重复的子集。你可以按 任意顺序 返回解集。
     * <p>
     * 示例 1：
     * 输入：nums = [1,2,3]
     * 输出：[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
     * <p>
     * 示例 2：
     * 输入：nums = [0]
     * 输出：[[],[0]]
     */
    @Test
    void subsets() {
        int[] nums = {1, 2, 3};
        List<List<Integer>> result = BackTrackingUtil.subsets(nums);

        // 期望输出
        List<List<Integer>> expected = Arrays.asList(
                Collections.emptyList(),
                Collections.singletonList(1),
                Collections.singletonList(2),
                Arrays.asList(1, 2),
                Collections.singletonList(3),
                Arrays.asList(1, 3),
                Arrays.asList(2, 3),
                Arrays.asList(1, 2, 3)
        );

        // 为了比较方便，把每个子集排序，再对整个结果排序
        Comparator<List<Integer>> listComparator = (a, b) -> {
            int n = Math.min(a.size(), b.size());
            for (int i = 0; i < n; i++) {
                if (!a.get(i).equals(b.get(i))) {
                    return a.get(i) - b.get(i);
                }
            }
            return a.size() - b.size();
        };

        result.sort(listComparator);
        expected.sort(listComparator);

        Assertions.assertEquals(expected, result);
    }

    /**
     * 90. 子集 II
     * 给你一个整数数组 nums ，【其中可能包含重复元素】，请你返回该数组所有可能的 子集（幂集）。
     * 解集 不能 包含重复的子集。返回的解集中，子集可以按 任意顺序 排列。
     * <p>
     * 示例 1：
     * 输入：nums = [1,2,2]
     * 输出：[[][1][1,2][1,2,2][2][2,2]]
     * <p>
     * 示例 2：
     * 输入：nums = [0]
     * 输出：[[][0]]
     */
    @Test
    void subsetsWithDup() {
        int[] nums = {1, 2, 2};
        List<List<Integer>> result = BackTrackingUtil.subsetsWithDup(nums);

        List<List<Integer>> expected = Arrays.asList(
                Collections.emptyList(),
                Collections.singletonList(1),
                Arrays.asList(1, 2),
                Arrays.asList(1, 2, 2),
                Collections.singletonList(2),
                Arrays.asList(2, 2)
        );

        // 为了比较方便，把每个子集排序，再对整个结果排序
        Comparator<List<Integer>> listComparator = (a, b) -> {
            int n = Math.min(a.size(), b.size());
            for (int i = 0; i < n; i++) {
                if (!a.get(i).equals(b.get(i))) {
                    return a.get(i) - b.get(i);
                }
            }
            return a.size() - b.size();
        };

        result.sort(listComparator);
        expected.sort(listComparator);

        Assertions.assertEquals(expected, result);
    }

    /**
     * 491. 非递减子序列(注意：返回的是原数组升序，不要再进行排序)
     * 给你一个整数数组 nums ，找出并返回所有该数组中不同的递增子序列，递增子序列中 至少有两个元素 。你可以按 任意顺序 返回答案。
     * 数组中可能含有重复元素，如出现两个整数相等，也可以视作递增序列的一种特殊情况。
     * <p>
     * 示例 1：
     * 输入：nums = [4,6,7,7]
     * 输出：[[4,6][4,6,7][4,6,7,7][4,7][4,7,7][6,7][6,7,7][7,7]]
     * <p>
     * 示例 2：
     * 输入：nums = [4,4,3,2,1]
     * 输出：[[4,4]]
     */
    @Test
    void findSubsequences() {
        int[] nums = {4, 6, 7, 7};
        List<List<Integer>> result = BackTrackingUtil.findSubsequences(nums);

        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(4, 6),
                Arrays.asList(4, 6, 7),
                Arrays.asList(4, 6, 7, 7),
                Arrays.asList(4, 7),
                Arrays.asList(4, 7, 7),
                Arrays.asList(6, 7),
                Arrays.asList(6, 7, 7),
                Arrays.asList(7, 7)
        );

        // 为了比较方便，把每个子集排序，再对整个结果排序
        Comparator<List<Integer>> listComparator = (a, b) -> {
            int n = Math.min(a.size(), b.size());
            for (int i = 0; i < n; i++) {
                if (!a.get(i).equals(b.get(i))) {
                    return a.get(i) - b.get(i);
                }
            }
            return a.size() - b.size();
        };

        result.sort(listComparator);
        expected.sort(listComparator);

        Assertions.assertEquals(expected, result);
    }

    /**
     * 46. 全排列(意味着递归path数字做去重)
     * 给定一个不含重复数字的数组 nums ，返回其 所有可能的全排列 。你可以 按任意顺序 返回答案。
     * <p>
     * 示例 1：
     * 输入：nums = [1,2,3]
     * 输出：[[1,2,3}[1,3,2}[2,1,3}[2,3,1}[3,1,2}[3,2,1]]
     * <p>
     * 示例 2：
     * 输入：nums = [0,1]
     * 输出：[[0,1}[1,0]]
     * <p>
     * 示例 3：
     * 输入：nums = [1]
     * 输出：[[1]]
     */
    @Test
    void permute() {
//        List<List<Integer>> result = BackTrackingUtil.permute1(new int[]{1, 2, 3});
        List<List<Integer>> result = BackTrackingUtil.permute2(new int[]{1, 2, 3});
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(1, 3, 2),
                Arrays.asList(2, 1, 3),
                Arrays.asList(2, 3, 1),
                Arrays.asList(3, 1, 2),
                Arrays.asList(3, 2, 1)
        );

        Comparator<List<Integer>> comparator = (a, b) -> {
            int len = Math.min(a.size(), b.size());
            for (int i = 0; i < len; i++) {
                if (a.get(i) != b.get(i)) {
                    return a.get(i) - b.get(i);
                }
            }
            return a.size() - b.size();
        };

        result.sort(comparator);
        expected.sort(comparator);

        Assertions.assertEquals(result, expected);
    }

    /**
     * 47. 全排列 II
     * 给定一个可包含重复数字的序列 nums ，按任意顺序 返回所有不重复的全排列。
     * <p>
     * 示例 1：
     * 输入：nums = [1,1,2]
     * 输出：
     * [[1,1,2}
     * [1,2,1}
     * [2,1,1]]
     * <p>
     * 示例 2：
     * 输入：nums = [1,2,3]
     * 输出：[[1,2,3}[1,3,2}[2,1,3}[2,3,1}[3,1,2}[3,2,1]]
     */
    @Test
    void permuteUnique() {
        List<List<Integer>> result = BackTrackingUtil.permuteUnique(new int[]{1, 1, 2});
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(1, 1, 2),
                Arrays.asList(1, 2, 1),
                Arrays.asList(2, 1, 1)
        );

        Comparator<List<Integer>> comparator = (a, b) -> {
            int len = Math.min(a.size(), b.size());
            for (int i = 0; i < len; i++) {
                if (a.get(i).equals(b.get(i))) {
                    return a.get(i) - b.get(i);
                }
            }
            return a.size() - b.size();
        };

        result.sort(comparator);
        expected.sort(comparator);

        Assertions.assertEquals(result, expected);
    }

    /**
     * 51. N 皇后（HARD）
     * 按照国际象棋的规则，皇后可以攻击与之处在同一行或同一列或同一斜线上的棋子。
     * n 皇后问题 研究的是如何将 n 个皇后放置在 n×n 的棋盘上，并且使皇后彼此之间不能相互攻击。
     * 给你一个整数 n ，返回所有不同的 n 皇后问题 的解决方案。
     * 每一种解法包含一个不同的 n 皇后问题 的棋子放置方案，该方案中 'Q' 和 '.' 分别代表了皇后和空位。
     * <p>
     * 示例 1：
     * 输入：n = 4
     * 输出：[[".Q..","...Q","Q...","..Q."}["..Q.","Q...","...Q",".Q.."]]
     * 解释：如上图所示，4 皇后问题存在两个不同的解法。
     * <p>
     * 示例 2：
     * 输入：n = 1
     * 输出：[["Q"]]
     */
    @Test
    void solveNQueens() {
        List<List<String>> result = BackTrackingUtil.solveNQueens(4);
        List<List<String>> expected = Arrays.asList(
                Arrays.asList(".Q..", "...Q", "Q...", "..Q."),
                Arrays.asList("..Q.", "Q...", "...Q", ".Q..")
        );

        Comparator<List<String>> comparator = (a, b) -> {
            int len = Math.min(a.size(), b.size());
            for (int i = 0; i < len; i++) {
                if (a.get(i).equals(b.get(i))) {
                    return a.get(i).compareTo(b.get(i));
                }
            }
            return a.size() - b.size();
        };

        result.sort(comparator);
        expected.sort(comparator);

        Assertions.assertEquals(result, expected);
    }

    /**
     * 37. 解数独
     * 编写一个程序，通过填充空格来解决数独问题。
     * 数独的解法需 遵循如下规则：
     * 数字 1-9 在每一行只能出现一次。
     * 数字 1-9 在每一列只能出现一次。
     * 数字 1-9 在每一个以粗实线分隔的 3x3 宫内只能出现一次。（请参考示例图）
     * 数独部分空格内已填入了数字，空白格用 '.' 表示。
     * <p>
     * 示例 1：
     * 输入：board = [["5","3",".",".","7",".",".",".","."}
     * ["6",".",".","1","9","5",".",".","."}
     * [".","9","8",".",".",".",".","6","."}
     * ["8",".",".",".","6",".",".",".","3"}
     * ["4",".",".","8",".","3",".",".","1"}
     * ["7",".",".",".","2",".",".",".","6"}
     * [".","6",".",".",".",".","2","8","."}
     * [".",".",".","4","1","9",".",".","5"}
     * [".",".",".",".","8",".",".","7","9"]]
     * 输出：[["5","3","4","6","7","8","9","1","2"}
     * ["6","7","2","1","9","5","3","4","8"}
     * ["1","9","8","3","4","2","5","6","7"}
     * ["8","5","9","7","6","1","4","2","3"}
     * ["4","2","6","8","5","3","7","9","1"}
     * ["7","1","3","9","2","4","8","5","6"}
     * ["9","6","1","5","3","7","2","8","4"}
     * ["2","8","7","4","1","9","6","3","5"}
     * ["3","4","5","2","8","6","1","7","9"]]
     * 解释：输入的数独如上图所示，唯一有效的解决方案如下所示：
     */
    @Test
    void solveSudoku() {
        char[][] board = new char[][]{
                new char[]{'5', '3', '.', '.', '7', '.', '.', '.', '.'},
                new char[]{'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                new char[]{'.', '9', '8', '.', '.', '.', '.', '6', '.'},
                new char[]{'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                new char[]{'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                new char[]{'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                new char[]{'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                new char[]{'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                new char[]{'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };

        BackTrackingUtil.solveSudoku(board);

        char[][] expected = new char[][]{
                new char[]{'5', '3', '4', '6', '7', '8', '9', '1', '2'},
                new char[]{'6', '7', '2', '1', '9', '5', '3', '4', '8'},
                new char[]{'1', '9', '8', '3', '4', '2', '5', '6', '7'},
                new char[]{'8', '5', '9', '7', '6', '1', '4', '2', '3'},
                new char[]{'4', '2', '6', '8', '5', '3', '7', '9', '1'},
                new char[]{'7', '1', '3', '9', '2', '4', '8', '5', '6'},
                new char[]{'9', '6', '1', '5', '3', '7', '2', '8', '4'},
                new char[]{'2', '8', '7', '4', '1', '9', '6', '3', '5'},
                new char[]{'3', '4', '5', '2', '8', '6', '1', '7', '9'}
        };
        for (int i = 0; i < 9; i++) {
            Assertions.assertArrayEquals(board[i], expected[i]);
        }
    }
}
