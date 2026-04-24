package org.example.dsa.array;

import java.util.*;

/**
 * two pointers (The left pointer moves slowly while the right pointer moves quickly)
 * <p>
 * slide window (The left pointer discards an element, while the right pointer expands the window)
 * 核心点在于两个指针负责的标记功能要清楚，如通常是一个遍历数组元素，一个用于记录特定位置
 */
public class ArrayUtil {


    /**
     * time complexity: O(n), space complexity: O(1)
     * left表示新数组尾部（相同则保留，不同则删除），right负责遍历
     *
     * @param nums
     * @param target
     * @return
     */
    public int removeDuplicates(int[] nums, int target) {
        int i = 0, j = 0;
        for (; j < nums.length; j++) {
            if (nums[j] != target) nums[i++] = nums[j];
        }
        return i;
    }

    /**
     * 关键是看双指针含义：
     * left表示上一次重复的数字，right遍历数组，每次不同时，就替换
     *
     * @param nums
     * @return
     */
    public static int removeDuplicates2(int[] nums) {// 0, 0, 1, 1, 1, 2, 2, 3, 3, 4
        int i = 0, j = 0;
        for (; j < nums.length; j++) {
            if (nums[i] != nums[j]) {
                nums[++i] = nums[j];
            }
        }
        return i + 1;
    }

    /**
     * 原地修改元素
     * 双指针逻辑：
     * 一个遍历元素，一个保存被替换的位置（第一个0的下标）
     *
     * @param nums
     * @return
     */
    public int[] moveZeroes(int[] nums) {
        int i = 0, j = 0;
        for (; j < nums.length; j++) {
            if (nums[j] != 0 && nums[i] == 0) {
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i++] = temp;
            }
        }
        return nums;
    }

    /**
     * two pointers here, tc: O(n), sc: O(n)
     * 一个指针指向正数，一个指正指负数
     *
     * @param nums
     * @return
     */
    public int[] sortedSquares(int[] nums) {
        int left = 0, right = nums.length - 1, index = nums.length - 1;
        int[] arr = new int[nums.length];
        while (left <= right) {
            int l = (int) Math.pow(nums[left], 2);
            int r = (int) Math.pow(nums[right], 2);
            arr[index--] = Math.max(l, r);
            if (r > l) {
                right--;
            } else {
                left++;
            }
        }
        return arr;
    }

//    int leftStartIndex = 0;
//    int rightStartIndex = nums.length - 1;
//    int[] newNums = new int[nums.length];
//    int i = nums.length - 1;
//        while (i >= 0 && leftStartIndex <= nums.length - 1 && rightStartIndex >= 0) {
//        if (nums[rightStartIndex] * nums[rightStartIndex] >= nums[leftStartIndex] * nums[leftStartIndex]) {
//            newNums[i--] = nums[rightStartIndex] * nums[rightStartIndex];
//            rightStartIndex--;
//        } else {
//            newNums[i--] = nums[leftStartIndex] * nums[leftStartIndex];
//            leftStartIndex++;
//        }
//    }
//
//        return newNums;

    /**
     * time complexity: O(n), space complexity: O(1)
     * 两个指针直接遍历元素，主要是过滤掉#
     *
     * @param s
     * @param t
     * @return
     */
    public boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1, j = t.length() - 1;
        int skipS = 0, skipT = 0;
        // 双层循环找下一个可比较的字符
        while (i >= 0 || j >= 0) {
            while (i >= 0) {
                if (s.charAt(i) == '#') {
                    skipS++;
                } else if (skipS > 0) {
                    skipS--;
                } else {
                    break;
                }
                i--;
            }

            while (j >= 0) {
                if (t.charAt(j) == '#') {
                    skipT++;
                } else if (skipT > 0) {
                    skipT--;
                } else {
                    break;
                }
                j--;
            }
            if (i < 0 && j < 0) return true;// 都遍历完
            if (i < 0 || j < 0) return false;// 一个遍历完，另一个没有
            if (s.charAt(i) != t.charAt(j)) return false;// 当前字符比较
            i--;
            j--;
        }
        return true;
    }

    /**
     * 这类直接遍历却中间存在某种“识别符号的规则”的都适合用stack
     * tc一样o(n)，但空间复杂度o(n+m)比双指针法高
     *
     * @param s
     * @param t
     * @return
     */
    public boolean backspaceCompareStack(String s, String t) {
        Deque<Character> stackS = new ArrayDeque<>();
        Deque<Character> stackT = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '#') {
                if (!stackS.isEmpty()) {
                    stackS.pop();
                }
            } else {
                stackS.push(c);
            }
        }
        for (char c : t.toCharArray()) {
            if (c == '#') {
                if (!stackT.isEmpty()) {
                    stackT.pop();
                }
            } else {
                stackT.push(c);
            }
        }
        while (!stackS.isEmpty() && !stackT.isEmpty()) {
            if (stackS.pop() != stackT.pop()) return false;
        }
        return stackS.isEmpty() && stackT.isEmpty();
    }

/**
 * tc: O(n*n), sc: O(1)
 *
 * @param nums
 * @return
 */
//    public int[] moveOddEven(int[] nums) {
//        int j = 0;
//        for (int i = 0; i <= nums.length - 1; i++) {
//            if (nums[i] % 2 == 1) {
//                int temp = nums[i];
//                for (int k = i; k >= j + 1; k--) {
//                    nums[k] = nums[k - 1];
//                }
//                nums[j] = temp;
//                j++;
//            }
//        }
//        return nums;
//    }

    /**
     * tc: O(n), sc: O(n)
     * 这里肯定是一个指针处理偶数，一个处理奇数，分两边遍历也可以；或
     * 依次将原数组的奇数先加到新数组中，然后处理偶数 (tc:o(n), sc:o(n))
     *
     * @param nums
     * @return
     */
    public int[] moveOddEven(int[] nums) {
        int idx = 0;
        int[] array = new int[nums.length];
        for (int num : nums) {
            if ((num & 1) == 1) array[idx++] = num;
        }
        for (int num : nums) {
            if ((num & 1) == 0) array[idx++] = num;
        }
        return array;
    }

    /**
     * 牺牲tc: o(n*n)，实现sc: o(1)
     *
     * @return
     */
    public int[] moveOddEven2(int[] nums) {
        // i表示奇数序列的尾部
        int i = 0, j = 0;
        int[] arr = new int[nums.length];
        for (; j < nums.length; j++) {
            // 遇到奇数时
            if ((nums[j] & 1) == 1) {
                int idx = j;
                // 奇数前移到偶数最前
                while (idx > i) {
                    int temp = nums[idx];
                    nums[idx] = nums[idx - 1];
                    nums[idx - 1] = temp;
                    idx--;
                }
                i++;
            }
        }
        return nums;
    }

/**
 * slide window: the right pointer expands the window, and the left pointer contracts the window
 * tc: O(n), sc: O(1)
 *
 * @param nums
 * @param target
 * @return
 */
//    public int minSubArrayLen(int[] nums, int target) {
//        if (nums.length < 1) {
//            return 0;
//        }
//        int left = 0;
//        int total = 0;
//        int len = nums.length + 1;
//        for (int right = 0; right < nums.length; right++) {
//            total += nums[right];
//            // tc: O(1) because each execution is at most n times, rather than n times every time
//            while (total >= target) {
//                len = Math.min(len, right - left + 1);
//                total -= nums[left];
//                left++;
//            }
//        }
//        return len > nums.length ? 0 : len;
//    }


    /**
     * prefix: sum一定是升序，那么当前total和total - target在sum中的位置差就是序列长度，另外，prefixSum给个初始值即可
     * tc: O(n), sc: n(n)
     * 题目给了一个“隐藏但关键的条件”： nums 中全是正整数
     * <p>
     * 这就构成了滑动窗口***非常常见的条件！！！
     * •	右指针右移 → sum 只会增大
     * •	左指针右移 → sum 只会减小
     * tc: o(n)
     *
     * @param nums
     * @param target
     * @return
     */
    public int minSubArrayLen(int[] nums, int target) {
        int i = 0, j = 0, sum = 0, minLen = Integer.MAX_VALUE;
        for (; i < nums.length; i++) {
            sum += nums[i];
            // 一旦找到了一个范围[a,...,c,...,d,...,b]，那么子范围内
            // 只会出现[c,b], [d,b]符合要求，不可能出现[c,d]符合条件的情况
            // 也就是说找到子范围内的c点，就是下一个可能更小范围的起点
            while (sum >= target) {
                minLen = Math.min(minLen, j - i + 1);
                sum -= nums[i++];
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

    /**
     * 这种方式tc为o(n^2)，因为j一直没被重置，但是考虑到正整数做滑动窗口的特性：
     * 右变指针向往移动变大，左边指针向右移动变小，
     * 那么就可以动态修改两边的窗口的边界
     *
     * @param nums
     * @param target
     * @return
     */
    public int minSubArrayLen2(int[] nums, int target) {
        int i = 0, j = 0, minLen = Integer.MAX_VALUE;
        for (; i < nums.length; i++) {
            int sum = nums[i];
            for (; j < nums.length; j++) {
                if (sum >= target) {
                    break;
                }
                sum += nums[j];
            }
            if (sum >= target) {
                minLen = Math.min(minLen, j - i + 1);
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

//    int left = 0, right = 0, sum = 0, len = Integer.MAX_VALUE;
//        for (; right < nums.length; right++) {
//        sum += nums[right];
//        while (sum >= target) {
//            len = Math.min(len, right - left + 1);
//            sum -= nums[left++];
//        }
//    }
//        return len == Integer.MAX_VALUE ? 0 : len;

// bitmap解法：如果只是选出几个数满足sum>=target，那么就用bitmap，因为不关心子数组的连续性
// 新数组下标表示数字大小，存储的值表示数字的个数，从尾部遍历依次减去一个数字，直到sum<=0，记录最小个数即为最终结果
//    int[] array = new int[target];
//    int i = nums.length, count = 0;
//        for (int n : nums) {
//        if (n >= target) return 1;
//        else array[n] += 1;
//    }
//
//        while (i >= 0) {
//        if (array[i] > 0) {
//            count++;
//            target -= i;
//            array[i] -= 1;
//        }
//        if (array[i] <= 0) i--;
//    }
//        return count;

    /**
     * The main focus is on the occurrence of total - target in the prefixSum on the left,
     * which can form a subsequence that meets the requirements
     * <p>
     * tc: O(n), sc: O(n)
     * 下面解法只适用于正整数数组，如果有负数，则右移动不会变大，要换前缀和的思路
     *
     * @param nums
     * @param target
     * @return
     */
    public int countSubArray(int[] nums, int target) {
        int left = 0, right = 0, n = 0, sum = 0;
        for (; right < nums.length; right++) {
            sum += nums[right];
            while (sum > target) {
                sum -= nums[left++];
            }
            if (sum == target) n++;
        }
        return n;
    }

    /**
     * 前缀和解法，适用于负数的情况
     *
     * @param nums
     * @param target
     * @return
     */
    public int countSubArray2(int[] nums, int target) {
        Map<Integer, Integer> preSumMap = new HashMap<>();
        preSumMap.put(0, 1);
        int sum = 0, count = 0;
        for (int n : nums) {
            sum += n;
            count += preSumMap.getOrDefault(sum - target, 0);
            preSumMap.put(sum, preSumMap.getOrDefault(sum, 0) + 1);
        }
        return count;
    }

/**
 * prefix + binary search (sum value is in ascending order)
 * tc: O(nlogn) ( > O(n) ), sc: O(n) (array length)
 *
 * @param nums
 * @param target
 * @return
 */
//    public int minSubArrayLen(int[] nums, int target) {
//        if (nums.length < 1) {
//            return 0;
//        }
//        int[] sum = new int[nums.length + 1];
//        for (int i = 0; i < nums.length; i++) {
//            sum[i + 1] = sum[i] + nums[i];
//        }
// sum[j] >= sum[i] + target (j>=i) find the lowerest j
//        int len = nums.length + 1;
//        for (int i = 0; i < nums.length; i++) {
//            int bound = lowerBound(sum, i + 1, sum.length - 1, target + sum[i]);
//            if (bound != -1) {
//                len = Math.min(len, bound - i);
//            }
//        }
//        return len > nums.length - 1 ? 0 : len;
//    }
//
//    public int lowerBound(int[] nums, int left, int right, int target) {
//        while (left <= right) {
//            int mid = left + ((right - left) >> 1);
//            if (nums[mid] >= target) {
//                right = mid - 1;
//            } else {
//                left = mid + 1;
//            }
//        }
//        return left > nums.length - 1 ? -1 : left;
//    }

    /**
     * tc: O(n), sc: O(k)
     * 左边只在无重复数字再移动，才能覆盖所有情况，内层left因为在程序过程中，最多只会执行不超过n次
     *
     * @param nums
     * @return
     */
    public int maxNotDuplicateArrayLen(int[] nums) {
        int left = 0, right = 0, maxLen = 0;
        HashMap<Integer, Integer> map = new HashMap<>();// 记录最后出现位置，用来跳跃left
        for (; right < nums.length; right++) {
            if (map.containsKey(nums[right])) {// 后面再出现left前重复的，直接忽略
                left = Math.max(left, map.getOrDefault(nums[right], 0) + 1);
            }
            map.put(nums[right], right);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
//    int left = 0, right = 0, maxLen = 0;
//    Set<Integer> set = new HashSet<>();
//        for (; right < nums.length; right++) {
//        while (set.contains(nums[right])) {
//            set.remove(nums[left]);
//            left++;
//        }
//        set.add(nums[right]);
//        maxLen = Math.max(maxLen, right - left + 1);
//    }
//        return maxLen;

    /**
     * 最佳解法
     *
     * @param nums
     * @return
     */
    public int maxNotDuplicateArrayLen2(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        Map<Integer, Integer> lastIndex = new HashMap<>();
        int left = 0, right = 0, maxLen = 0;

        for (; right < nums.length; right++) {
            if (lastIndex.containsKey(nums[right])) {
                left = Math.max(left, lastIndex.get(nums[right]) + 1);
            } else {
                lastIndex.put(nums[right], right);
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    /**
     * sliding window
     *
     * @param fruits
     * @return
     */
    public int totalFruit(int[] fruits) {
        int left = 0, right = 0, maxLen = 0;
        Map<Integer, Integer> map = new HashMap<>();// 记录出现的次数
        for (; right < fruits.length; right++) {
            map.put(fruits[right], map.getOrDefault(fruits[right], 0) + 1);
            if (map.size() > 2) {
                map.put(fruits[left], map.getOrDefault(fruits[left], 0) - 1);
                if (map.getOrDefault(fruits[left], 0) <= 0) map.remove(fruits[left]);
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    // slide window: 缩小窗口时，要缩小到最小的宽度
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) return "";

        // 满足字符的个数
        int have = 0;
        int left = 0, right = 0;
        int start = 0, minLen = Integer.MAX_VALUE;

        // 字符频次
        Map<Character, Integer> need = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();
        for (char c : t.toCharArray()) need.put(c, need.getOrDefault(c, 0) + 1);

        for (; right < s.length(); right++) {
            char c = s.charAt(right);
            window.put(c, window.getOrDefault(c, 0) + 1);
            if (need.containsKey(c) && window.get(c).intValue() == need.get(c).intValue()) {
                have++;
            }

            // 关键：开始收缩
            while (have == need.size()) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);
                window.put(leftChar, window.get(leftChar) - 1);

                if (need.containsKey(leftChar) && window.get(leftChar) < need.get(leftChar)) {
                    have--;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }


/**
 * 基本思路(从填数据的行动线来看)：
 * 根据不同的方向，来填充完当前行或列指定个数的元素，然后转换方向，直到处理完
 * 稍微有点繁琐
 *     1  2  3  4
 *     12 13 14 5
 *     11 16 15 6
 *     10 9  8  7
 * @param n
 * @return
 */
//    public int[][] generateMatrix(int n) {
//        int[][] res = new int[n][n];
//        if (n <= 1) {
//            res[0][0] = 1;
//            return res;
//        }
//        // direction, the numbers of every row or column
//        boolean horizontal = true;
//        Map<Integer, Integer> map = new HashMap<>();
//        for (int i = 0; i < n - 1; i++) {
//            if (i == 0) {
//                map.put(n - i, 3);
//            } else {
//                map.put(n - i, 2);
//            }
//        }
//
//        // change direction every two times
//        int changeDirection = 0;
//        boolean asc = true;
//        int lastRow = 0;
//        int lastColumn = 0;
//        int currentValue = 0;
//        int currentWidth = n;
//        int lastWidth = n;
//        while (map.size() > 0) {
//            if (horizontal) {
//                res[lastRow][lastColumn] = currentValue + 1;
//
//                currentWidth--;
//                if (currentWidth <= 0) {
//                    if (map.getOrDefault(lastWidth, 0) > 0) {
//                        map.put(lastWidth, map.get(lastWidth) - 1);
//                    }
//                    changeDirection++;
//                    horizontal = !horizontal;
//                    if (map.getOrDefault(lastWidth, 0) <= 0) {
//                        map.remove(lastWidth);
//                        currentWidth = lastWidth - 1;
//                        lastWidth = currentWidth;
//                    } else {
//                        currentWidth = lastWidth;
//                    }
//
//                    if (changeDirection > 0 && changeDirection % 2 == 0) {
//                        asc = !asc;
//                    }
//                }
//
//                if (currentWidth > 0) {
//                    lastColumn = lastColumn + (asc ? 1 : -1);
//                    currentValue++;
//                }
//                continue;
//            }
//
//            if (!horizontal) {
//                res[lastRow][lastColumn] = currentValue + 1;
//
//                currentWidth--;
//                if (currentWidth <= 0) {
//                    if (map.getOrDefault(lastWidth, 0) > 0) {
//                        map.put(lastWidth, map.get(lastWidth) - 1);
//                    }
//                    changeDirection++;
//                    horizontal = !horizontal;
//                    if (map.getOrDefault(lastWidth, 0) <= 0) {
//                        map.remove(lastWidth);
//                        currentWidth = lastWidth - 1;
//                        lastWidth = currentWidth;
//                    } else {
//                        currentWidth = lastWidth;
//                    }
//
//                    if (changeDirection > 0 && changeDirection % 2 == 0) {
//                        asc = !asc;
//                    }
//                }
//
//                if (currentWidth > 0) {
//                    lastRow = lastRow + (asc ? 1 : -1);
//                    currentValue++;
//                }
//            }
//        }
//
//        return res;
//    }

    /**
     * 思路1：判断好转向和终点
     * <p>
     * 1  2  3  4
     * 12 13 14 5
     * 11 16 15 6
     * 10 9  8  7
     *
     * @param n
     * @return
     */
    public int[][] generateMatrix(int n) {
        int[][] arr = new int[n][n];
        Set<Integer> forbidRow = new HashSet<>();
        Set<Integer> forbidColumn = new HashSet<>();
        forbidRow.add(-1);
        forbidRow.add(n);
        forbidColumn.add(-1);
        forbidColumn.add(n);
        int i = 0, j = 0, num = 0;
        int direct = 0;// 0 right 1 down 2 left 3 up
        while (num < n * n) {
            arr[i][j] = ++num;
            if (direct == 0) {
                if (forbidColumn.contains(j + 1)) {// change direction
                    direct = (direct + 1) % 4;
                    forbidRow.add(i);
                    i++;
                } else {// move index
                    j++;
                }
            } else if (direct == 1) {
                if (forbidRow.contains(i + 1)) {
                    direct = (direct + 1) % 4;
                    forbidColumn.add(j);
                    j--;
                } else {
                    i++;
                }
            } else if (direct == 2) {
                if (forbidColumn.contains(j - 1)) {
                    direct = (direct + 1) % 4;
                    forbidRow.add(i);
                    i--;
                } else {
                    j--;
                }
            } else if (direct == 3) {
                if (forbidRow.contains(i - 1)) {
                    direct = (direct + 1) % 4;
                    forbidColumn.add(j);
                    j++;
                } else {
                    i--;
                }
            }
        }
        return arr;
    }

    /**
     * 思路2：（最佳解法）一段一段填数
     * tc:o(n*n), sc:O(1)
     *
     * @param n
     * @return
     */
    public int[][] generateMatrix2(int n) {
        int[][] arr = new int[n][n];
        int left = 0, right = n - 1, top = 0, bottom = n - 1, num = 1;
        while (left <= right && top <= bottom) {
            for (int i = left; i <= right; i++) {
                arr[top][i] = num++;
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                arr[i][right] = num++;
            }
            right--;
            for (int i = right; i >= left; i--) {
                arr[bottom][i] = num++;
            }
            bottom--;
            for (int i = bottom; i >= top; i--) {
                arr[i][left] = num++;
            }
            left++;
        }
        return arr;
    }

    /**
     * m*n矩阵需要判断是否已走完所有数，list.size() < m * n
     * n*n矩阵则不需要，因为走完时，一定会top>bottom，然后right--一定会使得left>right，后面就不会走了
     *
     * @param matrix
     * @return
     */
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        List<Integer> list = new ArrayList<>();
        int left = 0, right = n - 1, top = 0, bottom = m - 1;
        while (left <= right && top <= bottom) {
            for (int i = left; i <= right && list.size() < m * n; i++) list.add(matrix[top][i]);
            top++;
            for (int i = top; i <= bottom && list.size() < m * n; i++) list.add(matrix[i][right]);
            right--;
            for (int i = right; i >= left && list.size() < m * n; i--) list.add(matrix[bottom][i]);
            bottom--;
            for (int i = bottom; i >= top && list.size() < m * n; i--) list.add(matrix[i][left]);
            left++;
        }
        return list;
    }
//      if (matrix[0].length < 1) {
//        return new ArrayList<>();
//    }
//    List<Integer> res = new ArrayList<>();
//    int top = 0, bottom = matrix.length - 1, left = 0, right = matrix[0].length - 1;
//        while (top <= bottom && left <= right) {
//        // go right
//        for (int j = left; j <= right; j++) {
//            res.add(matrix[top][j]);
//        }
//        top++;
//        // go down
//        for (int i = top; i <= bottom; i++) {
//            res.add(matrix[i][right]);
//        }
//        right--;
//        // go left
//        if (top > bottom) {// 非n*n形状，for里的判断条件就不够了
//            break;
//        }
//        for (int j = right; j >= left; j--) {
//            res.add(matrix[bottom][j]);
//        }
//        bottom--;
//        // go up
//        if (left > right) {// 非n*n形状，for里的判断条件就不够了
//            break;
//        }
//        for (int i = bottom; i >= top; i--) {
//            res.add(matrix[i][left]);
//        }
//        left++;
//    }
//        return res;

    /**
     * 常见的map处理，根据差数记录位置
     * tc: o(n), sc: o(1)
     *
     * @param nums
     * @param target
     * @return
     */
    public int[] twoSum(int[] nums, int target) {
        // 差数map：数-下标
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                return new int[]{map.get(nums[i]), i};
            }
            map.put(target - nums[i], i);
        }
        return new int[]{};
    }

    /**
     * 二分查找定位: 有序，根据和移动下标
     *
     * @param nums
     * @param target
     * @return
     */
    public static List<List<Integer>> twoSumBinarySearch(int[] nums, int target) {
        // 常见做法：排序让问题变简单
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        int left = 0, right = nums.length - 1, sum = 0;
        while (left <= right) {
            sum = nums[left] + nums[right];
            if (sum == target) {// 找到所有满足和的数
                res.add(Arrays.asList(left, right));
                left++;
                right--;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return res;
    }

    /**
     * 三个数转为两个数字和问题
     *
     * @param nums
     * @param target
     * @return
     */
    public static List<List<Integer>> threeSumBinarySearch(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < nums.length - 2; i++) {
            int left = i + 1, right = nums.length - 1, sum = 0, n = target - nums[i];
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            while (left < right) {
                sum = nums[left] + nums[right];
                if (sum == n) {
                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;
                    left++;
                    right--;
                } else if (sum < n) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return res;
    }

    /**
     * 或者直接在二分查找中，根据三个数之和来移动指针
     *
     * @param nums
     * @param target
     * @return
     */
    public static List<List<Integer>> threeSumBinarySearch2(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < nums.length - 2; i++) {
            int left = i + 1, right = nums.length - 1, sum = 0;
            // 去掉重复（nums[i]彼此重复的情况）
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            while (left < right) {
                sum = nums[i] + nums[left] + nums[right];
                if (sum == target) {
                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    // 两个数中也要去重复
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;
                    left++;
                    right--;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return res;
    }

    /**
     * 回溯法解决查询多个数和（>=3个数的情况就已经很适合了）的组合问题
     *
     * @param nums
     * @param target
     * @return
     */
    public static List<List<Integer>> threeSumBinarySearch3(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        sumBacktrack(nums, target, 0, new ArrayList<>(), res);
        return res;
    }

    public static void sumBacktrack(int[] nums, int remain, int start, List<Integer> path, List<List<Integer>> res) {
        if (remain == 0 && path.size() == 3) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < nums.length; i++) {
            // 剪枝
            if (nums[i] > remain) continue;
            // 去掉同层重复
            if (i > start && nums[i] == nums[i - 1]) continue;
            path.add(nums[i]);
            // i+1保证不同层不再次查找自己
            sumBacktrack(nums, remain - nums[i], i + 1, path, res);
            path.remove(path.size() - 1);
        }
    }

    /**
     * tc: o(n*n), sc: o(1)
     * 双指针：这里关键是搞清楚如何移动，每次计算面积，移动较小的那个
     *
     * @param height
     * @return
     */
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1, max = 0;
        while (left < right) {
            max = Math.max(max, (right - left) * Math.min(height[left], height[right]));
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return max;
    }

    /**
     * tc: O(nlog2(n)), sc: O(1)
     *
     * @param nums
     * @param val
     * @return
     */
    public static int removeElement(int[] nums, int val) {
        int left = 0, right = 0;
        for (; right < nums.length; right++) {
            if (nums[right] != val) {
                nums[left++] = nums[right];
            }
        }
        return left;
    }

//      if (nums.length < 1) {
//        return 0;
//    }
//    // 排序：为二分查找准备
//        Arrays.sort(nums);
//
//    int left = 0, right = nums.length - 1;
//        while (left <= right) {
//        int mid = left + ((right - left) >> 1);
//        // 定位到目标数
//        if (nums[mid] == val) {
//            // 查询左边和右边相同数的个数
//            int l = mid, r = mid;
//            for (int k = mid - 1; k >= 0; k--) {
//                if (nums[k] == val) {
//                    l = k;
//                } else {
//                    break;
//                }
//            }
//            for (int k = mid + 1; k < nums.length; k++) {
//                if (nums[k] == val) {
//                    r = k;
//                } else {
//                    break;
//                }
//            }
//            // 重复元素移动到最后
//            for (int j = l; j <= r && (j + r - l + 1) < nums.length; j++) {
//                nums[j] = nums[j + r - l + 1];
//            }
//            // 交换
//            return nums.length - (r - l + 1);
//        } else if (nums[mid] < val) {
//            left = mid + 1;
//        } else {
//            right = mid - 1;
//        }
//    }
//        return 0;

    /**
     * 这个数组题，完全不是双指针了，直接双层遍历
     *
     * @param strs
     * @return
     */
    public static String longestCommonPrefix(String[] strs) {
        StringBuilder res = new StringBuilder();
        String first = strs[0];
        for (int i = 0; i < first.length(); i++) {
            for (int j = 1; j < strs.length; j++) {
                if (!(i < strs[j].length() && strs[j].charAt(i) == first.charAt(i))) return res.toString();
            }
            res.append(first.charAt(i));
        }
        return res.toString();
    }

    /**
     * 数组题关键是看指针如何移动，参考两数之和，三数之和，一样的方法，记录下最值即可
     * 但题目确定只有一个解，所以无需去重
     *
     * @param nums
     * @param target
     * @return
     */
    public static int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        if (nums.length <= 3) return Arrays.stream(nums).sum();
        int left = 0, right = nums.length - 1, sum = 0, res = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            left = i + 1;
            right = nums.length - 1;
            while (left < right) {
                sum = nums[i] + nums[left] + nums[right];
                if (sum == target) {
                    return sum;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
                if (Math.abs(sum - target) < Math.abs(res - target)) {
                    res = sum;
                }
            }
        }
        return res;
    }

    /**
     * 就像多数和用回溯法解决那样，最接近的数和问题也一样可以用回溯法
     *
     * @param nums
     * @param target
     * @return
     */
    public static int threeSumClosest2(int[] nums, int target) {
        Arrays.sort(nums);
        Result res = new Result();
        threeSumClosestTrack(nums, target, target, 0, new ArrayList<>(), res);
        return res.res;
    }

    public static class Result {
        public int minDiff = Integer.MAX_VALUE;
        public int res;
    }

    public static void threeSumClosestTrack(int[] nums, int target, int remain, int start, List<Integer> path, Result res) {
        if (path.size() == 3) {
            int sum = path.stream().reduce((a, b) -> a + b).get();
            int diff = Math.abs(sum - target);
            if (diff < res.minDiff) {
                res.res = sum;
                res.minDiff = diff;
            }
            return;
        }
        for (int i = start; i < nums.length; i++) {
            path.add(nums[i]);
            threeSumClosestTrack(nums, target, remain - nums[i], i + 1, path, res);
            path.remove(path.size() - 1);
        }
    }

    /**
     * 四数和，无非是三数和的延伸，但要求去重复
     * 还是用二分查找则麻烦了
     *
     * @param nums
     * @param target
     * @return
     */
    public static List<List<Integer>> fourSumClosest(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        if (nums.length < 4) return res;
        Arrays.sort(nums);
        int left = 0, right = 0;
        long sum = 0;// 用long避免溢出
        for (int i = 0; i < nums.length - 4; i++) {
            // 第一个数做去重
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            for (int j = i + 1; j < nums.length - 3; j++) {
                left = j + 1;
                right = nums.length - 1;
                // 第二个数做去重
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;

                while (left < right) {
                    sum = (long) nums[i] + nums[j] + nums[left] + nums[right];
                    if (sum == target) {
                        res.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        // 两个数中做去重
                        while (left < right && nums[left] == nums[left + 1]) left++;
                        while (left < right && nums[right] == nums[right - 1]) right--;
                        left++;
                        right--;
                    } else if (sum < target) {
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
     * 回溯法解决，o(n*n*n*n)比排序+双指针的tc: o(n*n*n)性能差一点，但是清晰一点
     *
     * @param nums
     * @param target
     * @return
     */
    public static List<List<Integer>> fourSumClosest2(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        fourSumClosestTrack(nums, target, 0, new ArrayList<>(), res);
        return res;
    }

    public static void fourSumClosestTrack(int[] nums, int remain, int start, List<Integer> path, List<List<Integer>> res) {
        if (remain == 0 && path.size() == 4) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < nums.length; i++) {
            // 剪枝
            if (nums[i] > remain) continue;
            if (i > start && nums[i] == nums[i - 1]) continue;
            path.add(nums[i]);
            // 递归
            fourSumClosestTrack(nums, remain - nums[i], i + 1, path, res);
            // 回溯
            path.remove(nums[i]);
        }
    }

    /**
     * 发现规则：双指针
     * 1 4 6 5 3 2 - 1 5 6 4 3 2 - 1 5 2 3 4 6
     * 1 4 5 6 3 2 - 1 4 6 5 3 2 - 1 4 6 2 3 5
     * nums[0], nums[1], ..., nums[n-1] 从右往左找到第一个数组增长的位置i，再在右侧中找到第一个比nums[i]大的数字，
     * 0, 1, 2, ..., i, ..., j, ..., n-1，那么[i+1, n-1]是非严格递减，交换i, j元素，[i+1, n-1]内单调性不变，反序后正好最小。
     * <p>
     * 这道题容易想到从右往左找单调性变化的位置，但是右侧要保证最小，即可非严格递增即可。
     * 那就必然左侧变化起始位置，用右侧最小的数替换，保证右边有序。
     * 思路：肯定是在单调性变化的地方往右边找个最小的更大数替换。
     *
     * @param nums
     * @return
     */
    public static int[] nextPermutation(int[] nums) {
        int i = nums.length - 2;
        // 从右边找到第一个降低的数
        while (i >= 0 && nums[i] >= nums[i + 1]) i--;

        if (i >= 0) {
            int j = nums.length - 1;
            while (j >= 0 && nums[i] >= nums[j]) j--;
            swap(nums, i, j);
        }
        // reverse
        reverse(nums, i + 1, nums.length - 1);
        return nums;
    }

    public static void swap(int[] nums, int i, int j) {
        // swap
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void reverse(int[] nums, int l, int r) {
        while (l < r) {
            swap(nums, l++, r--);
        }
    }

    /**
     * 考察二分查找，给定的数组是两个局部有序的数组，但整体可能不是
     * 关键看落在哪一边的有序序列
     *
     * @param nums
     * @param target
     * @return
     */
    public static int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1, mid = 0;
        while (left <= right) {
            mid = left + ((right - left) >> 1);
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[left] <= nums[mid]) {// 落在左边
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {// 落在右边
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    /**
     * 要实现tc=olog(n)，则想到用二分查找，关键是分两次分别求左右边界
     *
     * @param nums
     * @param target
     * @return
     */
    public static int[] searchRange(int[] nums, int target) {
        int left = 0, right = nums.length - 1, mid = 0, leftIndex = -1, rightIndex = -1;
        while (left <= right) {
            mid = left + ((right - left) >> 1);
            if (nums[mid] >= target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
            if (nums[mid] == target) leftIndex = mid;
        }
        mid = 0;
        left = 0;
        right = nums.length - 1;
        while (left <= right) {
            mid = left + ((right - left) >> 1);
            if (nums[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
            if (nums[mid] == target) rightIndex = mid;
        }
        return new int[]{leftIndex, rightIndex};
    }

    /**
     * 关键看如何定位某个坐标属于某个cell，剩下的就是比较重复
     * // 0-2, 0-2  00
     * // 0-2, 3-5  01
     * // 0-2, 6-8  02
     * <p>
     * // 3-5, 0-2  10
     * // 3-5, 3-5  12
     * // 3-5, 6-8  13
     * <p>
     * // 6-8, 0-2  20
     * // 6-8, 3-5  21
     * // 6-8, 6-8  22
     * 开始我用的map来存储，也没问题，但用set更简洁，因为格子行列数是固定的
     * 那么box对应的格子下标就是
     * // 0-2, 0-2  0
     * // 0-2, 3-5  1
     * // 0-2, 6-8  2
     * <p>
     * // 3-5, 0-2  3
     * // 3-5, 3-5  4
     * // 3-5, 6-8  5
     * <p>
     * // 6-8, 0-2  6
     * // 6-8, 3-5  7
     * // 6-8, 6-8  8
     *
     * @param board
     * @return
     */
    public static boolean isValidSudoku(char[][] board) {
        Set<Character>[] rowSet = new HashSet[9];
        Set<Character>[] colSet = new HashSet[9];
        Set<Character>[] boxSet = new HashSet[9];
        for (int i = 0; i < 9; i++) {
            rowSet[i] = new HashSet<>();
            colSet[i] = new HashSet<>();
            boxSet[i] = new HashSet<>();
        }

        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                char c = board[row][column];
                // 映射坐标和单元格所属关系
                int boxIndex = (row / 3) * 3 + (column / 3);
                if (rowSet[row].contains(c)) return false;
                if (colSet[column].contains(c)) return false;
                if (boxSet[boxIndex].contains(c)) return false;
                if (Character.isDigit(c)) {
                    rowSet[row].add(c);
                    colSet[column].add(c);
                    boxSet[boxIndex].add(c);
                }
            }
        }
        return true;
    }


    /**
     * 首先定思路：
     * 1，从左往右，从上往下，找.
     * 2，填写1-9中合法的数字
     * 3，递归填写，失败回退
     *
     * @param board
     */
    public static void solveSudoku(char[][] board) {
        solveSudokuRecursive(board);
    }

    public static boolean solveSudokuRecursive(char[][] board) {
        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                if (board[row][column] == '.') {
                    for (char num = '1'; num <= '9'; num++) {
                        // 填写数字
                        if (isValidSudoku(board, row, column, num)) {
                            board[row][column] = num;
                            // 填写完成
                            if (solveSudokuRecursive(board)) {
                                return true;
                            }
                            // 填写失败，当前方案失败，回退
                            board[row][column] = '.';
                        }
                    }
                    // 填写数字时，遇到重复的情况
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isValidSudoku(char[][] board, int row, int column, char num) {
        for (int i = 0; i < 9; i++) if (board[row][i] == num) return false;
        for (int i = 0; i < 9; i++) if (board[i][column] == num) return false;
        // 遍历所属box所有元素
        int startRow = (row / 3) * 3;
        int startColumn = (column / 3) * 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[startRow + i][startColumn + j] == num) return false;
            }
        }
        return true;
    }

    /**
     * 与3数、4数和不同的地方，是会固定1层或2层遍历数组，右侧则相当于二分查找（即问题缩减为2个数和的问题），所以不能用二分查找
     * 走回溯算法，即递归找到符合条件的组合，路径失败则回溯
     */
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        combinationSumRecursive(candidates, target, 0, path, res);
        return res;
    }

    public static void combinationSumRecursive(int[] candidates, int remain, int start, List<Integer> path, List<List<Integer>> res) {
        if (remain == 0) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            // 剪枝
            if (candidates[i] > remain) break;
            path.add(candidates[i]);
            combinationSumRecursive(candidates, remain - candidates[i], i, path, res);
            // recursive
            path.remove(path.size() - 1);
        }
    }

    /**
     * 类似组合数I，只是一个数字不能被使用多次，先排序，另外递归的同层中，保证跳过重复数字
     * 避免1 1 2 5找8，找到1 2 5和1 2 5
     *
     * @param candidates
     * @param target
     * @return
     */
    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> comb = new ArrayList<>();
        Arrays.sort(candidates);
        combinationSum2Recursive(candidates, target, 0, comb, res);
        return res;
    }

    public static void combinationSum2Recursive(int[] candidates, int target, int start, List<Integer> comb, List<List<Integer>> res) {
        if (0 == target) res.add(new ArrayList<>(comb));
        if (target <= 0) return;

        for (int i = start; i < candidates.length; i++) {
            // 同层去重
            if (i > start && candidates[i] == candidates[i - 1]) continue;
            comb.add(candidates[i]);
            // 纵深去重
            combinationSum2Recursive(candidates, target - candidates[i], i + 1, comb, res);
            // recursive
            comb.remove(comb.size() - 1);
        }
    }

    /**
     * 本质上是贪心算法，每次选择最优选择
     *
     * @param nums
     * @return
     */
    public static int jump(int[] nums) {
        int steps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);

            if (i == currentEnd) {
                steps++;
                currentEnd = farthest;
            }
        }

        return steps;
    }

//    int res = 0, lastMax = 0, max = 0;
//    // 第一次加了1，所以到nums.length-2就可以停止统计
//        for (int i = 0; i < nums.length - 1; i++) {
//        // 跳得最远的位置
//        max = Math.max(max, i + nums[i]);
//        // 到达最远处，步数加一
//        if (i == lastMax) {
//            res++;
//            lastMax = max;
//        }
//    }
//        return res;

    /**
     * 和求combination一样，只是这里是全排列，也就是说同样的comb可以以允许不同的顺序出现，
     * 递归记录comb
     */
    public static List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        permuteUniqueRecursive(nums, new ArrayList<>(), new boolean[]{}, res);
        return res;
    }

    /**
     * @param nums
     * @param comb
     * @param used 保证每个数字只能使用一遍（和组合问题不同，2 1 3和1 2 3算一种组合，但是这是两种排列，
     *             所以used仅仅保证每次遍历nums.length次，且纵深去重即可）
     * @param res
     */
    public static void permuteUniqueRecursive(int[] nums, List<Integer> comb, boolean[] used, List<List<Integer>> res) {
        if (comb.size() == nums.length) {
            res.add(new ArrayList<>(comb));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            // 路径去重
            if (used[i]) continue;
            comb.add(nums[i]);
            used[i] = true;
            permuteUniqueRecursive(nums, comb, used, res);
            comb.remove(comb.size() - 1);
            used[i] = false;
        }
    }

    /**
     * 典型的模拟行为题，直接找到一种规律做置换，
     * 更标准的方法是倒置后，然后reverse每一行；下面是先翻转然后对角线交换
     */
    public static void rotate(int[][] matrix) {
        int len = matrix.length;
        // swap
        for (int row = 0; row < len; row++) {
            for (int col = 0; col < len / 2; col++) {
                swap(matrix, row, col, len - 1 - col);
            }
        }
        // 对角线交换
        for (int i = 0; i < len - 1; i++) {
            for (int j = 0; j < len - 1 - i; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[len - 1 - j][len - 1 - i];
                matrix[len - 1 - j][len - 1 - i] = temp;
            }
        }
    }

    public static void swap(int[][] nums, int row, int column1, int column2) {
        int temp = nums[row][column1];
        nums[row][column1] = nums[row][column2];
        nums[row][column2] = temp;
    }

//// transpose
//        for (int i = 0; i < matrix.length; i++) {
//        for (int j = i + 1; j < matrix.length; j++) {
//            int temp = matrix[i][j];
//            matrix[i][j] = matrix[j][i];
//            matrix[j][i] = temp;
//        }
//    }
//    // reverse
//        for (int i = 0; i < matrix.length; i++) {
//        int left = 0, right = matrix[0].length - 1;
//        while (left <= right) {
//            int temp = matrix[i][right];
//            matrix[i][right] = matrix[i][left];
//            matrix[i][left] = temp;
//            left++;
//            right--;
//        }
//    }

    /**
     * 最开始我想到的是reverse后对角线位置互换
     *
     * @param matrix
     */
    public static void rotate2(int[][] matrix) {
        // reverse
        for (int i = 0; i < matrix.length; i++) {
            int left = 0, right = matrix[0].length - 1;
            while (left <= right) {
                int temp = matrix[i][right];
                matrix[i][right] = matrix[i][left];
                matrix[i][left] = temp;
                left++;
                right--;
            }
        }
        // 对角线两边的数字互换
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix.length; column++) {
                if (row + column < matrix.length - 1) {
                    int temp = matrix[row][column];
                    matrix[row][column] = matrix[matrix.length - 1 - column][matrix.length - 1 - row];
                    matrix[matrix.length - 1 - column][matrix.length - 1 - row] = temp;
                }
            }
        }
    }

    /**
     * 排序：排序后的字符则相等
     */
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] s = str.toCharArray();
            Arrays.sort(s);
            String key = new String(s);
            List<String> list = map.getOrDefault(key, new ArrayList<>());
            list.add(str);
            map.put(key, list);
        }
        return new ArrayList<List<String>>(map.values());
    }
}