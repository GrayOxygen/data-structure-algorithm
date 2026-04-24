package org.example.dsa.stackqueue;

import java.util.*;

public class MonotonicStack {
    /**
     * 单调栈问题：这里的stack从底部到顶部呈单调递减
     *
     * @param nums
     * @return
     */
    public static int[] dailyTemperatures(int[] nums) {
        Deque<Integer> stack = new ArrayDeque<>();
        int[] res = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if (stack.isEmpty()) {
                stack.push(i);
            } else {
                while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                    int index = stack.pop();
                    res[index] = i - index;
                }
            }
            stack.push(i);
        }
        return res;
    }

    /**
     * 单调栈求下一个更大数问题，只是存储到map中，num1再匹配出结果
     *
     * @param nums1
     * @param nums2
     * @return
     */
    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] res = new int[nums1.length];
        Deque<Integer> stack = new ArrayDeque<>();
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums2) {
            while (!stack.isEmpty() && num > stack.peek()) {
                map.put(stack.pop(), num);
            }
            stack.push(num);
        }
        for (int i = 0; i < nums1.length; i++) {
            res[i] = map.getOrDefault(nums1[i], -1);
        }
        return res;
    }

    /**
     * 环形查询下一个更大的数，实际上遍历两遍即可
     * 单调递减栈
     *
     * @param nums
     * @return
     */
    public static int[] nextGreaterElements(int[] nums) {
        int[] res = new int[nums.length];
        Arrays.fill(res, -1);
        Deque<Integer> stack = new ArrayDeque<>();
        int n = nums.length;
        for (int i = 0; i < 2 * n; i++) {
            while (!stack.isEmpty() && nums[i % n] > nums[stack.peek() % n]) {
                res[stack.pop() % n] = nums[i % n];
            }
            stack.push(i);
        }

        return res;
    }

    /**
     * 太秒了
     * 双指针法，先求好每个元素对应的左边最大值和右边最大值，然后挨个计算单列蓄水量（左右两边最大高中较小那个-当前高度即蓄水量）
     * tc: O(n), sc: O(n)
     *
     * @param height
     * @return
     */
    public static int trap(int[] height) {
        if (null == height || height.length <= 2) return 0;
        int sum = 0;
        int n = height.length;
        // dp思想
        // lhmax[i]: 下标为i的元素，左边最大的数，rhmax[i]: 下标为i的元素，右边最大的数
        int[] lhmax = new int[n];
        int[] rhmax = new int[n];
        lhmax[0] = Integer.MIN_VALUE / 2;// 左边没数了
        for (int i = 1; i < n; i++) {
            lhmax[i] = Math.max(height[i - 1], lhmax[i - 1]);
        }
        rhmax[n - 1] = Integer.MIN_VALUE / 2;// 右边没数了
        for (int i = n - 2; i >= 0; i--) {
            rhmax[i] = Math.max(height[i + 1], rhmax[i + 1]);
        }
        for (int i = 0; i < n; i++) {
            int temp = Math.min(lhmax[i], rhmax[i]) - height[i];
            if (temp > 0) sum += temp;
        }
        return sum;
    }

    /**
     * 暴力求解法：和双指针法类似，不过是每次遍历列时，直接计算当前元素左右两边的最大值
     *
     * @param height
     * @return
     */
    public static int trap2(int[] height) {
        if (null == height || height.length <= 2) return 0;
        int sum = 0;
        int n = height.length;
        for (int i = 0; i < n; i++) {
            // 首尾无法蓄水
            if (i == 0 || i == n - 1) continue;

            int lhmax = Integer.MIN_VALUE / 2;
            for (int j = 0; j < i; j++) if (height[j] > lhmax) lhmax = height[j];
            int rhmax = Integer.MIN_VALUE / 2;
            for (int j = i + 1; j < n; j++) if (height[j] > rhmax) rhmax = height[j];

            int temp = Math.min(lhmax, rhmax) - height[i];
            if (temp > 0) sum += temp;
        }
        return sum;
    }

    /**
     * 水平加蓄水
     * 首先举例子1 2 0 3看，入单调递增栈
     * <p>等遇到3时，pop出来的就是槽底，然后继续获取peek就是左边界
     * 0
     * 1
     * 2
     *
     * @param height
     * @return
     */
    public static int trap3(int[] height) {
        if (null == height || height.length <= 2) return 0;
        int n = height.length;
        int res = 0;
        // 单调递减栈
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
                int bottom = stack.pop();// 槽底
                if (stack.isEmpty()) break;// 没有左边界，聚集不了水
                int left = stack.peek(); // 左边界
                int width = i - left - 1;
                int h = Math.min(height[left], height[i]) - height[bottom];
                // 这是水平上一层层叠加蓄水量
                res += width * h;
            }
            stack.push(i);
        }
        return res;
    }

    /**
     * 和接雨水不同，这里用单调递增栈，找到下一个更小的数时，一直弹出，
     * 弹出的就是当前最高柱，而留下的stack.peek()就是左边界，当前遍历的节点则是有边界
     *
     * @param heights
     * @return
     */
    public static int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Deque<Integer> stack = new ArrayDeque<>();
        int max = 0;
        for (int i = 0; i < heights.length; i++) {
            // 单调递增：找下一个更小的数
            while (!stack.isEmpty() && heights[i] < heights[stack.peek()]) {
                // 根据当前元素：找左边界，即往左边查到的第一个更小的数，此外，i已经是右边界
                int curIndex = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int width = i - left - 1;
                max = Math.max(max, width * heights[curIndex]);
            }
            stack.push(i);
        }
        return max;
    }
}