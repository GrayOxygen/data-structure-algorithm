package org.example.dsa.hash;

import java.util.*;

public class HashUtil {
    /**
     * tc: O(n), sc: O(n)
     *
     * @param s
     * @param t
     * @return
     */
//    public static boolean isAnagram(String s, String t) {
//        if (s.length() != t.length()) return false;
//
//        Set<Character> chars = new HashSet<>();
//        for (Character c : s.toCharArray()) {
//            chars.add(c);
//        }
//        for (Character c : t.toCharArray()) {
//            if (!chars.contains(c)) {
//                return false;
//            }
//        }
//
//        return true;
//    }

    /**
     * tc: O(n), sc: O(n)
     *
     * @param s
     * @param t
     * @return
     */
    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        Map<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (char c : t.toCharArray()) {
            if (!map.containsKey(c)) return false;
            int count = map.getOrDefault(c, 0) - 1;
            if (count <= 0) {
                map.remove(c);
            } else {
                map.put(c, count);
            }
        }
        return map.isEmpty();
    }

    /**
     * 优化了空间复杂度
     * tc: O(n), sc: O(1)
     *
     * @param s
     * @param t
     * @return
     */
    public static boolean isAnagram2(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a'] += 1;
        }
        for (char c : t.toCharArray()) {
            count[c - 'a'] -= 1;
            if (count[c - 'a'] < 0) return false;
        }
        return true;
    }

    /**
     * tc: O(m+n), sc: O(m+n)
     * 最常见解法
     *
     * @param a1
     * @param a2
     * @return
     */
//    public static int[] intersection(int[] a1, int[] a2) {
//        Set<Integer> set = new HashSet<>();
//        Set<Integer> res = new HashSet<>();
//        for (int t : a1) {
//            set.add(t);
//        }
//        for (int t : a2) {
//            if (set.contains(t)) {
//                res.add(t);
//            }
//        }
//        int[] result = new int[res.size()];
//        int i = 0;
//        for (int t : res) {
//            result[i++] = t;
//        }
//        return result;
//    }

    /**
     * 排序 + 双指针法
     * 排序：O(n log n + m log m)
     * 双指针：O(n + m)
     * <p>
     * 👉 总体：
     * <p>
     * O(n log n + m log m)
     * 时间复杂度更低
     *
     * @param a1
     * @param a2
     * @return
     */
    public static int[] intersection(int[] a1, int[] a2) {
        Arrays.sort(a1);
        Arrays.sort(a2);
        int i = 0, j = 0;
        Set<Integer> set = new HashSet<>();
        while (i < a1.length && j < a2.length) {
            if (a1[i] == a2[j]) {
                set.add(a1[i]);
                i++;
                j++;
            } else if (a1[i] < a2[j]) {
                // 小于则不可能与a2后续元素再产生交集了
                i++;
            } else {
                j++;
            }
        }
        int[] res = new int[set.size()];
        int idx = 0;
        for (int t : set) res[idx++] = t;
        return res;
    }

    /**
     * tc: o(m+n), sc: o(m+n)
     *
     * @param a1
     * @param a2
     * @return
     */
    public static int[] intersection2(int[] a1, int[] a2) {
        Set<Integer> set = new HashSet<>();
        Set<Integer> resSet = new HashSet<>();
        for (int n : a1) {
            set.add(n);
        }
        for (int n : a2) {
            if (set.contains(n)) {
                resSet.add(n);
            }
        }
        int[] res = new int[resSet.size()];
        int idx = 0;
        Iterator<Integer> it = resSet.iterator();
        while (it.hasNext()) {
            res[idx++] = it.next();

        }
        return res;
    }

    /**
     * tc: O(n), sc: O(n)
     *
     * @param array
     * @param target
     * @return
     */
    public static int[] twoSum(int[] array, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < array.length; i++) {
            int diff = target - array[i];
            if (map.containsKey(diff)) return new int[]{map.get(diff), i};
            if (!map.containsKey(array[i])) map.put(array[i], i);
        }
        return new int[2];
    }

    /**
     * tc: O(n*n), sc: O(n*n)
     * 划分为两组，两组内部和，呈现负数关系
     *
     * @param a1
     * @param a2
     * @param a3
     * @param a4
     * @return
     */
    public static int fourSumCount(int[] a1, int[] a2, int[] a3, int[] a4) {
        Map<Integer, Integer> map = new HashMap<>();
        int res = 0;
        for (int t : a1) {
            for (int r : a2) {
                map.put(t + r, map.getOrDefault(t + r, 0) + 1);
            }
        }
        for (int t : a3) {
            for (int r : a4) {
                if (map.containsKey(-t - r)) {
                    res += map.get(-t - r);
                }
            }
        }
        return res;
    }

    public static boolean isHappy(int n) {
        Set<Integer> memo = new HashSet<>();
        return isHappyTrack(n, memo);
    }

    public static boolean isHappyTrack(int n, Set<Integer> memo) {
        if (n == 1) return true;
        int sum = 0;
        for (char numChar : (n + "").toCharArray()) {
            int num = numChar - '0';
            sum += num * num;
        }
        if (memo.contains(sum)) return false;
        memo.add(sum);
        return isHappyTrack(sum, memo);
    }

    public static boolean isHappy2(int n) {
        Set<Integer> occured = new HashSet<>();
        while (true) {
            int sum = 0;
            while (n > 0) {
                sum += (n % 10) * (n % 10);
                n = n / 10;
            }

            if (occured.contains(sum)) return false;
            n = sum;
            if (sum == 1) return true;
            occured.add(sum);
        }
    }


    /**
     * tc: O(m+n), sc: O(n)
     * 如果只包含小写字母，那么key可以用x - 'a'，即一个26长度的数组即可，改善了sc
     *
     * @param ransomNote
     * @param magazine
     * @return
     */
//    public static boolean canConstruct(String ransomNote, String magazine) {
//        Map<Character, Integer> map = new HashMap<>();
//        for (Character c : magazine.toCharArray()) {
//            map.put(c, map.getOrDefault(c, 0) + 1);
//        }
//        for (Character c : ransomNote.toCharArray()) {
//            if (!map.containsKey(c) || map.getOrDefault(c, 0) <= 0) {
//                return false;
//            }
//            map.put(c, map.get(c) - 1);
//        }
//        return true;
//    }

    /**
     * tc: O(m+n), sc: O(1)
     *
     * @param ransomNote
     * @param magazine
     * @return
     */
    public static boolean canConstruct(String ransomNote, String magazine) {
        int[] mapping = new int[26];
        for (char c : magazine.toCharArray()) {
            mapping[c - 'a']++;
        }
        for (char c : ransomNote.toCharArray()) {
            mapping[c - 'a']--;
            if (mapping[c - 'a'] < 0) return false;
        }
        return true;
    }

    /**
     * 排序 + 双指针
     * tc: O(n*n), 空间复杂度：O(logn)，其中 n 是数组的长度。空间复杂度主要取决于排序额外使用的空间。
     * 此外排序修改了输入数组 nums，实际情况中不一定允许，因此也可以看成使用了一个额外的数组存储了数组 nums 的副本并排序，空间复杂度为 O(n)。
     *
     * @param nums
     * @return
     */
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {
            // 跳过重复的数
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1, right = n - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // 跳过重复的数
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;

                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return res;
    }


    public static List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;

        for (int i = 0; i < n - 3; i++) {
            // 去重复
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            for (int j = i + 1; j < n - 2; j++) {
                // 去重复
                if (j > 0 && nums[j] == nums[j - 1]) continue;

                int left = j + 1, right = n - 1;
                while (left < right) {
                    int sum = nums[i] + nums[j] + nums[left] + nums[right];
                    if (sum == 0) {
                        res.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        while (left < right && nums[left] == nums[left + 1]) left++;
                        while (left < right && nums[left] == nums[right - 1]) right--;
                        left++;
                        right--;
                    } else if (sum < 0) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }
        return res;
    }

    /**
     * 首先，用map能实现
     * tc: o(n)
     *
     * @param str
     * @return
     */
    public static int firstNonRepeatChar(String str) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (int i = 0; i < str.length(); i++) {
            if (map.get(str.charAt(i)) == 1) {
                return i;
            }
        }
        return -1;
    }

    /**
     * 接着，如果字符是 ASCII，能不能不用 HashMap？
     */
    public static int firstNonRepeatChar2(String str) {
        int[] count = new int[128];
        for (char c : str.toCharArray()) count[c]++;

        for (int i = 0; i < str.length(); i++) {
            if (count[str.charAt(i)] == 1) return i;
        }
        return -1;
    }

    /**
     * 然后，看看能否仅用一次遍历解决
     */
    public static int firstNonRepeatChar3(String str) {
        Queue<Integer> queue = new LinkedList<>();
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            // 先统计
            map.put(str.charAt(i), map.getOrDefault(str.charAt(i), 0) + 1);
            queue.offer(i);
            while (!queue.isEmpty() && map.get(str.charAt(queue.peek())) > 1) {
                queue.poll();
            }
        }
        // 再下结论
        return queue.isEmpty() ? -1 : queue.peek();
    }

    /**
     * tc: o(n)
     *
     * @param str
     * @return
     */
    public static int longestSubWihtoutRepeat(String str) {
        Set<Character> used = new HashSet<>();
        int left = 0, right = 0;
        int len = 0;
        while (right < str.length()) {
            char c = str.charAt(right);
            // 遇到重复，左边则向右移
            while (used.contains(c)) {
                used.remove(str.charAt(left));
                left++;
            }

            used.add(c);
            len = Math.max(len, right - left + 1);
            right++;
        }
        return len;
    }
}