package org.example.dsa.hash;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class HashUtilTest {
    /**
     * 给定两个字符串 s 和 t ，编写一个函数来判断 t 是否是 s 的 字母异位词。假设都是小写字母。
     * <p>
     * 示例 1:
     * 输入: s = "anagram", t = "nagaram"
     * 输出: true
     * <p
     * 示例 2:
     * 输入: s = "rat", t = "car"
     * 输出: false
     */
    @Test
    void isAnagram() {
        Assertions.assertTrue(HashUtil.isAnagram("anagram", "nagaram"));
        Assertions.assertFalse(HashUtil.isAnagram("rat", "car"));
        Assertions.assertFalse(HashUtil.isAnagram("aacc", "aacd"));
        Assertions.assertFalse(HashUtil.isAnagram2("aacc", "aacd"));
    }

    /**
     * 给定两个数组 nums1 和 nums2 ，返回 它们的 交集 。输出结果中的每个元素一定是 唯一 的。我们可以 不考虑输出结果的顺序 。
     * <p>
     * 示例 1：
     * 输入：nums1 = [1,2,2,1], nums2 = [2,2]
     * 输出：[2]
     * <p>
     * 示例 2：
     * 输入：nums1 = [4,9,5], nums2 = [9,4,9,8,4]
     * 输出：[9,4]
     * 解释：[4,9] 也是可通过的
     */
    @Test
    void intersection() {
        Assertions.assertArrayEquals(new int[]{2}, HashUtil.intersection(new int[]{1, 2, 2, 1}, new int[]{2, 2}));
        Assertions.assertArrayEquals(new int[]{4, 9}, HashUtil.intersection(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4}));
        Assertions.assertArrayEquals(new int[]{4, 9}, HashUtil.intersection2(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4}));
    }

    /**
     * 给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出 和为目标值 target  的那 两个 整数，并返回它们的数组下标。
     * 你可以假设每种输入只会对应一个答案，并且你不能使用两次相同的元素。
     * 你可以按任意顺序返回答案。
     * <p>
     * 示例 1：
     * 输入：nums = [2,7,11,15], target = 9
     * 输出：[0,1]
     * 解释：因为 nums[0] + nums[1] == 9 ，返回 [0, 1] 。
     * <p>
     * 示例 2：
     * 输入：nums = [3,2,4], target = 6
     * 输出：[1,2]
     */
    @Test
    void twoSum() {
        Assertions.assertArrayEquals(new int[]{0, 1}, HashUtil.twoSum(new int[]{2, 7, 11, 15}, 9));
        Assertions.assertArrayEquals(new int[]{1, 2}, HashUtil.twoSum(new int[]{3, 2, 4}, 6));
        Assertions.assertArrayEquals(new int[]{0, 1}, HashUtil.twoSum(new int[]{3, 3}, 6));
    }

    /**
     * 给你四个整数数组 nums1、nums2、nums3 和 nums4 ，数组长度都是 n ，请你计算有多少个元组 (i, j, k, l) 能满足：
     * 0 <= i, j, k, l < n
     * nums1[i] + nums2[j] + nums3[k] + nums4[l] == 0
     * <p>
     * 示例 1：
     * 输入：nums1 = [1,2], nums2 = [-2,-1], nums3 = [-1,2], nums4 = [0,2]
     * 输出：2
     * 解释：
     * 两个元组如下：
     * 1. (0, 0, 0, 1) -> nums1[0] + nums2[0] + nums3[0] + nums4[1] = 1 + (-2) + (-1) + 2 = 0
     * 2. (1, 1, 0, 0) -> nums1[1] + nums2[1] + nums3[0] + nums4[0] = 2 + (-1) + (-1) + 0 = 0
     * <p>
     * 示例 2：
     * 输入：nums1 = [0], nums2 = [0], nums3 = [0], nums4 = [0]
     * 输出：1
     */
    @Test
    void fourSumCount() {
        Assertions.assertEquals(2, HashUtil.fourSumCount(new int[]{1, 2}, new int[]{-2, -1}, new int[]{-1, 2}, new int[]{0, 2}));
    }


    /**
     * 给你一个整数数组 nums ，判断是否存在三元组 [nums[i], nums[j], nums[k]] 满足 i != j、i != k 且 j != k ，
     * 同时还满足 nums[i] + nums[j] + nums[k] == 0 。请你返回所有和为 0 且不重复的三元组。
     * 注意：答案中不可以包含重复的三元组。
     * <p>
     * 示例 1：
     * 输入：nums = [-1,0,1,2,-1,-4]
     * 输出：[[-1,-1,2],[-1,0,1]]
     * 解释：
     * nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0 。
     * nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0 。
     * nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0 。
     * 不同的三元组是 [-1,0,1] 和 [-1,-1,2] 。
     * 注意，输出的顺序和三元组的顺序并不重要。
     * <p>
     * 示例 2：
     * 输入：nums = [0,1,1]
     * 输出：[]
     * 解释：唯一可能的三元组和不为 0 。
     */
    @Test
    void threeSum() {
        int[] nums = {-1, 0, 1, 2, -1, -4};
        List<List<Integer>> result = HashUtil.threeSum(nums);

        Set<List<Integer>> expected = new HashSet<>();
        expected.add(Arrays.asList(-1, -1, 2));
        expected.add(Arrays.asList(-1, 0, 1));

        // 转换结果为 Set，保证比较时不受顺序影响
        Set<List<Integer>> actual = new HashSet<>(result);

        Assertions.assertEquals(expected, actual);
    }

    /**
     * 给你一个由 n 个整数组成的数组 nums ，和一个目标值 target 。请你找出并返回满足下述全部条件且不重复的四元组
     * [nums[a], nums[b], nums[c], nums[d]] （若两个四元组元素一一对应，则认为两个四元组重复）：
     * 0 <= a, b, c, d < n
     * a、b、c 和 d 互不相同
     * nums[a] + nums[b] + nums[c] + nums[d] == target
     * 你可以按 任意顺序 返回答案 。
     * <p>
     * 示例 1：
     * 输入：nums = [1,0,-1,0,-2,2], target = 0
     * 输出：[[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
     * <p>
     * 示例 2：
     * 输入：nums = [2,2,2,2,2], target = 8
     * 输出：[[2,2,2,2]]
     */
    @Test
    void fourSum() {
        int[] nums = {1, 0, -1, 0, -2, 2};
        List<List<Integer>> result = HashUtil.fourSum(nums, 0);

        Set<List<Integer>> expected = new HashSet<>();
        expected.add(Arrays.asList(-2, -1, 1, 2));
        expected.add(Arrays.asList(-2, 0, 0, 2));
        expected.add(Arrays.asList(-1, 0, 0, 1));

        Set<List<Integer>> actual = new HashSet<>(result);

        Assertions.assertEquals(expected, actual);
    }

    /**
     * 编写一个算法来判断一个数 n 是不是快乐数。
     * 「快乐数」 定义为：
     * 对于一个正整数，每一次将该数替换为它每个位置上的数字的平方和。
     * 然后重复这个过程直到这个数变为 1，也可能是 无限循环 但始终变不到 1。
     * 如果这个过程 结果为 1，那么这个数就是快乐数。
     * 如果 n 是 快乐数 就返回 true ；不是，则返回 false 。
     * <p>
     * 示例 1：
     * 输入：n = 19
     * 输出：true
     * 解释：
     * 1^2 + 9^2 = 82
     * 8^2 + 2^2 = 68
     * 6^2 + 8^2 = 100
     * 1^2 + 0^2 + 0^2 = 1
     * <p>
     * 示例 2：
     * 输入：n = 2
     * 输出：false
     */
    @Test
    void isHappy() {
        Assertions.assertTrue(HashUtil.isHappy(19));
        Assertions.assertFalse(HashUtil.isHappy(2));
        Assertions.assertTrue(HashUtil.isHappy2(19));
        Assertions.assertFalse(HashUtil.isHappy2(2));
    }

    /**
     * 给你两个字符串：ransomNote 和 magazine ，判断 ransomNote 能不能由 magazine 里面的字符构成。
     * 如果可以，返回 true ；否则返回 false 。
     * magazine 中的每个字符只能在 ransomNote 中使用一次。
     * ransomNote 和 magazine 由小写英文字母组成
     *
     * <p>
     * 示例 1：
     * 输入：ransomNote = "a", magazine = "b"
     * 输出：false
     * <p>
     * 示例 2：
     * 输入：ransomNote = "aa", magazine = "ab"
     * 输出：false
     * <p>
     * 示例 3：
     * 输入：ransomNote = "aa", magazine = "aab"
     * 输出：true
     */
    @Test
    void canConstruct() {
        Assertions.assertFalse(HashUtil.canConstruct("a", "b"));
        Assertions.assertFalse(HashUtil.canConstruct("aa", "ab"));
        Assertions.assertTrue(HashUtil.canConstruct("aa", "aab"));
    }

    /**
     * First Non-Repeating Character
     * 返回字符串中非重复字符第一次出现的位置
     * <p>
     * 掌握：用map实现，不用map实现，仅用一次遍历实现
     */
    @Test
    void firstNonRepeatChar() {
        Assertions.assertEquals(0, HashUtil.firstNonRepeatChar("leetcode"));
        Assertions.assertEquals(2, HashUtil.firstNonRepeatChar("loveleetcode"));
        Assertions.assertEquals(-1, HashUtil.firstNonRepeatChar("aabb"));
        Assertions.assertEquals(0, HashUtil.firstNonRepeatChar2("leetcode"));
        Assertions.assertEquals(2, HashUtil.firstNonRepeatChar2("loveleetcode"));
        Assertions.assertEquals(-1, HashUtil.firstNonRepeatChar2("aabb"));
        Assertions.assertEquals(0, HashUtil.firstNonRepeatChar3("leetcode"));
        Assertions.assertEquals(2, HashUtil.firstNonRepeatChar3("loveleetcode"));
        Assertions.assertEquals(-1, HashUtil.firstNonRepeatChar3("aabb"));
    }

    /**
     * Longest Substring Without Repeating Characters
     * <p>
     * 给你一个字符串 s：
     * <p>
     * 👉 找到 最长不含重复字符的子串长度
     * <p>
     * "abcabcbb" → 3   ("abc")
     * "bbbbb"    → 1   ("b")
     * "pwwkew"   → 3   ("wke")
     */
    @Test
    void longestSubWihtoutRepeat() {
        Assertions.assertEquals(3, HashUtil.longestSubWihtoutRepeat("abcabcbb"));
        Assertions.assertEquals(1, HashUtil.longestSubWihtoutRepeat("bbbbb"));
        Assertions.assertEquals(3, HashUtil.longestSubWihtoutRepeat("pwwkew"));
        Assertions.assertEquals(3, HashUtil.longestSubWihtoutRepeat("dvdf"));
    }
}