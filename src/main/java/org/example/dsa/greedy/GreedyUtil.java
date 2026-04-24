package org.example.dsa.greedy;

import org.example.dsa.tree.TreeNode;

import java.util.*;

public class GreedyUtil {
    /**
     * 思路：每次都对最小的数取反，直到凑够k次，类似资源分配的题型，可以用最小堆来存取最小数
     *
     * @param nums
     * @return
     */
    public static int largestSumAfterKNegations(int[] nums, int k) {
        // 按绝对值排序（从大到小）
        Integer[] arr = new Integer[nums.length];
        for (int i = 0; i < nums.length; i++) {
            arr[i] = nums[i];
        }
        Arrays.sort(arr, (a, b) -> Math.abs(b) - Math.abs(a));

        int sum = 0;
        // 保证负数全被翻转
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0 && k > 0) {
                arr[i] = -arr[i];
                k--;
            }
        }
        // 还有奇数次翻转，则相当于只翻转最后一个元素一次，影响最小
        if (k % 2 == 1) {
            arr[arr.length - 1] = -arr[arr.length - 1];
        }
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    public static int largestSumAfterKNegationsHeap(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        int sum = 0;
        for (int n : nums) heap.offer(n);
        for (; k > 0; k--) heap.offer(-1 * heap.poll());
        while (!heap.isEmpty()) sum += heap.poll();
        return sum;
    }

    /**
     * 局部最优解：每次都把上升区间给加起来
     *
     * @param prices
     * @return
     */
    public static int maxProfit(int[] prices) {
        if (null == prices || prices.length <= 1) return 0;
        int max = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) max += prices[i] - prices[i - 1];
        }
        return max;
    }

    public static int maxProfitDP(int[] prices) {
        if (null == prices || prices.length <= 1) return 0;
        int[][] dp = new int[prices.length][2];
        // 初始值
        dp[0][0] = 0;
        dp[0][1] = -prices[0];
        // dp更新
        for (int i = 1; i < prices.length; i++) {
            dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][1] + prices[i]);
            dp[i][1] = Math.max(dp[i - 1][1], dp[i - 1][0] - prices[i]);
        }
        // 最终一定是返回不持股的情况，因为持股的情况只会更小
        return dp[prices.length - 1][0];
    }

    /**
     * 思路：每次遇到负数不如就从下一个数重新开始，所以局部总是会最大
     *
     * @param nums
     * @return
     */
    public static int maxSubArray(int[] nums) {
        int maxSum = nums[0], curSum = 0;
        for (int num : nums) {
            if (curSum < 0) {// 最优解：遇到和为负数时，则重新计算和
                curSum = 0;
            }
            curSum += num;
            maxSum = Math.max(maxSum, curSum);
        }
        return maxSum;
    }

    /**
     * 动态规划计算
     *
     * @param nums
     * @return
     */
    public static int maxSubArrayDP(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        dp[0] = nums[0];
        int maxSum = dp[0];

        for (int i = 1; i < n; i++) {
            // 每次选择最优解：包含当前或不包含当前
            dp[i] = Math.max(dp[i - 1] + nums[i], nums[i]);
            maxSum = Math.max(maxSum, dp[i]);
        }

        return maxSum;
    }

    /**
     * 贪心算法：不适用滑动窗口（一般用于连续序列），这里只需根据方向变化
     * <p>
     * for i = 1..n-1
     * if nums[i] > nums[i-1]:
     * up[i] = down[i-1] + 1
     * down[i] = down[i-1]
     * <p>
     * else if nums[i] < nums[i-1]:
     * down[i] = up[i-1] + 1
     * up[i] = up[i-1]
     * <p>
     * else:
     * up[i] = up[i-1]
     * down[i] = down[i-1]
     *
     * <p>
     * 将上述逻辑优化为只用一个变量
     *
     * @param nums
     * @return
     */
    public static int wiggleMaxLength(int[] nums) {
        if (nums.length <= 2) return nums.length;
        // 以升序结束的摆动序列长度，以降序结束的摆动序列长度
        int up = 1, down = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                up = down + 1;
            } else {
                down = up + 1;
            }
        }
        return Math.max(up, down);
    }

    /**
     * *********删除最少区间问题，是一个母题*********
     * 删除最小个区间得到连续区间，直觉就是所有区间尾部升序排列，把交叉的删掉
     * 相当于每次都找到最优解，再慢慢延伸展开；
     * <p>
     * 也可以按照头部升序（但每次就要确保）
     * tc: O(nlogn), sc: O(1)
     *
     * @param intervals
     * @return
     */
    public static int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length <= 1) return 0;
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);
        int count = 0, lastEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < lastEnd) {
                count++;
            } else {
                lastEnd = intervals[i][1];
            }
        }
        return count;
    }

    // if (null == intervals) return 0;
//        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);
//    int count = 0;
//    int end = Integer.MIN_VALUE;
//        for (int i = 0; i < intervals.length; i++) {
//        if (intervals[i][0] < end) {
//            count++;
//        } else {// 注意条件，后者开头大于前者尾部
//            end = intervals[i][1];
//        }
//    }
//        return count;
    public static int eraseOverlapIntervalsWithHeadASC(int[][] nums) {
        if (null == nums) return 0;
        Arrays.sort(nums, (a, b) -> a[0] - b[0]);
        int count = 0;
        int end = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i][0] < end) {
                count++;
                end = Math.min(end, nums[i][1]);
            } else {// 注意条件，后者开头大于前者尾部
                end = nums[i][1];
            }
        }
        return count;
    }

    /**
     * 思路：每个字母最远位置都能确认，那么遍历一个字母，分段肯定是大于等于当前字母最远位置，
     * 如此遍历下去，到达已遍历的最远位置中最大值即为一个分段
     *
     * @param s
     * @return
     */
    public static List<Integer> partitionLabels(String s) {
        int start = 0, end = 0;
        List<Integer> res = new ArrayList<>();
        int[] last = new int[26];
        // 关键是记录每个字母最远位置，本质上就是区间合并
        for (int i = 0; i < s.length(); i++) last[s.charAt(i) - 'a'] = i;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                res.add(end - start + 1);
                start = i + 1;
            }
        }
        return res;
    }

    /**
     * 和删除最少区间类似，按头部升序后，覆盖的区间只用一次射箭即可；
     * <p>
     * 如
     * - - - - - - - - - -  -  12 13 14
     * - - - 4 5 6 7 8 9 10 11
     * - 2 3 4 5 6 7 8
     * 1 2 3 4 5
     * 可以看出上面覆盖区间最小可划分为2个，即两次就满足
     * 贪心地选“最小的右端点”作为射箭位置
     *
     * @param points
     * @return
     */
    public static int minOverlapIntervals(int[][] points) {
        if (null == points || 0 == points.length) return 0;
        Arrays.sort(points, (a, b) -> a[1] - b[1]);
        int count = 1, lastEnd = points[0][1];
        for (int i = 1; i < points.length; i++) {
            if (points[i][0] > lastEnd) {
                count++;
                lastEnd = points[i][1];
            }
        }
        return count;
    }

    /**
     * 每次都求最优解，只要记录跳出的最大值，每个位置比较之前最大值就可以看是否，能跳到最后
     *
     * @param nums
     * @return
     */
    public static boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            // 最优解（每次都有机会走到最大值）：走不到最大值就无法继续跳
            if (i > maxReach) return false;
            maxReach = Math.max(maxReach, i + nums[i]);
        }
        return true;
    }

    /**
     * @param nums
     * @return
     */
    public static int canJump2(int[] nums) {
        int currentEnd = 0, nextMax = 0, step = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            // 局部最优解：在当前位置找到能到下一层最远的位置
            nextMax = Math.max(nextMax, nums[i] + i);
            if (i == currentEnd) {
                step++;
                currentEnd = nextMax;
            }
        }
        return step;
    }

    /**
     * 双指针+贪心：
     * 局部最优：优先满足胃口小的孩子，给他们最小能满足的饼干。
     * 整体最优：通过每次都选择最小合适饼干，最终能满足最多孩子。
     * tc：O(n log n + m log m)（排序算logn）, sc：O(1)（原地排序，双指针）
     *
     * @param g
     * @param s
     * @return
     */
    public static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int gi = 0, si = 0, count = 0;
        while (gi < g.length && si < s.length) {
            if (s[si] >= g[gi]) {
                count++;
                gi++;
            }
            si++;
        }
        return count;
    }

    /**
     * 可以忽略，这都不算贪心算法了，就是个双重循环
     *
     * @param g
     * @param s
     * @return
     */
    public static int findContentChildren2(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int gi = 0, si = 0, count = 0;
        while (gi < g.length && si < s.length) {
            if (s[si] >= g[gi]) {
                count++;
                gi++;
            } else {
                si++;
            }
        }
        return count;
    }

    public static int findContentChildren3(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int gi = 0;
        int si = 0;
        int count = 0;

        while (gi < g.length && si < s.length) {
            int sum = 0;// 当前给这个孩子分配的饼干总大小
            int used = 0;

            // 当前孩子最多用两块：一块不够两块凑
            while (si < s.length && used < 2 && sum < g[gi]) {
                sum += s[si];
                si++;
                used++;
            }

            if (sum >= g[gi]) {
                count++;   // 满足一个孩子
            }

            gi++;
        }

        return count;
    }

    /**
     * 贪心策略：局部最优解（保证单向符合），然后整合为整体最优解（双向符合）
     *
     * @param nums
     * @return
     */
    public static int candy(int[] nums) {
        int[] arr = new int[nums.length];
        Arrays.fill(arr, 1);
        int res = 0;
        // 难点在于不知道从左到右统计一遍，然后再继续从右到左统计一遍
        // 从左到右
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                arr[i] = arr[i - 1] + 1;
            }
        }
        // 从右到左
        for (int i = nums.length - 2; i >= 0; i--) {
            if (nums[i] > nums[i + 1]) {
                arr[i] = Math.max(arr[i], arr[i + 1] + 1);
            }
        }
        for (int i : arr) {
            res += i;
        }
        return res;
    }

    /**
     * 局部最优解：每次都减去现有大额数目，然后再试小额数目
     *
     * @param bills
     * @return
     */
    public static boolean lemonadeChange(int[] bills) {
        int five = 0, ten = 0;
        for (int bill : bills) {
            if (bill == 5) {
                five++;
            } else if (bill == 10) {
                if (five <= 0) return false;
                ten++;
                five--;
            } else {
                if (ten > 0 && five > 0) {
                    five--;
                    ten--;
                } else if (five >= 3) {
                    five = five - 3;
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * 还是找局部最优解，只是通过treemap，因为floorKey可以获取到小于该值的最大值
     *
     * @param bills
     * @return
     */
    public static boolean lemonadeChange2(int[] bills) {
        // key:value  面值：张数
        TreeMap<Integer, Integer> map = new TreeMap();
        for (int bill : bills) {
            int need = bill - 5;
            while (need > 0) {
                Integer key = map.floorKey(need);
                if (null == key) return false;
                int count = map.get(key) - 1;
                if (count == 0) {
                    map.remove(key);
                } else {
                    map.put(key, count);
                }
                need -= key;
            }
            map.put(bill, map.getOrDefault(bill, 0) + 1);
        }
        return true;
    }

    /**
     * 贪心选择：在当前能覆盖范围内，选择最远的那个区间，这就是局部最优解
     * 头部相等，按尾部更远降序排列，保证总是有限选择长的区间
     * tc: O(n log n)（排序 + 一次线性扫描）, sc: O(1)。
     *
     * @param nums
     * @param target
     * @return
     */
    public static int minOverlapIntervals2(int[][] nums, int[] target) {
        Arrays.sort(nums, (a, b) -> a[0] - b[0]);
        // 从L开始，下次则以上一个区间的end作为currentEnd
        int currentEnd = target[0], nextEnd = target[0];
        int i = 0, n = nums.length, count = 0;
        while (currentEnd < target[1]) {
            while (i < n && nums[i][0] <= currentEnd) {
                nextEnd = Math.max(nextEnd, nums[i][1]);
                i++;
            }
            if (currentEnd == nextEnd) {
                return -1;
            }
            count++;
            currentEnd = nextEnd;
        }
        return count;
    }

    /**
     * 思路：头部升序，每次遍历到下一个无交集的区间，就构成一个新区间
     *
     * @param intervals
     * @return
     */
    public static int[][] merge(int[][] intervals) {
        if (null == intervals || 0 >= intervals.length) return new int[0][2];
        if (1 == intervals.length) return intervals;
        // start升序
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        int start = intervals[0][0], end = intervals[0][1];
        List<int[]> res = new ArrayList<>();
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= end) {
                end = Math.max(end, intervals[i][1]);
            } else {
                res.add(new int[]{start, end});
                start = intervals[i][0];
                end = intervals[i][1];
            }
        }
        res.add(new int[]{start, end});
        return res.toArray(new int[res.size()][]);
    }

    /**
     * 先找规律，如A A A B B C，n=2，那么A _ _ A _ _ A B _ _ B C, 大概是这么多个，也就是
     * maxFreq * (n+1) + cntMax , cntMax 为最多次数的字符的种数，如3个A，3个B
     * <p>
     * 相当于局部最优解就是先分配个数最多的元素
     *
     * @param tasks
     * @param n
     * @return
     */
    public static int cooldown(char[] tasks, int n) {
        int[] nums = new int[26];
        for (char c : tasks) nums[c - 'A'] += 1;
        Arrays.sort(nums);
        int maxFreq = nums[25], topCount = 0;
        for (int i : nums) if (maxFreq == i) topCount++;
        return Math.max(tasks.length, (maxFreq - 1) * n + topCount * maxFreq);
    }

    /**
     * cooldown中不考虑任务执行顺序，这里通过map记录上一个元素的位置
     *
     * @param tasks
     * @param n
     * @return
     */
    public static int cooldown2(int[] tasks, int n) {
        Map<Integer, Integer> nextStartTime = new HashMap<>();
        int time = 0;// 执行时长
        for (int i = 0; i < tasks.length; i++) {
            time++;// 正常遍历
            Integer nextTaskTime = nextStartTime.get(tasks[i]);
            if (null != nextTaskTime) {
                if (time < nextTaskTime) {// 重复出现时，但时间间隔不够，直接跳到下一个重复任务执行的起点
                    time = nextTaskTime;
                }
            }
            nextStartTime.put(tasks[i], time + n + 1);
        }
        return time;
    }

    /**
     * 实际上这就是重叠区间类问题
     *
     * @param nums
     * @return
     */
    public static boolean meeting(int[][] nums) {
        if (null == nums || nums.length <= 1) return true;
        Arrays.sort(nums, (a, b) -> a[1] - b[1]);
        for (int i = 1; i < nums.length; i++) if (nums[i][0] < nums[i][1]) return false;
        return true;
    }

    /**
     * 只要有交集就多一个房间，只要没交集，房间就继续沿用
     * 用一个最小堆（priority queue）来存放「当前正在开的会议的结束时间」。
     * 局部最优解，就是统计某一时刻的最大会议数
     *
     * @param intervals
     * @return
     */
    public static int meetingRoom(int[][] intervals) {
        if (null == intervals || intervals.length < 1) return 0;
        // 最小堆：存放会议结束时间
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int[] interval : intervals) {
            if (!heap.isEmpty() && heap.peek() <= interval[0]) {
                heap.poll();
            }
            heap.offer(interval[1]);
        }
        return heap.size();
    }

    /**
     * 双指针法：将开始时间和结束时间抽出来，单独做升序排序
     *
     * @param intervals
     * @return
     */
    public static int meetingRoom2(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;
        int[] start = new int[intervals.length], end = new int[intervals.length];
        for (int i = 0; i < intervals.length; i++) {
            start[i] = intervals[i][0];
            end[i] = intervals[i][1];
        }
        Arrays.sort(start);
        Arrays.sort(end);
        int i = 0, j = 0, count = 0;
        while (i < start.length && j < end.length) {
            if (start[i] < end[j]) {// 有会议开始
                count++;
                i++;
            } else {// 有会结束
                count--;
                j++;
            }
        }
        return count;
    }

    /**
     * 10, 8, 0, 5, 3
     * 2, 4, 1, 1, 3 对应时间：
     * 1, 1, 12, 7, 3
     * 从距离终点近的升序排序，后面的时间小于等于前面，说明可以追上合并为一个车队
     *
     * @param target
     * @param position
     * @param speed
     * @return
     */
    public static int carFleet(int target, int[] position, int[] speed) {
        if (null == position || position.length < 1) return 0;
        // 最大堆：存放到达的时间，只要p1<=p2&&t1<=t2就可以组成一个车队
        PriorityQueue<Double> heap = new PriorityQueue<>((a, b) -> Double.compare(b, a));
        double[][] arr = new double[position.length][2];
        for (int i = 0; i < position.length; i++) {
            arr[i] = new double[]{position[i], (double) (target - position[i]) / speed[i]};
        }
        // 终点一样，只需要对起点做倒序
        Arrays.sort(arr, (a, b) -> Double.compare(b[0], a[0]));
        for (double[] num : arr) {
            while (!heap.isEmpty() && num[1] <= heap.peek()) heap.poll();
            heap.offer(num[1]);
        }
        return heap.size();
    }

    static class ExeOrder {
        public int enqueueTime;
        public int processingTime;
        public int index;

        public ExeOrder(int enqueueTime, int processingTime, int index) {
            this.enqueueTime = enqueueTime;
            this.processingTime = processingTime;
            this.index = index;
        }
    }

    /**
     * 首先想到存储等待执行的任务，每次CPU空闲就会从中获取最小耗时的任务，于是想到用最小堆来存储
     * queue存储时间
     *
     * @param tasks
     * @return
     */
    public static int[] executeOrder(int[][] tasks) {
        int n = tasks.length;
        // enqueueTime, processingTime, index
        int[][] arr = new int[n][3];
        for (int i = 0; i < n; i++) arr[i] = new int[]{tasks[i][0], tasks[i][1], i};

        // 按进入时间排序
        Arrays.sort(arr, (a, b) -> a[0] - b[0]);

        // 最小堆：processingTime 最小优先，index 小优先
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[1] == b[1] ? a[2] - b[2] : a[1] - b[1]);

        int time = 0, i = 0, idx = 0;
        int[] res = new int[n];

        while (i < n || !heap.isEmpty()) {
            // 如果CPU空闲，跳到下一个任务时间
            if (heap.isEmpty()) {
                time = Math.max(time, arr[i][0]);
            }

            // 加入所有可执行任务
            while (i < n && arr[i][0] <= time) {
                heap.offer(arr[i]);
                i++;
            }

            // 取处理时间最短的
            int[] cur = heap.poll();
            res[idx++] = cur[2];
            time += cur[1];
        }
        return res;
    }

    /**
     * 局部最优思路：每次都记下路过的加油站，存如大顶堆，每次油耗尽，就获取最大的加油量
     *
     * @param target
     * @param fuel
     * @param nums
     * @return
     */
    public static int gasOil(int target, int fuel, int[][] nums) {
        // 最大堆：存储可达范围内所有加油站的油量
        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> (b - a));
        Arrays.sort(nums, (a, b) -> a[0] - b[0]);
        int maxReach = fuel, count = 0;
        int i = 0;// 记录已加过油的加油站下标
        while (maxReach < target) {
            while (i < nums.length && nums[i][0] <= maxReach) {
                heap.offer(nums[i][1]);
                i++;
            }
            if (heap.isEmpty()) return -1;
            maxReach += heap.poll();
            count++;
        }
        return count;
    }

    /**
     * 思路：升高降序，k升序后，重新遍历，每次都插入到现有数组的合适位置
     * 最优解：优先排高个子，然后依次将后续人排到已排序列中
     *
     * @param people
     * @return
     */
    public static int[][] reconstructQueue(int[][] people) {
        // 身高降序，k升序
        Arrays.sort(people, (a, b) -> (a[0] == b[0] ? a[1] - b[1] : (b[0] - a[0])));
        List<int[]> queue = new LinkedList<>();
        // 前面有几个人，就对应了下标是多少
        for (int[] p : people) queue.add(p[1], p);
        return queue.toArray(new int[people.length][2]);
    }

    /**
     * 最优解：从左边往右边遍历，第一次出现下降，则将起始点第k位（最右为1）减1，右边要么是不变要么是x*10^k-1
     *
     * @param n
     * @return
     */
    public static int monotoneIncreasingDigits(int n) {
        char[] arr = String.valueOf(n).toCharArray();
        int mark = arr.length;

        // 从右往左找下降
        for (int i = arr.length - 1; i > 0; i--) {
            if (arr[i - 1] > arr[i]) {
                arr[i - 1]--;
                mark = i;
            }
        }

        // 右边全部变9
        for (int i = mark; i < arr.length; i++) {
            arr[i] = '9';
        }

        return Integer.parseInt(new String(arr));
    }

    /**
     * 最优解：子节点都没装摄像头，父节点必须装
     *
     * @param root
     * @return
     */
    public static int minCameraCover(TreeNode root) {
        if (minCameraCoverDFS(root) == 0) cameraCount++;
        return cameraCount;
    }

    public static int cameraCount = 0;

    /**
     * 状态0：未被监控（子节点也没监控）
     * 状态1：有摄像头
     * 状态2：被监控（没有摄像头，连接的子节点有了监控）
     *
     * @param root
     * @return
     */
    public static int minCameraCoverDFS(TreeNode root) {
        // 空节点当做被监控处理
        if (null == root) return 2;
        int left = minCameraCoverDFS(root.left);
        int right = minCameraCoverDFS(root.right);
        // 子节点没被监控
        if (left == 0 || right == 0) {
            cameraCount++;
            return 1;// 当前安装上了摄像头
        }
        // 子节点有摄像头
        if (left == 1 || right == 1) {
            return 2;
        }
        // 子节点都被监控，但没摄像头
        return 0;
    }
}