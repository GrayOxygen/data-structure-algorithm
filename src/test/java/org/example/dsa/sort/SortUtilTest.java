package org.example.dsa.sort;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SortUtilTest {
    /**
     * 实现归并排序*
     */
    @Test
    public void mergeSort() {
        int[] array = new int[]{1, 0, 5, 2, 6, 8};
        SortUtil.mergeSort(array);
        Assertions.assertArrayEquals(new int[]{0, 1, 2, 5, 6, 8}, array);
    }

    /**
     * 查找数组中的top k大的数和top k小的数
     */
    @Test
    void topK() {
        Assertions.assertArrayEquals(new Integer[]{9, 8, 7}, SortUtil.maxTopK(new int[]{1, 0, 5, 9, 7, 2, 6, 8}, 3));
        Assertions.assertArrayEquals(new Integer[]{0, 1, 2}, SortUtil.minTopK(new int[]{1, 0, 5, 9, 7, 2, 6, 8}, 3));
    }

    /**
     * 给你一个整数数组 nums 和一个整数 k ，请你返回其中出现频率前 k 高的元素。你可以按 任意顺序 返回答案。
     * <p>
     * 示例 1：
     * 输入：nums = [1,1,1,2,2,3], k = 2
     * 输出：[1,2]
     * <p>
     * 示例 2：
     * 输入：nums = [1], k = 1
     * 输出：[1]
     * <p>
     * 示例 3：
     * 输入：nums = [1,2,1,2,1,2,3,1,3,2], k = 2
     * 输出：[1,2]
     */
    @Test
    void topKFrequent() {
//        Assertions.assertArrayEquals(new int[]{1, 2}, SortUtil.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2));
//        Assertions.assertArrayEquals(new int[]{1}, SortUtil.topKFrequent(new int[]{1}, 1));
//        Assertions.assertArrayEquals(new int[]{1, 2}, SortUtil.topKFrequent(new int[]{1, 2, 1, 2, 1, 2, 3, 1, 3, 2}, 2));
//        Assertions.assertArrayEquals(new int[]{1, 2}, SortUtil.topKFrequent2(new int[]{1, 1, 1, 2, 2, 3}, 2));
//        Assertions.assertArrayEquals(new int[]{1}, SortUtil.topKFrequent2(new int[]{1}, 1));
        Assertions.assertArrayEquals(new int[]{1, 2}, SortUtil.topKFrequent2(new int[]{1, 2, 1, 2, 1, 2, 3, 1, 3, 2}, 2));
    }
}