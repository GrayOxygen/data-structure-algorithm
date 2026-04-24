package org.example.dsa.array;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class BinarySearchTest {
    /**
     * 二分查找一般实现
     */
    @Test
    void shouldReturnIndexWhenTargetExists() {
        int[] nums = {1, 3, 5, 7, 9};
        Assertions.assertEquals(2, BinarySearch.search2(nums, 5));
    }

    @Test
    void shouldReturnMinusOneWhenTargetDoesNotExist() {
        int[] nums = {1, 3, 5, 7, 9};
        Assertions.assertEquals(-1, BinarySearch.search2(nums, 6));
    }

    @Test
    void shouldHandleEmptyArray() {
        int[] nums = {};
        Assertions.assertEquals(-1, BinarySearch.search2(nums, 1));
    }

    @Test
    void shouldHandleSingleElementArray() {
        int[] nums = {7};
        Assertions.assertEquals(0, BinarySearch.search2(nums, 7));
        Assertions.assertEquals(-1, BinarySearch.search2(nums, 10));
    }

    /**
     * 给定一个排序数组和一个目标值，在数组中找到目标值，并返回其索引。如果目标值不存在于数组中，返回它将会被按顺序插入的位置。
     * 请必须使用时间复杂度为 O(log n) 的算法。
     * <p>
     * 示例 1:
     * 输入: nums = [1,3,5,6], target = 5
     * 输出: 2
     * <p>
     * 示例 2:
     * 输入: nums = [1,3,5,6], target = 2
     * 输出: 1
     * <p>
     * 示例 3:
     * 输入: nums = [1,3,5,6], target = 7
     * 输出: 4
     */
    @Test
    void searchInsert() {
        int[] nums = {3, 7, 8, 9, 11, 22};
        Assertions.assertEquals(1, BinarySearch.searchInsert(nums, 7));
        Assertions.assertEquals(6, BinarySearch.searchInsert(nums, 37));
        Assertions.assertEquals(0, BinarySearch.searchInsert(nums, 1));
        Assertions.assertEquals(1, BinarySearch.searchInsert(nums, 6));
    }

    /**
     * 给你一个按照非递减顺序排列的整数数组 nums，和一个目标值 target。请你找出给定目标值在数组中的开始位置和结束位置。
     * 如果数组中不存在目标值 target，返回 [-1, -1]。
     * 你必须设计并实现时间复杂度为 O(log n) 的算法解决此问题。
     * <p>
     * 示例 1：
     * <p>
     * 输入：nums = [5,7,7,8,8,10], target = 8
     * 输出：[3,4]
     * 示例 2：
     * <p>
     * 输入：nums = [5,7,7,8,8,10], target = 6
     * 输出：[-1,-1]
     * 示例 3：
     * <p>
     * 输入：nums = [], target = 0
     * 输出：[-1,-1]
     */
    @Test
    void searchRange() {
        int[] nums = {5, 7, 7, 8, 8, 10};
        BinarySearch binarySearch = new BinarySearch();
        Assertions.assertArrayEquals(new int[]{3, 4}, binarySearch.searchRange(nums, 8));
        Assertions.assertArrayEquals(new int[]{-1, -1}, binarySearch.searchRange(nums, 6));
        Assertions.assertArrayEquals(new int[]{-1, -1}, binarySearch.searchRange(new int[]{}, 0));
    }

    /**
     * 给你一个非负整数 x ，计算并返回 x 的 算术平方根 。
     * 由于返回类型是整数，结果只保留 整数部分 ，小数部分将被 舍去 。
     * 注意：不允许使用任何内置指数函数和算符，例如 pow(x, 0.5) 或者 x ** 0.5 。
     * <p>
     * 示例 1：
     * <p>
     * 输入：x = 4
     * 输出：2
     * 示例 2：
     * <p>
     * 输入：x = 8
     * 输出：2
     * 解释：8 的算术平方根是 2.82842..., 由于返回类型是整数，小数部分将被舍去。
     */
    @Test
    void mySqrt() {
        BinarySearch binarySearch = new BinarySearch();
        Assertions.assertEquals(2, binarySearch.mySqrt(4));
        Assertions.assertEquals(2, binarySearch.mySqrt(8));
        Assertions.assertEquals(0, binarySearch.mySqrt(0));
        Assertions.assertEquals(1, binarySearch.mySqrt(1));
        Assertions.assertEquals(46339, binarySearch.mySqrt(2147395599));
        Assertions.assertEquals(46339, binarySearch.mySqrt(2147395599));
    }

    /**
     * 给你一个正整数 num 。如果 num 是一个完全平方数，则返回 true ，否则返回 false 。
     * 完全平方数 是一个可以写成某个整数的平方的整数。换句话说，它可以写成某个整数和自身的乘积。
     * 不能使用任何内置的库函数，如 sqrt 。
     * <p>
     * 示例 1：
     * <p>
     * 输入：num = 16
     * 输出：true
     * 解释：返回 true ，因为 4 * 4 = 16 且 4 是一个整数。
     * 示例 2：
     * <p>
     * 输入：num = 14
     * 输出：false
     * 解释：返回 false ，因为 3.742 * 3.742 = 14 但 3.742 不是一个整数。
     */
    @Test
    void isPerfectSquare() {
        BinarySearch binarySearch = new BinarySearch();
        Assertions.assertEquals(true, binarySearch.isPerfectSquare(16));
        Assertions.assertEquals(false, binarySearch.isPerfectSquare(14));
    }
}