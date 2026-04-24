package org.example.dsa.string;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class StrUtilTest {
    @Test
    void reverseString() {
        char[] c = new char[]{'h', 'e', 'l', 'l', 'o'};
        StrUtil.reverseString2(c);
        Assertions.assertArrayEquals(new char[]{'o', 'l', 'l', 'e', 'h'}, c);
    }

    /**
     * 给定一个字符串 s 和一个整数 k，从字符串开头算起，每计数至 2k 个字符，就反转这 2k 字符中的前 k 个字符。
     * 如果剩余字符少于 k 个，则将剩余字符全部反转。
     * 如果剩余字符小于 2k 但大于或等于 k 个，则反转前 k 个字符，其余字符保持原样。
     * <p>
     * 示例 1：
     * 输入：s = "abcdefg", k = 2
     * 输出："bacdfeg"
     * <p>
     * 示例 2：
     * 输入：s = "abcd", k = 2
     * 输出："bacd"
     */
    @Test
    void reverseStr() {
        Assertions.assertEquals("bacdfeg", StrUtil.reverseStr("abcdefg", 2));
        Assertions.assertEquals("abcd", StrUtil.reverseStr("bacd", 2));
    }

    /**
     * 给定一个字符串 s，它包含小写字母和数字字符，请编写一个函数，将字符串中的字母字符保持不变，而将每个数字字符替换为number。
     * <p>
     * 例如，对于输入字符串 "a1b2c3"，函数应该将其转换为 "anumberbnumbercnumber"。
     * 对于输入字符串 "a5b"，函数应该将其转换为 "anumberb"
     * 输入：一个字符串 s,s 仅包含小写字母和数字字符。
     * 输出：打印一个新的字符串，其中每个数字字符都被替换为了number
     * 样例输入：a1b2c3
     * 样例输出：anumberbnumbercnumber
     * 数据范围：1 <= s.length < 10000。
     */
    @Test
    void replaceNum() {
        Assertions.assertEquals("anumberbnumbercnumber", StrUtil.replaceNum("a1b2c3"));
    }

    /**
     * 给你一个字符串 s ，请你反转字符串中 单词 的顺序。
     * 单词 是由非空格字符组成的字符串。s 中使用至少一个空格将字符串中的 单词 分隔开。
     * 返回 单词 顺序颠倒且 单词 之间用单个空格连接的结果字符串。
     * 注意：输入字符串 s中可能会存在前导空格、尾随空格或者单词间的多个空格。返回的结果字符串中，单词间应当仅用单个空格分隔，且不包含任何额外的空格。
     * <p>
     * 示例 1：
     * 输入：s = "the sky is blue"
     * 输出："blue is sky the"
     * <p>
     * 示例 2：
     * 输入：s = "  hello world  "
     * 输出："world hello"
     * 解释：反转后的字符串中不能存在前导空格和尾随空格。
     * <p>
     * 示例 3：
     * 输入：s = "a good   example"
     * 输出："example good a"
     * 解释：如果两个单词间有多余的空格，反转后的字符串需要将单词间的空格减少到仅有一个。
     */
    @Test
    void reverseWords() {
        Assertions.assertEquals("blue is sky the", StrUtil.reverseWords("the sky is blue"));
        Assertions.assertEquals("world hello", StrUtil.reverseWords("  hello world  "));
        Assertions.assertEquals("example good a", StrUtil.reverseWords("a good   example"));
    }

    /**
     * 字符串的右旋转操作是把字符串尾部的若干个字符转移到字符串的前面。给定一个字符串 s 和一个正整数 k，
     * 请编写一个函数，将字符串中的后面 k 个字符移到字符串的前面，实现字符串的右旋转操作。
     * 例如，对于输入字符串 "abcdefg" 和整数 2，函数应该将其转换为 "fgabcde"。
     * 输入：输入共包含两行，第一行为一个正整数 k，代表右旋转的位数。第二行为字符串 s，代表需要旋转的字符串。
     * 输出：输出共一行，为进行了右旋转操作后的字符串。
     */
    @Test
    void rotateStr() {
        Assertions.assertEquals("fgabcde", StrUtil.rotateStr("abcdefg", 2));
    }

    /**
     * 给你两个字符串 haystack 和 needle ，请你在 haystack 字符串中找出 needle 字符串的第一个匹配项的下标（下标从 0 开始）。
     * 如果 needle 不是 haystack 的一部分，则返回  -1 。
     * <p>
     * 示例 1：
     * 输入：haystack = "sadbutsad", needle = "sad"
     * 输出：0
     * 解释："sad" 在下标 0 和 6 处匹配。
     * 第一个匹配项的下标是 0 ，所以返回 0 。
     * <p>
     * 示例 2：
     * 输入：haystack = "leetcode", needle = "leeto"
     * 输出：-1
     * 解释："leeto" 没有在 "leetcode" 中出现，所以返回 -1 。
     */
    @Test
    void findFirstSubStr() {
        Assertions.assertEquals(5, StrUtil.findFirstSubStr("sabutsad", "sad"));
        Assertions.assertEquals(-1, StrUtil.findFirstSubStr("leetcode", "leeto"));
    }

    /**
     * 给定一个非空的字符串 s ，检查是否可以通过由它的一个子串重复多次构成。
     * <p>
     * 示例 1:
     * 输入: s = "abab"
     * 输出: true
     * 解释: 可由子串 "ab" 重复两次构成。
     * <p>
     * 示例 2:
     * 输入: s = "aba"
     * 输出: false
     * <p>
     * 示例 3:
     * 输入: s = "abcabcabcabc"
     * 输出: true
     * 解释: 可由子串 "abc" 重复四次构成。 (或子串 "abcabc" 重复两次构成。)
     */
    @Test
    void repeatedSubstringPattern() {
        Assertions.assertTrue(StrUtil.repeatedSubstringPattern("abab"));
        Assertions.assertFalse(StrUtil.repeatedSubstringPattern("aba"));
        Assertions.assertTrue(StrUtil.repeatedSubstringPattern("abcabcabcabc"));
    }

    /**
     * 使用char数组实现一个StringBuffer的append功能
     */
    @Test
    void append() {
        Assertions.assertEquals("abc", StrUtil.append("ab", "c"));
    }

}