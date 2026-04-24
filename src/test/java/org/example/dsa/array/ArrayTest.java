package org.example.dsa.array;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;

class ArrayTest {
    /**
     * 在一个城市区域内，被划分成了n * m个连续的区块，每个区块都拥有不同的权值，代表着其土地价值。
     * 目前，有两家开发公司，A 公司和 B 公司，希望购买这个城市区域的土地。
     * 现在，需要将这个城市区域的所有区块分配给 A 公司和 B 公司。
     * 然而，由于城市规划的限制，只允许将区域按横向或纵向划分成两个子区域，而且每个子区域都必须包含一个或多个区块。
     * 为了确保公平竞争，你需要找到一种分配方式，使得 A 公司和 B 公司各自的子区域内的土地总价值之差最小。
     * 注意：区块不可再分。
     * <p>
     * 输入描述
     * 第一行输入两个正整数，代表 n 和 m。
     * 接下来的 n 行，每行输出 m 个正整数。
     * <p>
     * 输入示例
     * 3 3
     * 1 2 3
     * 2 1 3
     * 1 2 3
     * 输出示例
     * 0
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入数组行数和列数（如3 3）：");
        int row = scanner.nextInt();
        int column = scanner.nextInt();
        int[][] res = new int[row][column];
        Random random = new Random();
        int[] compressRow = new int[column];
        int[] compressColumn = new int[row];
        int[] compressRowSum = new int[column];
        int[] compressColumnSum = new int[row];

        for (int i = 0; i < row; i++) {
            System.out.println();
            for (int j = 0; j < column; j++) {
                res[i][j] = random.nextInt(3);
                System.out.print(res[i][j] + " ");

                compressRow[j] = compressRow[j] + res[i][j];
                compressColumn[i] = compressColumn[i] + res[i][j];
            }
        }
        // calculate minimum
        for (int i = 0; i < compressRow.length; i++) {
            if (i == 0) {
                compressRowSum[0] = compressRow[i];
            } else {
                compressRowSum[i] = compressRowSum[i - 1] + compressRow[i];
            }
        }

        for (int i = 0; i < compressColumn.length; i++) {
            if (i == 0) {
                compressColumnSum[0] = compressColumn[i];
            } else {
                compressColumnSum[i] = compressColumnSum[i - 1] + compressColumn[i];
            }
        }

        // 中间位置一定能在mid左边或右边切分出最小差来
        int mid1 = (compressRowSum.length - 1) / 2;
        int mid2 = (compressColumnSum.length - 1) / 2;
        int compressRowDiff = Math.abs(compressRowSum[compressRowSum.length - 1] - compressRowSum[mid1] - compressRowSum[mid1]);
        if (mid1 >= 1) {
            compressRowDiff =
                    Math.min(
                            compressRowDiff,
                            Math.abs(compressRowSum[compressRowSum.length - 1] - compressRowSum[mid1 - 1] - compressRowSum[mid1 - 1])
                    );
        }

        int compressColumnDiff =
                Math.abs(compressColumnSum[compressColumnSum.length - 1] - compressColumnSum[mid2] - compressColumnSum[mid2]);

        if (mid2 >= 1) {
            compressColumnDiff =
                    Math.min(
                            compressColumnDiff,
                            Math.abs(compressColumnSum[compressColumnSum.length - 1] - compressColumnSum[mid2 - 1] - compressColumnSum[mid2 - 1])
                    );
        }

        System.out.println("最小差为：" + Math.min(compressRowDiff, compressColumnDiff));
//        scanner.close();
    }

    /**
     * 原地删除和target重复的元素，并返回数组长度
     */
    @Test
    void removeDuplicates() {
        ArrayUtil arrayUtil = new ArrayUtil();
        int[] nums = new int[]{2, 11, 2, 7, 3, 2, 7, 9};
        Assertions.assertEquals(5, arrayUtil.removeDuplicates(nums, 2));
    }

    /**
     * 给你一个 非严格递增排列 的数组 nums ，请你 原地 删除重复出现的元素，使每个元素 只出现一次 ，返回删除后数组的新长度。
     * tc: O(n), sc: O(1)
     * <p>
     * 示例 1：
     * <p>
     * 输入：nums = [1,1,2]
     * 输出：2, nums = [1,2,_]
     * 解释：函数应该返回新的长度 2 ，并且原数组 nums 的前两个元素被修改为 1, 2 。不需要考虑数组中超出新长度后面的元素。
     * 示例 2：
     * <p>
     * 输入：nums = [0,0,1,1,1,2,2,3,3,4]
     * 输出：5, nums = [0,1,2,3,4]
     * 解释：函数应该返回新的长度 5 ， 并且原数组 nums 的前五个元素被修改为 0, 1, 2, 3, 4 。不需要考虑数组中超出新长度后面的元素。
     */
    @Test
    void removeDuplicates2() {
        int[] nums = new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        Assertions.assertEquals(5, ArrayUtil.removeDuplicates2(nums));
        Assertions.assertArrayEquals(new int[]{0, 1, 2, 3, 4}, Arrays.copyOf(nums, 5));
        Assertions.assertEquals(0, ArrayUtil.removeDuplicates2(new int[]{}));
    }

    /**
     * 给定一个数组 nums，编写一个函数将所有 0 移动到数组的末尾，同时保持非零元素的相对顺序。
     * 请注意 ，必须在不复制数组的情况下原地对数组进行操作。 tc: O(n), sc: O(1)
     * <p>
     * 同类型的题可以移动特定的两类数，如奇数、偶数
     * <p>
     * 示例 1:
     * <p>
     * 输入: nums = [0,1,0,3,12]
     * 输出: [1,3,12,0,0]
     * 示例 2:
     * <p>
     * 输入: nums = [0]
     * 输出: [0]
     */
    @Test
    void moveZeroes() {
        ArrayUtil arrayUtil = new ArrayUtil();
        int[] nums = new int[]{0, 1, 0, 3, 12};
        Assertions.assertArrayEquals(new int[]{1, 3, 12, 0, 0}, arrayUtil.moveZeroes(nums));
        Assertions.assertArrayEquals(new int[]{0}, arrayUtil.moveZeroes(new int[]{0}));
    }

    /**
     * 给定一个整数数组 nums，请你原地修改数组，使得 所有奇数元素移动到前面，所有偶数元素移动到后面，并保持奇数和偶数各自的相对顺序不变。
     * 不同于移0的题目，因为这里要保证相对顺序不变，所以sc: o(n) 用个数组来做空间转换
     * 这道题是stable partion问题，如果要实现sc: o(1)则双层遍历，tc: o(n*n)
     */
    @Test
    void moveOddEven() {
        ArrayUtil arrayUtil = new ArrayUtil();
//        Assertions.assertArrayEquals(new int[]{1, 3, 5, 2, 4, 6}, arrayUtil.moveOddEven(new int[]{2, 1, 4, 3, 6, 5}));
//        Assertions.assertArrayEquals(new int[]{2, 4, 6}, arrayUtil.moveOddEven(new int[]{2, 4, 6}));
//        Assertions.assertArrayEquals(new int[]{1, 3, 5}, arrayUtil.moveOddEven(new int[]{1, 3, 5}));
        Assertions.assertArrayEquals(new int[]{1, 3, 5, 2, 4, 6}, arrayUtil.moveOddEven2(new int[]{2, 1, 4, 3, 6, 5}));
    }

    /**
     * 给你一个按 非递减顺序 排序的整数数组 nums，返回 每个数字的平方 组成的新数组，要求也按 非递减顺序 排序。
     * <p>
     * 示例 1：
     * 输入：nums = [-4,-1,0,3,10]
     * 输出：[0,1,9,16,100]
     * 解释：平方后，数组变为 [16,1,0,9,100]
     * 排序后，数组变为 [0,1,9,16,100]
     * <p>
     * 示例 2：
     * 输入：nums = [-7,-3,2,3,11]
     * 输出：[4,9,9,49,121]
     */
    @Test
    void sortedSquares() {
        ArrayUtil arrayUtil = new ArrayUtil();
        Assertions.assertArrayEquals(new int[]{0, 1, 9, 16, 100}, arrayUtil.sortedSquares(new int[]{-4, -1, 0, 3, 10}));
        Assertions.assertArrayEquals(new int[]{4, 9, 9, 49, 121}, arrayUtil.sortedSquares(new int[]{-7, -3, 2, 3, 11}));
        Assertions.assertArrayEquals(new int[]{1}, arrayUtil.sortedSquares(new int[]{-1}));
        Assertions.assertArrayEquals(new int[]{1, 4, 9, 25}, arrayUtil.sortedSquares(new int[]{-5, -3, -2, -1}));
        Assertions.assertArrayEquals(new int[]{0, 0, 25, 49, 99980001, 100000000, 100000000}, arrayUtil.sortedSquares(new int[]{-10000, -9999, -7, -5, 0, 0, 10000}));
    }

    /**
     * 给定 s 和 t 两个字符串，当它们分别被输入到空白的文本编辑器后，如果两者相等，返回 true 。# 代表退格字符。
     * 注意：如果对空文本输入退格字符，文本继续为空。
     * 示例 1：
     * <p>
     * 输入：s = "ab#c", t = "ad#c"
     * 输出：true
     * 解释：s 和 t 都会变成 "ac"。
     * <p>
     * 示例 2：
     * 输入：s = "ab##", t = "c#d#"
     * 输出：true
     * 解释：s 和 t 都会变成 ""。
     * <p>
     * 示例 3：
     * 输入：s = "a#c", t = "b"
     * 输出：false
     * 解释：s 会变成 "c"，但 t 仍然是 "b"。
     */
    @Test
    void backspaceCompare() {
        ArrayUtil arrayUtil = new ArrayUtil();
        Assertions.assertTrue(arrayUtil.backspaceCompare("ab#c", "ad#c"));
        Assertions.assertTrue(arrayUtil.backspaceCompare("ab##", "c#d#"));
        Assertions.assertFalse(arrayUtil.backspaceCompare("a#c", "b"));
        Assertions.assertFalse(arrayUtil.backspaceCompare("bxj##tw", "bxj###tw"));
        Assertions.assertTrue(arrayUtil.backspaceCompare("bxj##tw", "bxo#j##tw"));
        Assertions.assertTrue(arrayUtil.backspaceCompareStack("ab#c", "ad#c"));
        Assertions.assertTrue(arrayUtil.backspaceCompareStack("ab##", "c#d#"));
        Assertions.assertFalse(arrayUtil.backspaceCompareStack("a#c", "b"));
        Assertions.assertFalse(arrayUtil.backspaceCompareStack("bxj##tw", "bxj###tw"));
        Assertions.assertTrue(arrayUtil.backspaceCompareStack("bxj##tw", "bxo#j##tw"));
    }

    /**
     * 给定一个含有 n 个正整数的数组和一个正整数 target 。
     * 找出该数组中满足其总和大于等于 target 的长度最小的 子数组 [numsl, numsl+1, ..., numsr-1, numsr] ，并返回其长度。
     * 如果不存在符合条件的子数组，返回 0 。
     * <p>
     * 示例 1：
     * 输入：target = 7, nums = [2,3,1,2,4,3]
     * 输出：2
     * 解释：子数组 [4,3] 是该条件下的长度最小的子数组。
     * <p>
     * 示例 2：
     * 输入：target = 4, nums = [1,4,4]
     * 输出：1
     * <p>
     * 示例 3：
     * 输入：target = 11, nums = [1,1,1,1,1,1,1,1]
     * 输出：0
     * 看到正整数数组，就要知道滑动窗口的右指针右移动，和必变大，做指针右移动，和必变小
     */
    @Test
    void minSubArrayLen() {
        ArrayUtil arrayUtil = new ArrayUtil();
//        Assertions.assertEquals(2, arrayUtil.minSubArrayLen(new int[]{2, 3, 1, 2, 4, 3}, 7));
//        Assertions.assertEquals(1, arrayUtil.minSubArrayLen(new int[]{1, 4, 4}, 4));
        Assertions.assertEquals(0, arrayUtil.minSubArrayLen(new int[]{1, 1, 1, 1, 1, 1, 1, 1}, 11));
//        Assertions.assertEquals(1, arrayUtil.minSubArrayLen(new int[]{1, 3, 2, 5, 7}, 3));
    }

    /**
     * 与minSubArrayLen类似，但要求是正整数数组中，求子连续数组和为k的个数
     * 看到连续子数组与和，就考虑前缀和解法
     */
    @Test
    void countSubArray() {
        ArrayUtil arrayUtil = new ArrayUtil();
        Assertions.assertEquals(2, arrayUtil.countSubArray(new int[]{2, 3, 1, 2, 4, 3}, 7));
        Assertions.assertEquals(2, arrayUtil.countSubArray(new int[]{1, 4, 4}, 4));
        Assertions.assertEquals(0, arrayUtil.countSubArray(new int[]{1, 1, 1, 1, 1, 1, 1, 1}, 11));
        Assertions.assertEquals(2, arrayUtil.countSubArray2(new int[]{2, 3, 1, 2, 4, 3}, 7));
        Assertions.assertEquals(2, arrayUtil.countSubArray2(new int[]{1, 4, 4}, 4));
        Assertions.assertEquals(0, arrayUtil.countSubArray2(new int[]{1, 1, 1, 1, 1, 1, 1, 1}, 11));
    }

    /**
     * 查询最大不重复子子数组长度，一看就是滑动窗口
     */
    @Test
    void maxNotDuplicateArrayLen() {
        ArrayUtil arrayUtil = new ArrayUtil();
//        Assertions.assertEquals(3, arrayUtil.maxNotDuplicateArrayLen(new int[]{1, 2, 2, 4, 3}));
        Assertions.assertEquals(5, arrayUtil.maxNotDuplicateArrayLen(new int[]{1, 3, 4, 7, 5, 4, 3, 2}));
        Assertions.assertEquals(3, arrayUtil.maxNotDuplicateArrayLen(new int[]{1, 2, 3}));
        Assertions.assertEquals(1, arrayUtil.maxNotDuplicateArrayLen(new int[]{1, 1}));
        Assertions.assertEquals(0, arrayUtil.maxNotDuplicateArrayLen(new int[]{}));
    }

    /**
     * 你正在探访一家农场，农场从左到右种植了一排果树。这些树用一个整数数组 fruits 表示，其中 fruits[i] 是第 i 棵树上的水果 种类 。
     * <p>
     * 你想要尽可能多地收集水果。然而，农场的主人设定了一些严格的规矩，你必须按照要求采摘水果：
     * <p>
     * 你只有 两个 篮子，并且每个篮子只能装 单一类型 的水果。每个篮子能够装的水果总量没有限制。
     * 你可以选择任意一棵树开始采摘，你必须从 每棵 树（包括开始采摘的树）上 恰好摘一个水果 。
     * 采摘的水果应当符合篮子中的水果类型。每采摘一次，你将会向右移动到下一棵树，并继续采摘。
     * 一旦你走到某棵树前，但水果不符合篮子的水果类型，那么就必须停止采摘。
     * 给你一个整数数组 fruits ，返回你可以收集的水果的 最大 数目。
     * <p>
     * 示例 1：
     * 输入：fruits = [1,2,1]
     * 输出：3
     * 解释：可以采摘全部 3 棵树。
     * <p>
     * 示例 2：
     * 输入：fruits = [0,1,2,2]
     * 输出：3
     * 解释：可以采摘 [1,2,2] 这三棵树。
     * 如果从第一棵树开始采摘，则只能采摘 [0,1] 这两棵树。
     * <p>
     * 示例 3：
     * 输入：fruits = [1,2,3,2,2]
     * 输出：4
     * 解释：可以采摘 [2,3,2,2] 这四棵树。
     * 如果从第一棵树开始采摘，则只能采摘 [1,2] 这两棵树。
     * <p>
     * 示例 4：
     * 输入：fruits = [3,3,3,1,2,1,1,2,3,3,4]
     * 输出：5
     * 解释：可以采摘 [1,2,1,1,2] 这五棵树。
     * <p>
     * 亮点：1，记录水果种类数，2，移动窗口
     */
    @Test
    void totalFruit() {
        ArrayUtil arrayUtil = new ArrayUtil();
        Assertions.assertEquals(3, arrayUtil.totalFruit(new int[]{1, 2, 1}));
        Assertions.assertEquals(3, arrayUtil.totalFruit(new int[]{0, 1, 2, 2}));
        Assertions.assertEquals(4, arrayUtil.totalFruit(new int[]{1, 2, 3, 2, 2}));
        Assertions.assertEquals(5, arrayUtil.totalFruit(new int[]{3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4}));
        Assertions.assertEquals(5, arrayUtil.totalFruit(new int[]{1, 0, 1, 4, 1, 4, 1, 2, 3}));
    }

    /**
     * HARD
     * 包含目标字符元素的最小序列
     * 例子：
     * abc aa->""
     * abac aa->"aba"
     * abshiji jhs->"shij"
     * aa aa->"aa"
     */
    @Test
    void minWindow() {
        ArrayUtil arrayUtil = new ArrayUtil();
        Assertions.assertEquals("BANC", arrayUtil.minWindow("ADOBECODEBANC", "ABC"));
        Assertions.assertEquals("a", arrayUtil.minWindow("a", "a"));
        Assertions.assertEquals("", arrayUtil.minWindow("a", "aa"));
        Assertions.assertEquals("aa", arrayUtil.minWindow("aa", "aa"));
        Assertions.assertEquals("aabcbda", arrayUtil.minWindow("aabcbda", "aaa"));
    }

    /**
     * 给你一个正整数 n ，生成一个包含 1 到 n*n 所有元素，且元素按顺时针顺序螺旋排列的 n x n 正方形矩阵 matrix 。
     * 示例 1：
     * 输入：n = 3
     * 输出：[[1,2,3],[8,9,4],[7,6,5]]
     * 示例 2：
     * 输入：n = 1
     * 输出：[[1]]
     * <p>
     * 1  2  3  4
     * 12 13 14 5
     * 11 16 15 6
     * 10 9  8  7
     */
    @Test
    void generateMatrix() {
        ArrayUtil arrayUtil = new ArrayUtil();
        Assertions.assertArrayEquals(new int[][]{{1, 2, 3}, {8, 9, 4}, {7, 6, 5}}, arrayUtil.generateMatrix2(3));
        Assertions.assertArrayEquals(new int[][]{{1, 2, 3, 4}, {12, 13, 14, 5}, {11, 16, 15, 6}, {10, 9, 8, 7}}, arrayUtil.generateMatrix2(4));
        Assertions.assertArrayEquals(new int[][]{new int[]{1}}, arrayUtil.generateMatrix2(1));
    }


    /**
     * prefix sum 计算区间和
     *
     * @param args
     */
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("请输入数组长度：");
//        int len = scanner.nextInt();
//        int[] nums = new int[len];
//        int[] prefixSum = new int[len + 1];
//        prefixSum[0] = 0;
//        for (int i = 0; i < len; i++) {
//            System.out.println("请输入数组元素：");
//            nums[i] = scanner.nextInt();
//            prefixSum[i + 1] = prefixSum[i] + nums[i];
//        }
//        // 2 3 5 1
//        // 0 2 5 10 11
//        while (true) {
//            System.out.println("请输入查询区间：");
//            int start = scanner.nextInt();
//            int end = scanner.nextInt();
//            System.out.println("结果：" + (
//                    prefixSum[end + 1 > prefixSum.length - 1 ? prefixSum.length - 1 : end + 1] -
//                            prefixSum[start < 0 ? 0 : start]));
//        }
////        scanner.close();
//    }

    /**
     * 给你一个 m 行 n 列的矩阵 matrix，以顺时针螺旋顺序 ，返回矩阵中的所有元素。
     * 示例 1：
     * 输入：matrix = [[1,2,3],[4,5,6],[7,8,9]]
     * 输出：[1,2,3,6,9,8,7,4,5]
     * 示例 2：
     * 输入：matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
     * 输出：[1,2,3,4,8,12,11,10,9,5,6,7]
     */
    @Test
    void spiralOrder() {
        ArrayUtil arrayUtil = new ArrayUtil();
        Assertions.assertEquals(Arrays.asList(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7), arrayUtil.spiralOrder(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}}));
        Assertions.assertEquals(Arrays.asList(3, 2), arrayUtil.spiralOrder(new int[][]{{3}, {2}}));
    }

    // ====================================下面扫题====================================

    /**
     * 给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出 和为目标值 target  的那 两个 整数，并返回它们的数组下标。
     * 你可以假设每种输入只会对应一个答案，并且你不能使用两次相同的元素。
     * 你可以按任意顺序返回答案。
     * <p>
     * 示例 1：
     * <p>
     * 输入：nums = [2,7,11,15], target = 9
     * 输出：[0,1]
     * 解释：因为 nums[0] + nums[1] == 9 ，返回 [0, 1] 。
     */
    @Test
    void twoSum() {
        ArrayUtil arrayUtil = new ArrayUtil();
        Assertions.assertArrayEquals(new int[]{0, 1}, arrayUtil.twoSum(new int[]{2, 7, 11, 15}, 9));

        List<List<Integer>> result = ArrayUtil.twoSumBinarySearch(new int[]{2, 7, 11, 15}, 9);

        Set<List<Integer>> expected = new HashSet<>();
        expected.add(Arrays.asList(0, 1));

        Set<List<Integer>> actual = new HashSet<>(result);

        Assertions.assertEquals(expected, actual);
    }

    /**
     * 找出和为指定数的所有不重复组合（3个数构成），元素可以存在重复，但结果不能返回重复
     */
    @Test
    void threeSum() {
//        List<List<Integer>> result = ArrayUtil.threeSumBinarySearch2(new int[]{-1, 0, -1, 1, 2, -1, -4}, 0);
        List<List<Integer>> result = ArrayUtil.threeSumBinarySearch3(new int[]{-1, 0, 2, -1, 1}, 0);
        // -1 -1 0 1 2
        Set<List<Integer>> expected = new HashSet<>();
        expected.add(Arrays.asList(-1, -1, 2));
        expected.add(Arrays.asList(-1, 0, 1));

        Set<List<Integer>> actual = new HashSet<>(result);

        Assertions.assertEquals(expected, actual);
    }

    /**
     * 16. 最接近的三数之和
     * 给你一个长度为 n 的整数数组 nums 和 一个目标值 target。请你从 nums 中选出三个在 不同下标位置 的整数，使它们的和与 target 最接近。
     * 返回这三个数的和。
     * 假定每组输入只存在恰好一个解。
     * <p>
     * 示例 1：
     * 输入：nums = [-1,2,1,-4], target = 1
     * 输出：2
     * 解释：与 target 最接近的和是 2 (-1 + 2 + 1 = 2)。
     * <p>
     * 示例 2：
     * 输入：nums = [0,0,0], target = 1
     * 输出：0
     * 解释：与 target 最接近的和是 0（0 + 0 + 0 = 0）。
     */
    @Test
    void threeSumClosest() {
        Assertions.assertEquals(2, ArrayUtil.threeSumClosest(new int[]{-1, 2, 1, -4}, 1));
        Assertions.assertEquals(0, ArrayUtil.threeSumClosest2(new int[]{0, 0, 0}, 1));
//        Assertions.assertEquals(3, ArrayUtil.threeSumClosest(new int[]{1, 1, 1, 1}, 4));
    }

    /**
     * 18. 四数之和
     * 中等
     * 相关标签
     * premium lock icon
     * 相关企业
     * 给你一个由 n 个整数组成的数组 nums ，和一个目标值 target 。请你找出并返回满足下述全部条件且不重复的四元组 [nums[a], nums[b], nums[c], nums[d]] （若两个四元组元素一一对应，则认为两个四元组重复）：
     * <p>
     * 0 <= a, b, c, d < n
     * a、b、c 和 d 互不相同
     * nums[a] + nums[b] + nums[c] + nums[d] == target
     * 你可以按 任意顺序 返回答案 。
     * <p>
     * <p>
     * <p>
     * 示例 1：
     * <p>
     * 输入：nums = [1,0,-1,0,-2,2], target = 0
     * 输出：[[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
     * 示例 2：
     * <p>
     * 输入：nums = [2,2,2,2,2], target = 8
     * 输出：[[2,2,2,2]]
     */
    @Test
    void fourSumClosest() {
//        List<List<Integer>> result = ArrayUtil.fourSumClosest(new int[]{1000000000, 1000000000, 1000000000, 1000000000},
//                -294967296);
        List<List<Integer>> result = ArrayUtil.fourSumClosest2(new int[]{1000000000, 1000000000, 1000000000, 1000000000},
                -294967296);

        Set<List<Integer>> actual = new HashSet<>(result);
        Set<List<Integer>> expected = new HashSet<>();
//        expected.add(Arrays.asList());
        Assertions.assertEquals(expected, actual);
    }

    /**
     * 39. 组合总和
     * 给你一个 无重复元素 的整数数组 candidates 和一个目标整数 target ，找出 candidates 中可以使数字和为目标数 target 的所有不同组合 ，
     * 并以列表形式返回。你可以按 任意顺序 返回这些组合。
     * candidates 中的 【【【 同一个 数字可以 无限制重复被选取 】】】。如果至少一个数字的被选数量不同，则两种组合是不同的。
     * 对于给定的输入，保证和为 target 的不同组合数少于 150 个。
     * <p>
     * 示例 1：
     * 输入：candidates = [2,3,6,7], target = 7
     * 输出：[[2,2,3],[7]]
     * 解释：
     * 2 和 3 可以形成一组候选，2 + 2 + 3 = 7 。注意 2 可以使用多次。
     * 7 也是一个候选， 7 = 7 。
     * 仅有这两种组合。
     * <p>
     * 示例 2：
     * 输入: candidates = [2,3,5], target = 8
     * 输出: [[2,2,2,2],[2,3,3],[3,5]]
     * <p>
     * 示例 3：
     * 输入: candidates = [2], target = 1
     * 输出: []
     */
    @Test
    void combinationSum() {
        Set<List<Integer>> expected = new HashSet<>();
        expected.add(Arrays.asList(2, 2, 3));
        expected.add(Collections.singletonList(7));
        List<List<Integer>> res = ArrayUtil.combinationSum(new int[]{2, 3, 6, 7}, 7);
        Assertions.assertEquals(expected, new HashSet<>(res));
    }

    /**
     * 40. 组合总和 II
     * 给定一个候选人编号的集合 candidates 和一个目标数 target ，找出 candidates 中所有可以使数字和为 target 的组合。
     * candidates 中的【【【每个数字在每个组合中只能使用 一次 】】】。
     * 注意：【【【 解集不能包含重复的组合。 】】】
     * <p>
     * 示例 1:
     * 输入: candidates = [10,1,2,7,6,1,5], target = 8,
     * 输出:
     * [
     * [1,1,6],
     * [1,2,5],
     * [1,7],
     * [2,6]
     * ]
     * <p>
     * 示例 2:
     * 输入: candidates = [2,5,2,1,2], target = 5,
     * 输出:
     * [
     * [1,2,2],
     * [5]
     * ]
     */
    @Test
    void combinationSum2() {
        Set<List<Integer>> expected = new HashSet<>();
        expected.add(Arrays.asList(1, 1, 6));
        expected.add(Arrays.asList(1, 2, 5));
        expected.add(Arrays.asList(1, 7));
        expected.add(Arrays.asList(2, 6));
        List<List<Integer>> res = ArrayUtil.combinationSum2(new int[]{10, 1, 2, 7, 6, 1, 5}, 8);
        Assertions.assertEquals(expected, new HashSet<>(res));
    }

    /**
     * 46. 全排列
     * 给定一个不含重复数字的数组 nums ，返回其 所有可能的全排列 。你可以 按任意顺序 返回答案。
     * <p>
     * 示例 1：
     * 输入：nums = [1,2,3]
     * 输出：[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
     * <p>
     * 示例 2：
     * 输入：nums = [0,1]
     * 输出：[[0,1],[1,0]]
     * <p>
     * 示例 3：
     * 输入：nums = [1]
     * 输出：[[1]]
     */
    @Test
    void permute() {
//        List<List<Integer>> res = ArrayUtil.permuteUnique(new int[]{1, 2, 3});
//        Set<List<Integer>> expected = new HashSet<>();
//        expected.add(Arrays.asList(1, 2, 3));
//        expected.add(Arrays.asList(1, 3, 2));
//        expected.add(Arrays.asList(2, 1, 3));
//        expected.add(Arrays.asList(2, 3, 1));
//        expected.add(Arrays.asList(3, 1, 2));
//        expected.add(Arrays.asList(3, 2, 1));
//        Assertions.assertEquals(expected, new HashSet<>(res));

        List<List<Integer>> res = ArrayUtil.permuteUnique(new int[]{1, 1, 2});
        Set<List<Integer>> expected = new HashSet<>();
        expected.add(Arrays.asList(1, 1, 2));
        expected.add(Arrays.asList(1, 2, 1));
        expected.add(Arrays.asList(2, 1, 1));
        Assertions.assertEquals(expected, new HashSet<>(res));
    }

    /**
     * 非典型的指针移动，关键是如何做最小的移动，让数变大
     * 31. 下一个排列
     * 整数数组的一个 排列  就是将其所有成员以序列或线性顺序排列。
     * 例如，arr = [1,2,3] ，以下这些都可以视作 arr 的排列：[1,2,3]、[1,3,2]、[3,1,2]、[2,3,1] 。
     * 整数数组的 下一个排列 是指其整数的下一个字典序更大的排列。更正式地，如果数组的所有排列根据其字典顺序从小到大排列在一个容器中，
     * 那么数组的 下一个排列 就是在这个有序容器中排在它后面的那个排列。如果不存在下一个更大的排列，
     * 那么这个数组必须重排为字典序最小的排列（即，其元素按升序排列）。
     * 例如，arr = [1,2,3] 的下一个排列是 [1,3,2] 。
     * 类似地，arr = [2,3,1] 的下一个排列是 [3,1,2] 。
     * 而 arr = [3,2,1] 的下一个排列是 [1,2,3] ，因为 [3,2,1] 不存在一个字典序更大的排列。
     * 给你一个整数数组 nums ，找出 nums 的下一个排列。
     * 必须 原地 修改，只允许使用额外常数空间。
     * <p>
     * 示例 1：
     * 输入：nums = [1,2,3]
     * 输出：[1,3,2]
     * <p>
     * 示例 2：
     * 输入：nums = [3,2,1]
     * 输出：[1,2,3]
     * <p>
     * 示例 3：
     * 输入：nums = [1,1,5]
     * 输出：[1,5,1]
     */
    @Test
    void nextPermutation() {
        Assertions.assertArrayEquals(new int[]{1, 5, 1}, ArrayUtil.nextPermutation(new int[]{1, 1, 5}));
        Assertions.assertArrayEquals(new int[]{1, 2, 3}, ArrayUtil.nextPermutation(new int[]{3, 2, 1}));
        Assertions.assertArrayEquals(new int[]{1, 3, 2}, ArrayUtil.nextPermutation(new int[]{1, 2, 3}));
    }

    /**
     * 33. 搜索旋转排序数组
     * 整数数组 nums 按升序排列，数组中的值 互不相同 。
     * 在传递给函数之前，nums 在预先未知的某个下标 k（0 <= k < nums.length）上进行了 向左旋转，使数组变为
     * [nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]]（下标 从 0 开始 计数）。
     * 例如， [0,1,2,4,5,6,7] 下标 3 上向左旋转后可能变为 [4,5,6,7,0,1,2] 。
     * 给你 旋转后 的数组 nums 和一个整数 target ，如果 nums 中存在这个目标值 target ，则返回它的下标，否则返回 -1 。
     * 你必须设计一个时间复杂度为 O(log n) 的算法解决此问题。
     * <p>
     * 示例 1：
     * 输入：nums = [4,5,6,7,0,1,2], target = 0
     * 输出：4
     * <p>
     * 示例 2：
     * 输入：nums = [4,5,6,7,0,1,2], target = 3
     * 输出：-1
     * <p>
     * 示例 3：
     * 输入：nums = [1], target = 0
     * 输出：-1
     */
    @Test
    void search() {
        Assertions.assertEquals(4, ArrayUtil.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0));
        Assertions.assertEquals(-1, ArrayUtil.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3));
        Assertions.assertEquals(-1, ArrayUtil.search(new int[]{1}, 0));
        Assertions.assertEquals(0, ArrayUtil.search(new int[]{1}, 1));
        Assertions.assertEquals(2, ArrayUtil.search(new int[]{5, 1, 3}, 3));
    }

    /**
     * 34. 在排序数组中查找元素的第一个和最后一个位置
     * 给你一个按照非递减顺序排列的整数数组 nums，和一个目标值 target。请你找出给定目标值在数组中的开始位置和结束位置。
     * 如果数组中不存在目标值 target，返回 [-1, -1]。
     * 你必须设计并实现时间复杂度为 O(log n) 的算法解决此问题。
     * <p>
     * 示例 1：
     * 输入：nums = [5,7,7,8,8,10], target = 8
     * 输出：[3,4]
     * <p>
     * 示例 2：
     * 输入：nums = [5,7,7,8,8,10], target = 6
     * 输出：[-1,-1]
     * <p>
     * 示例 3：
     * 输入：nums = [], target = 0
     * 输出：[-1,-1]
     */
    @Test
    void searchRange() {
        Assertions.assertArrayEquals(new int[]{3, 4}, ArrayUtil.searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8));
        Assertions.assertArrayEquals(new int[]{-1, -1}, ArrayUtil.searchRange(new int[]{5, 7, 7, 8, 8, 10}, 6));
        Assertions.assertArrayEquals(new int[]{-1, -1}, ArrayUtil.searchRange(new int[]{}, 0));
    }

    /**
     * 36. 有效的数独
     * 请你判断一个 9 x 9 的数独是否有效。只需要 根据以下规则 ，验证已经填入的数字是否有效即可。
     * 数字 1-9 在每一行只能出现一次。
     * 数字 1-9 在每一列只能出现一次。
     * 数字 1-9 在每一个以粗实线分隔的 3x3 宫内只能出现一次。（请参考示例图）
     * 注意：
     * 一个有效的数独（部分已被填充）不一定是可解的。
     * 只需要根据以上规则，验证已经填入的数字是否有效即可。
     * 空白格用 '.' 表示。
     */
    @Test
    void isValidSudoku() {
        char[][] test = new char[9][9];
        test[0][0] = 5;
        test[0][1] = 3;
        test[0][4] = 7;
        test[1][0] = 6;
        test[1][3] = 1;
        test[1][4] = 9;
        test[1][5] = 5;
        test[2][1] = 9;
        test[2][2] = 8;
        test[2][7] = 6;
        test[3][0] = 8;
        test[3][4] = 6;
        test[3][8] = 3;
        test[4][0] = 4;
        test[4][3] = 8;
        test[4][5] = 3;
        test[4][8] = 1;
        test[5][0] = 7;
        test[5][4] = 2;
        test[5][8] = 6;
        test[6][1] = 6;
        test[6][6] = 2;
        test[6][7] = 8;
        test[7][3] = 4;
        test[7][4] = 1;
        test[7][5] = 9;
        test[8][4] = 8;
        test[8][7] = 7;
        test[8][8] = 9;
        Assertions.assertTrue(ArrayUtil.isValidSudoku(test));
    }

    /**
     * 37. 解数独 HARD 太难了，可以忽略
     * 编写一个程序，通过填充空格来解决数独问题。
     * 数独的解法需 遵循如下规则：
     * 数字 1-9 在每一行只能出现一次。
     * 数字 1-9 在每一列只能出现一次。
     * 数字 1-9 在每一个以粗实线分隔的 3x3 宫内只能出现一次。（请参考示例图）
     * 数独部分空格内已填入了数字，空白格用 '.' 表示。
     * <p>
     * 示例 1：
     * 输入：board =
     * [
     * ["5","3",".",".","7",".",".",".","."],["6",".",".","1","9","5",".",".","."],[".","9","8",".",".",".",".","6","."],
     * ["8",".",".",".","6",".",".",".","3"],["4",".",".","8",".","3",".",".","1"],["7",".",".",".","2",".",".",".","6"],
     * [".","6",".",".",".",".","2","8","."],[".",".",".","4","1","9",".",".","5"],[".",".",".",".","8",".",".","7","9"]
     * ]
     * 输出：
     * [
     * ["5","3","4","6","7","8","9","1","2"],["6","7","2","1","9","5","3","4","8"],["1","9","8","3","4","2","5","6","7"],
     * ["8","5","9","7","6","1","4","2","3"],["4","2","6","8","5","3","7","9","1"],["7","1","3","9","2","4","8","5","6"],
     * ["9","6","1","5","3","7","2","8","4"],["2","8","7","4","1","9","6","3","5"],["3","4","5","2","8","6","1","7","9"]
     * ]
     * 解释：输入的数独如上图所示，唯一有效的解决方案如下所示：
     */
    @Test
    void solveSudoku() {
        char[][] test = new char[9][9];
        test[0][0] = 5;
        test[0][1] = 3;
        test[0][4] = 7;
        test[1][0] = 6;
        test[1][3] = 1;
        test[1][4] = 9;
        test[1][5] = 5;
        test[2][1] = 9;
        test[2][2] = 8;
        test[2][7] = 6;
        test[3][0] = 8;
        test[3][4] = 6;
        test[3][8] = 3;
        test[4][0] = 4;
        test[4][3] = 8;
        test[4][5] = 3;
        test[4][8] = 1;
        test[5][0] = 7;
        test[5][4] = 2;
        test[5][8] = 6;
        test[6][1] = 6;
        test[6][6] = 2;
        test[6][7] = 8;
        test[7][3] = 4;
        test[7][4] = 1;
        test[7][5] = 9;
        test[8][4] = 8;
        test[8][7] = 7;
        test[8][8] = 9;
        ArrayUtil.solveSudoku(test);
    }

    /**
     * 45. 跳跃游戏 II
     * 给定一个长度为 n 的 0 索引整数数组 nums。初始位置在下标 0。
     * 每个元素 nums[i] 表示从索引 i 向后跳转的最大长度。换句话说，如果你在索引 i 处，你可以跳转到任意 (i + j) 处：
     * 0 <= j <= nums[i] 且
     * i + j < n
     * 返回到达 n - 1 的最小跳跃次数。测试用例保证可以到达 n - 1。
     * <p>
     * 示例 1:
     * 输入: nums = [2,3,1,1,4]
     * 输出: 2
     * 解释: 跳到最后一个位置的最小跳跃数是 2。
     * 从下标为 0 跳到下标为 1 的位置，跳 1 步，然后跳 3 步到达数组的最后一个位置。
     * <p>
     * 示例 2:
     * 输入: nums = [2,3,0,1,4]
     * 输出: 2
     */
    @Test
    void jump() {
        Assertions.assertEquals(2, ArrayUtil.jump(new int[]{2, 3, 1, 1, 4}));
        Assertions.assertEquals(0, ArrayUtil.jump(new int[]{0}));
    }


    /**
     * 48. 旋转图像
     * 给定一个 n × n 的二维矩阵 matrix 表示一个图像。请你将图像顺时针旋转 90 度。
     * 你必须在 原地 旋转图像，这意味着你需要直接修改输入的二维矩阵。请不要 使用另一个矩阵来旋转图像。
     * <p>
     * 示例 1：
     * 输入：matrix = [[1,2,3],[4,5,6],[7,8,9]]
     * 输出：[[7,4,1],[8,5,2],[9,6,3]]
     * <p>
     * 示例 2：
     * 输入：matrix = [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]
     * 输出：[[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]
     */
    @Test
    void rotate() {
        int[][] arr = new int[][]{
                new int[]{1, 2, 3},
                new int[]{4, 5, 6},
                new int[]{7, 8, 9}
        };
        ArrayUtil.rotate(arr);
        Assertions.assertArrayEquals(new int[][]{
                new int[]{7, 4, 1},
                new int[]{8, 5, 2},
                new int[]{9, 6, 3}
        }, arr);
    }

    /**
     * 关键在于如何判断异位词（排序后比较是否相同，或字母占位如0#0#1#...#1一共26个字母所以标记上即可，接着用map做分组归类）
     * <p>
     * 49. 字母异位词分组
     * 给你一个字符串数组，请你将 字母异位词 组合在一起。可以按任意顺序返回结果列表。
     * <p>
     * 示例 1:
     * 输入: strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
     * 输出: [["bat"],["nat","tan"],["ate","eat","tea"]]
     * 解释：
     * 在 strs 中没有字符串可以通过重新排列来形成 "bat"。
     * 字符串 "nat" 和 "tan" 是字母异位词，因为它们可以重新排列以形成彼此。
     * 字符串 "ate" ，"eat" 和 "tea" 是字母异位词，因为它们可以重新排列以形成彼此。
     * <p>
     * 示例 2:
     * 输入: strs = [""]
     * 输出: [[""]]
     * <p>
     * 示例 3:
     * 输入: strs = ["a"]
     * 输出: [["a"]]
     */
    @Test
    void groupAnagrams() {
        ArrayUtil.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"});
        ArrayUtil.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"});
    }


    /**
     * 11. 盛最多水的容器
     * 给定一个长度为 n 的整数数组 height 。有 n 条垂线，第 i 条线的两个端点是 (i, 0) 和 (i, height[i]) 。
     * 找出其中的两条线，使得它们与 x 轴共同构成的容器可以容纳最多的水。
     * 返回容器可以储存的最大水量。
     * <p>
     * 说明：你不能倾斜容器。
     * 示例 1：
     * 输入：[1,8,6,2,5,4,8,3,7]
     * 输出：49
     * 解释：图中垂直线代表输入数组 [1,8,6,2,5,4,8,3,7]。在此情况下，容器能够容纳水（表示为蓝色部分）的最大值为 49。
     * 示例 2：
     * <p>
     * 输入：height = [1,1]
     * 输出：1
     */
    @Test
    void maxArea() {
        ArrayUtil arrayUtil = new ArrayUtil();
        Assertions.assertEquals(49, arrayUtil.maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
        Assertions.assertEquals(1, arrayUtil.maxArea(new int[]{1, 1}));
    }

    /**
     * 给你一个数组 nums 和一个值 val，你需要 原地 移除所有数值等于 val 的元素。元素的顺序可能发生改变。然后返回 nums 中与 val 不同的元素的数量。
     * 假设 nums 中不等于 val 的元素数量为 k，要通过此题，您需要执行以下操作：
     * 更改 nums 数组，使 nums 的前 k 个元素包含不等于 val 的元素。nums 的其余元素和 nums 的大小并不重要。
     * 返回 k。
     * <p>
     * 示例 1：
     * 输入：nums = [3,2,2,3], val = 3
     * 输出：2, nums = [2,2,_,_]
     * 解释：你的函数函数应该返回 k = 2, 并且 nums 中的前两个元素均为 2。
     * 你在返回的 k 个元素之外留下了什么并不重要（因此它们并不计入评测）。
     * <p>
     * 示例 2：
     * 输入：nums = [0,1,2,2,3,0,4,2], val = 2
     * 输出：5, nums = [0,1,4,0,3,_,_,_]
     * 解释：你的函数应该返回 k = 5，并且 nums 中的前五个元素为 0,0,1,3,4。
     * 注意这五个元素可以任意顺序返回。
     * 你在返回的 k 个元素之外留下了什么并不重要（因此它们并不计入评测）。
     */
    @Test
    void removeElement() {
        Assertions.assertEquals(2, ArrayUtil.removeElement(new int[]{3, 2, 2, 3}, 3));
        Assertions.assertEquals(5, ArrayUtil.removeElement(new int[]{0, 1, 2, 2, 3, 0, 4, 2}, 2));
    }

    /**
     * 14. 最长公共前缀
     * 编写一个函数来查找字符串数组中的最长公共前缀。
     * 如果不存在公共前缀，返回空字符串 ""。
     * <p>
     * 示例 1：
     * 输入：strs = ["flower","flow","flight"]
     * 输出："fl"
     * <p>
     * 示例 2：
     * 输入：strs = ["dog","racecar","car"]
     * 输出：""
     * 解释：输入不存在公共前缀。
     * 提示：
     * <p>
     * 1 <= strs.length <= 200
     * 0 <= strs[i].length <= 200
     * strs[i] 如果非空，则仅由小写英文字母组成
     */
    @Test
    void longestCommonPrefix() {
        Assertions.assertEquals("fl", ArrayUtil.longestCommonPrefix(new String[]{"flower", "flow", "flight"}));
        Assertions.assertEquals("", ArrayUtil.longestCommonPrefix(new String[]{"dog", "racecar", "car"}));
    }
}