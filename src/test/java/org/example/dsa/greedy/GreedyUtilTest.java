package org.example.dsa.greedy;

import org.example.dsa.tree.TreeNode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

/**
 * 贪心就是：每一步都选当前看来最优的方案
 */
class GreedyUtilTest {
    /**
     * 【序列类型】贪心
     * <p>
     * 跳楼梯
     * 给你一个非负整数数组 nums，其中 nums[i] 表示你从位置 i 最远可以跳到的位置是 i + nums[i]。
     * 问：你能否从第一个位置跳到最后一个位置？
     * <p>
     * 输入: nums = [2,3,1,1,4]
     * 输出: true
     * 解释: 可以 0 → 1 → 4 到达终点。
     */
    @Test
    void canJump() {
        Assertions.assertTrue(GreedyUtil.canJump(new int[]{2, 3, 1, 1, 4}));
        Assertions.assertFalse(GreedyUtil.canJump(new int[]{3, 2, 1, 0, 4}));
    }

    /**
     * 【序列类型】贪心
     * 题目：跳跃游戏 II（LeetCode 45）
     * <p>
     * 给定一个 非负整数数组 nums，你最初位于数组的第一个位置。
     * <p>
     * 数组中的每个元素代表你在该位置 可以跳跃的最大长度。
     * <p>
     * 你的目标是到达数组的最后一个位置，并且使用最少的跳跃次数。
     * 输入: nums = [2,3,1,1,4]
     * 输出: 2
     * 解释: 从下标 0 跳到下标 1 (跳 1 步)，再跳到下标 4 (跳 3 步)。
     */
    @Test
    void canJump2() {
        Assertions.assertEquals(2, GreedyUtil.canJump2(new int[]{2, 3, 1, 1, 4}));
    }

    /**
     * 【分配资源类型】贪心
     * <p>
     * 455. 分发饼干
     * 假设你是一位很棒的家长，想要给你的孩子们一些小饼干。但是，每个孩子最多只能给一块饼干。
     * 对每个孩子 i，都有一个胃口值 g[i]，这是能让孩子们满足胃口的饼干的最小尺寸；并且每块饼干 j，
     * 都有一个尺寸 s[j] 。如果 s[j] >= g[i]，我们可以将这个饼干 j 分配给孩子 i ，这个孩子会得到满足。
     * 你的目标是满足尽可能多的孩子，并输出这个最大数值。
     * <p>
     * 示例 1:
     * 输入: g = [1,2,3], s = [1,1]
     * 输出: 1
     * 解释:
     * 你有三个孩子和两块小饼干，3 个孩子的胃口值分别是：1,2,3。
     * 虽然你有两块小饼干，由于他们的尺寸都是 1，你只能让胃口值是 1 的孩子满足。
     * 所以你应该输出 1。
     * <p>
     * 示例 2:
     * 输入: g = [1,2], s = [1,2,3]
     * 输出: 2
     * 解释:
     * 你有两个孩子和三块小饼干，2 个孩子的胃口值分别是 1,2。
     * 你拥有的饼干数量和尺寸都足以让所有孩子满足。
     * 所以你应该输出 2。
     */
    @Test
    void findContentChildren() {
        Assertions.assertEquals(1, GreedyUtil.findContentChildren(new int[]{1, 2, 3}, new int[]{1, 1}));
        Assertions.assertEquals(2, GreedyUtil.findContentChildren(new int[]{1, 2}, new int[]{1, 2, 3}));
    }

    /**
     * 【分配资源类型】贪心
     * 你有一组孩子，每个孩子有一个“胃口值” g[i]。你还有一组饼干，每块饼干有一个大小 s[j]。
     * 每个孩子最多可以拿一块饼干，并且只有当饼干大小 大于等于 孩子的胃口值时，他才会满意。
     * <p>
     * 不同的是，现在饼干可以 【重复使用任意次数】，求让最多孩子满意的数量。
     * 输入：g = [1,2,3], s = [1,2]
     * 输出：2
     * 解释：
     * - 孩子胃口 1 -> 饼干 1
     * - 孩子胃口 2 -> 饼干 2
     * - 孩子胃口 3 -> 没有饼干满足
     */
    @Test
    void findContentChildren2() {
        Assertions.assertEquals(2, GreedyUtil.findContentChildren2(new int[]{1, 2, 3}, new int[]{1, 2}));
    }

    /**
     * 自己出题：分饼干问题基础上，如果每个小孩最多可以拿两块饼干，每个饼干只有一块，返回做多拿到饼干的小孩数
     * 输入：g = [1, 5, 7] , s = [1, 2, 3, 4]
     * 输出：2
     */
    @Test
    void findContentChildren3() {
        Assertions.assertEquals(2, GreedyUtil.findContentChildren3(new int[]{1, 5, 7}, new int[]{1, 2, 3, 4}));
    }

    /**
     * 【分配资源类型】贪心
     * 分发糖果 (LeetCode 135 Candy)，这道题在贪心里面非常经典。
     * <p>
     * 有 n 个孩子站成一排，每个孩子有一个评分 ratings[i]。
     * 要求：
     * 1.	每个孩子至少分到 1 个糖果。
     * 2.	相邻的孩子，评分高的必须分得更多的糖果。
     * <p>
     * 输入: ratings = [1,2,2]
     * 输出: 4
     * 解释: 分发方案是 [1,2,1]。
     */
    @Test
    void candy() {
        Assertions.assertEquals(5, GreedyUtil.candy(new int[]{1, 0, 2}));
    }

    /**
     * 【资源分配类型】贪心
     * 860. 柠檬水找零
     * 在柠檬水摊上，每一杯柠檬水的售价为 5 美元。顾客排队购买你的产品，（按账单 bills 支付的顺序）一次购买一杯。
     * 每位顾客只买一杯柠檬水，【然后向你付 5 美元、10 美元或 20 美元】。你必须给每个顾客正确找零，也就是说净交易是每位顾客向你支付 5 美元。
     * 注意，一开始你手头没有任何零钱。
     * 给你一个整数数组 bills ，其中 bills[i] 是第 i 位顾客付的账。如果你能给每位顾客正确找零，返回 true ，否则返回 false 。
     * <p>
     * 示例 1：
     * 输入：bills = [5,5,5,10,20]
     * 输出：true
     * 解释：
     * 前 3 位顾客那里，我们按顺序收取 3 张 5 美元的钞票。
     * 第 4 位顾客那里，我们收取一张 10 美元的钞票，并返还 5 美元。
     * 第 5 位顾客那里，我们找还一张 10 美元的钞票和一张 5 美元的钞票。
     * 由于所有客户都得到了正确的找零，所以我们输出 true。
     * <p>
     * 示例 2：
     * 输入：bills = [5,5,10,10,20]
     * 输出：false
     * 解释：
     * 前 2 位顾客那里，我们按顺序收取 2 张 5 美元的钞票。
     * 对于接下来的 2 位顾客，我们收取一张 10 美元的钞票，然后返还 5 美元。
     * 对于最后一位顾客，我们无法退回 15 美元，因为我们现在只有两张 10 美元的钞票。
     * 由于不是每位顾客都得到了正确的找零，所以答案是 false。
     */
    @Test
    void lemonadeChange() {
        Assertions.assertFalse(GreedyUtil.lemonadeChange(new int[]{5, 5, 10, 10, 20}));
        Assertions.assertFalse(GreedyUtil.lemonadeChange2(new int[]{5, 5, 10, 10, 20}));
    }

    /**
     * 【区间类型】贪心
     * 无重叠区间（LeetCode 435）
     * <p>
     * 题目描述：
     * •	给你一组区间 intervals = [[start1,end1],[start2,end2],...]
     * •	删除最少的区间，使剩下的区间互不重叠。
     * •	返回最少需要删除的区间数。
     * <p>
     * 输入: intervals = [[1,2],[2,3],[3,4],[1,3]]
     * 输出: 1
     * 解释: 删除 [1,3] 后，剩余区间互不重叠。
     */
    @Test
    void eraseOverlapIntervals() {
        Assertions.assertEquals(1, GreedyUtil.eraseOverlapIntervals(new int[][]{
                new int[]{1, 2}, new int[]{2, 3}, new int[]{3, 4}, new int[]{1, 3}
        }));
        Assertions.assertEquals(1, GreedyUtil.eraseOverlapIntervalsWithHeadASC(new int[][]{
                new int[]{1, 2}, new int[]{2, 3}, new int[]{3, 4}, new int[]{1, 3}
        }));
    }

    /**
     * 【区间类型】贪心
     * 题目：452. 用最少数量的箭引爆气球（LeetCode 中等）
     * <p>
     * 题目描述：
     * 在二维平面上有许多气球，用水平直线射出的箭可以引爆它们。
     * 气球的范围用区间 [x_start, x_end] 表示，一个气球如果在点 x 被射穿（x_start <= x <= x_end），就会爆炸。
     * <p>
     * 求最少需要几支箭，才能引爆所有气球。
     * <p>
     * 输入: points = [[10,16],[2,8],[1,6],[7,12]]
     * 输出: 2
     * 解释: 可以在 x=6 射一箭爆 `[2,8]` `[1,6]`，再在 x=12 射一箭爆 `[7,12]` `[10,16]`
     * <p>
     * 输入: points = [[1,2],[3,4],[5,6],[7,8]]
     * 输出: 4
     */
    @Test
    void minOverlapIntervals() {
        Assertions.assertEquals(2, GreedyUtil.minOverlapIntervals(new int[][]{
                new int[]{10, 16}, new int[]{2, 8}, new int[]{1, 6}, new int[]{7, 12}
        }));
    }

    /**
     * 【区间类型】贪心
     * 题目：区间覆盖最少次数
     * <p>
     * 描述：
     * 给定一个区间数组intervals，每个区间表示数轴上的一段连续区域。你需要选择最少的区间，使得它们的并集覆盖整个数轴上的某个目标区间[L, R]。
     * 输入: intervals = [[1, 3], [2, 4], [3, 6], [5, 8], [7, 9]], target = [2, 8]
     * 输出: 3
     * 解释: 选择区间 [2, 4], [3, 6], [5, 8] 可以覆盖目标区间 [2, 8]
     */
    @Test
    void minOverlapIntervals2() {
        Assertions.assertEquals(3, GreedyUtil.minOverlapIntervals2(new int[][]{
                new int[]{1, 3}, new int[]{2, 4}, new int[]{3, 6}, new int[]{5, 8}, new int[]{7, 9}
        }, new int[]{2, 8}));
    }

    /**
     * 【区间类型】贪心
     * 56. 合并区间
     * 以数组 intervals 表示若干个区间的集合，其中单个区间为 intervals[i] = [starti, endi] 。
     * 请你合并所有重叠的区间，并返回 一个不重叠的区间数组，该数组需恰好覆盖输入中的所有区间 。
     * <p>
     * 示例 1：
     * 输入：intervals = [[1,3],[2,6],[8,10],[15,18]]
     * 输出：[[1,6],[8,10],[15,18]]
     * 解释：区间 [1,3] 和 [2,6] 重叠, 将它们合并为 [1,6].
     * <p>
     * 示例 2：
     * 输入：intervals = [[1,4],[4,5]]
     * 输出：[[1,5]]
     * 解释：区间 [1,4] 和 [4,5] 可被视为重叠区间。
     * <p>
     * 示例 3：
     * 输入：intervals = [[4,7],[1,4]]
     * 输出：[[1,7]]
     * 解释：区间 [1,4] 和 [4,7] 可被视为重叠区间。
     */
    @Test
    void merge() {
        Assertions.assertArrayEquals(new int[][]{
                new int[]{1, 6}, new int[]{8, 10}, new int[]{15, 18}
        }, GreedyUtil.merge(new int[][]{
                new int[]{1, 3}, new int[]{2, 6}, new int[]{8, 10}, new int[]{15, 18}
        }));
        Assertions.assertArrayEquals(new int[][]{
                new int[]{1, 5}
        }, GreedyUtil.merge(new int[][]{
                new int[]{1, 4}, new int[]{4, 5}
        }));
    }

    /**
     * 763. 划分字母区间
     * 给你一个字符串 s 。我们要把这个字符串划分为【尽可能多】的片段，同一字母最多出现在一个片段中。
     * 例如，字符串 "ababcc" 能够被分为 ["abab", "cc"]，但类似 ["aba", "bcc"] 或 ["ab", "ab", "cc"] 的划分是非法的。
     * 注意，划分结果需要满足：将所有划分结果按顺序连接，得到的字符串仍然是 s 。
     * 返回一个表示每个字符串片段的长度的列表。
     * <p>
     * 示例 1：
     * 输入：s = "ababcbacadefegdehijhklij"
     * 输出：[9,7,8]
     * 解释：
     * 划分结果为 "ababcbaca"、"defegde"、"hijhklij" 。
     * 每个字母最多出现在一个片段中。
     * 像 "ababcbacadefegde", "hijhklij" 这样的划分是错误的，因为划分的片段数较少。
     * 示例 2：
     * <p>
     * 输入：s = "eccbbbbdec"
     * 输出：[10]
     */
    @Test
    void partitionLabels() {
        Assertions.assertEquals(Arrays.asList(9, 7, 8), GreedyUtil.partitionLabels("ababcbacadefegdehijhklij"));
        Assertions.assertEquals(Collections.singletonList(10), GreedyUtil.partitionLabels("eccbbbbdec"));
    }

    /**
     * 【资源调度】贪心
     * 题目：任务调度器 II（Task Scheduler with cooldown）
     * <p>
     * 给定一组任务 tasks，每个任务用一个字符表示，同一类型任务之间必须间隔 n 个单位时间。
     * 每个单位时间可以执行一个任务或等待。求完成所有任务的最少时间。
     * tasks = ['A','A','A','B','B','C'], n = 2
     * 输出: 7
     * 解释: 一种最优调度方案: A -> B -> C -> A -> B -> idle -> A
     */
    @Test
    void cooldown() {
        Assertions.assertEquals(7, GreedyUtil.cooldown(new char[]{'A', 'A', 'A', 'B', 'B', 'C'}, 2));
    }

    /**
     * 【资源调度】贪心
     * 给你一个数组 tasks，其中每个元素是一个任务（用整数表示任务的类型）。执行每个任务的时间是 1 单位。
     * 你必须遵守以下规则：【不改变任务执行顺序】
     * 相同类型的任务之间必须至少间隔 space 单位时间。
     * 其他任务或空闲都算在间隔里。
     * 请你返回完成所有任务所需的最少时间。
     * <p>
     * 输入: tasks = [1,2,1,2,3,1], space = 3
     * 输出: 9
     * 解释:
     * 执行顺序：1 2 idle idle 1 2 3 idle 1
     * 总时间 = 9
     */
    @Test
    void cooldown2() {
        Assertions.assertEquals(9, GreedyUtil.cooldown2(new int[]{1, 2, 1, 2, 3, 1}, 3));
    }

    /**
     * 【调度资源】贪心（实际上这是区间问题）
     * 会议室 I（LeetCode 252）
     * <p>
     * 给定一组区间 intervals，每个区间 [start, end) 表示会议的起止时间。
     * 判断是否能参加所有会议（即区间是否两两不重叠）。
     * 输入: [[0,30],[5,10],[15,20]]
     * 输出: false
     * <p>
     * 输入: [[7,10],[2,4]]
     * 输出: true
     */
    @Test
    void meeting() {
        Assertions.assertFalse(GreedyUtil.meeting(new int[][]{
                new int[]{0, 30}, new int[]{5, 10}, new int[]{15, 20}
        }));
    }

    /**
     * 【调度资源】贪心（最小堆问题）
     * 最少需要多少个房间，才能让所有会议同时进行
     */
    @Test
    void meetingRoom() {
        Assertions.assertEquals(2, GreedyUtil.meetingRoom(new int[][]{
                new int[]{0, 30}, new int[]{5, 10}, new int[]{15, 20}
        }));
        Assertions.assertEquals(2, GreedyUtil.meetingRoom2(new int[][]{
                new int[]{0, 30}, new int[]{5, 10}, new int[]{15, 20}
        }));
    }

    /**
     * 【调度资源】贪心
     * 题目：车队（Car Fleet）
     * 有一条长为 target 的路，n 辆车位于不同的起点位置 position[i]，每辆车有不同的速度 speed[i]。所有车辆同时出发，方向相同，驶向终点。
     * <p>
     * 规则：
     * 如果一辆车追上前方的车，它们会形成一个 车队，以较慢的速度继续行驶。
     * 车队一旦形成，就不会分裂。
     * 问：到达终点时，共有多少个 车队？
     * <p>
     * 输入: target = 12, position = [10,8,0,5,3], speed = [2,4,1,1,3]
     * 输出: 3
     * 解释:
     * - 位置 10，速度 2 → 到达时间 = 1
     * - 位置 8，速度 4 → 到达时间 = 1
     * → 这两个会合并成一个车队
     * - 位置 0，速度 1 → 到达时间 = 12
     * - 位置 5，速度 1 → 到达时间 = 7
     * - 位置 3，速度 3 → 到达时间 = 3
     * → 最后得到 3 个车队
     */
    @Test
    void carFleet() {
        Assertions.assertEquals(3, GreedyUtil.carFleet(12, new int[]{10, 8, 0, 5, 3}, new int[]{2, 4, 1, 1, 3}));
    }

    /**
     * 【调度资源】贪心（局部最优解：总是在可达范围内选油量最大的那个加油站加油，直到加满或无法加满或无法到达终点）
     * 题目：最小加油次数
     * <p>
     * 一辆汽车要从起点开到终点，初始油量为 startFuel，终点距离为 target。
     * 路上有若干个加油站，每个加油站位置为 position[i]，能加油量为 fuel[i]。
     * <p>
     * 要求： 返回到达终点所需的 最少加油次数。如果无法到达终点，返回 -1。
     * <p>
     * 输入: target = 100, startFuel = 10, stations = [[10,60],[20,30],[30,30],[60,40]]
     * 输出: 2
     * 解释:
     * - 出发时油量 = 10，只能到 10 公里处。
     * - 在第一个加油站加油 60，当前油量 = 60，能到 70 公里。
     * - 在第三个加油站加油 30，当前油量 = 60，能到 100 公里。
     * - 共加油 2 次。
     */
    @Test
    void gasOil() {
        Assertions.assertEquals(2, GreedyUtil.gasOil(
                100, 10, new int[][]{new int[]{10, 60}, new int[]{20, 30}, new int[]{30, 30}, new int[]{60, 40}}
        ));
    }

    /**
     * 【调度资源】贪心（在可执行的任务中选执行时间最短的）
     * 任务调度器 II（LeetCode 1834 简化版）
     * 有 n 个任务，每个任务有两个属性：
     * enqueueTime[i]：第 i 个任务进入任务队列的时间
     * processingTime[i]：处理任务需要的时间
     * 如果 CPU 空闲，且任务队列中没有需要执行的任务，则 CPU 保持空闲状态。
     * 如果 CPU 空闲，但任务队列中有需要执行的任务，则 CPU 将会选择 【执行时间最短】 的任务开始执行。
     * 如果多个任务具有同样的最短执行时间，则选择【下标最小的任务】开始执行。
     * 一旦某项任务开始执行，CPU 在 执行完整个任务 前都不会停止。
     * CPU 可以在完成一项任务后，立即开始执行一项新任务。
     * 返回任务完成的顺序（任务的下标序列）。
     * <p>
     * tasks = [[1,2],[2,4],[3,2],[4,1]]
     * [0,2,3,1]
     */
    @Test
    void executeOrder() {
        Assertions.assertArrayEquals(new int[]{1, 2, 3, 0}, GreedyUtil.executeOrder(new int[][]{
                new int[]{2, 4}, new int[]{1, 2}, new int[]{3, 2}, new int[]{4, 1}}
        ));
        Assertions.assertArrayEquals(new int[]{0, 3, 5, 4, 1, 2}, GreedyUtil.executeOrder(new int[][]{
                new int[]{1, 1}, new int[]{1, 3}, new int[]{2, 3}, new int[]{2, 2}, new int[]{3, 2}, new int[]{4, 1}}
        ));
    }

    /**
     * 【构造类型】贪心
     * 406. 根据身高重建队列
     * 假设有打乱顺序的一群人站成一个队列，数组 people 表示队列中一些人的属性（不一定按顺序）。
     * 每个 people[i] = [hi, ki] 表示第 i 个人的身高为 hi ，前面 正好 有 ki 个身高大于或等于 hi 的人。
     * 请你重新构造并返回输入数组 people 所表示的队列。返回的队列应该格式化为数组 queue ，
     * 其中 queue[j] = [hj, kj] 是队列中第 j 个人的属性（queue[0] 是排在队列前面的人）。
     * <p>
     * 示例 1：
     * 输入：people = [[7,0],[4,4],[7,1],[5,0],[6,1],[5,2]]
     * 输出：[[5,0],[7,0],[5,2],[6,1],[4,4],[7,1]]
     * 解释：
     * 编号为 0 的人身高为 5 ，没有身高更高或者相同的人排在他前面。
     * 编号为 1 的人身高为 7 ，没有身高更高或者相同的人排在他前面。
     * 编号为 2 的人身高为 5 ，有 2 个身高更高或者相同的人排在他前面，即编号为 0 和 1 的人。
     * 编号为 3 的人身高为 6 ，有 1 个身高更高或者相同的人排在他前面，即编号为 1 的人。
     * 编号为 4 的人身高为 4 ，有 4 个身高更高或者相同的人排在他前面，即编号为 0、1、2、3 的人。
     * 编号为 5 的人身高为 7 ，有 1 个身高更高或者相同的人排在他前面，即编号为 1 的人。
     * 因此 [[5,0],[7,0],[5,2],[6,1],[4,4],[7,1]] 是重新构造后的队列。
     * <p>
     * 示例 2：
     * 输入：people = [[6,0],[5,0],[4,0],[3,2],[2,2],[1,4]]
     * 输出：[[4,0],[5,0],[2,2],[3,2],[1,4],[6,0]]
     */
    @Test
    void reconstructQueue() {
        Assertions.assertArrayEquals(new int[][]{
                new int[]{5, 0},
                new int[]{7, 0},
                new int[]{5, 2},
                new int[]{6, 1},
                new int[]{4, 4},
                new int[]{7, 1},
        }, GreedyUtil.reconstructQueue(new int[][]{
                new int[]{7, 0},
                new int[]{4, 4},
                new int[]{7, 1},
                new int[]{5, 0},
                new int[]{6, 1},
                new int[]{5, 2}
        }));
    }

    /**
     * 【构造类型】贪心
     * 738. 单调递增的数字
     * 当且仅当每个相邻位数上的数字 x 和 y 满足 x <= y 时，我们称这个整数是单调递增的。
     * 给定一个整数 n ，返回 小于或等于 n 的最大数字，且数字呈 单调递增 。
     * <p>
     * 示例 1:
     * 输入: n = 10
     * 输出: 9
     * <p>
     * 示例 2:
     * 输入: n = 1234
     * 输出: 1234
     * <p>
     * 示例 3:
     * 输入: n = 332
     * 输出: 299
     */
    @Test
    void monotoneIncreasingDigits() {
        Assertions.assertEquals(1234, GreedyUtil.monotoneIncreasingDigits(1234));
//        Assertions.assertEquals(9, GreedyUtil.monotoneIncreasingDigits(10));
//        Assertions.assertEquals(299, GreedyUtil.monotoneIncreasingDigits(332));
    }

    /**
     * 968. 监控二叉树 HARD
     * 给定一个二叉树，我们在树的节点上安装摄像头。
     * 节点上的每个摄影头都可以监视其父对象、自身及其直接子对象。
     * 计算监控树的所有节点所需的最小摄像头数量。
     * <p>
     * 示例 1：
     * 输入：[0,0,null,0,0]
     * 输出：1
     * 解释：如图所示，一台摄像头足以监控所有节点。
     * <p>
     * 示例 2：
     * 输入：[0,0,null,0,null,0,null,null,0]
     * 输出：2
     * 解释：需要至少两个摄像头来监视树的所有节点。 上图显示了摄像头放置的有效位置之一。
     * <p>
     * 提示：
     * 给定树的节点数的范围是 [1, 1000]。
     * 每个节点的值都是 0。
     */
    @Test
    void minCameraCover() {
        TreeNode root = new TreeNode(1);
        TreeNode node1 = new TreeNode(2);
        TreeNode node2 = new TreeNode(3);
        TreeNode node3 = new TreeNode(4);
        root.left = node1;
        root.left.left = node2;
        root.left.right = node3;
        Assertions.assertEquals(1, GreedyUtil.minCameraCover(root));
    }

    /**
     * 53. 最大子数组和 （也是经典的动态规划题）
     * 给你一个整数数组 nums ，请你找出一个具有最大和的连续子数组（子数组最少包含一个元素），返回其最大和。
     * 子数组是数组中的一个连续部分。
     * <p>
     * 示例 1：
     * 输入：nums = [-2,1,-3,4,-1,2,1,-5,4]
     * 输出：6
     * 解释：连续子数组 [4,-1,2,1] 的和最大
     * <p>
     * 示例 2：
     * 输入：nums = [1]
     * 输出：1
     * <p>
     * 示例 3：
     * 输入：nums = [5,4,-1,7,8]
     * 输出：23
     */
    @Test
    void maxSubArray() {
        Assertions.assertEquals(6, GreedyUtil.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        Assertions.assertEquals(6, GreedyUtil.maxSubArrayDP(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
    }

    /**
     * 376. 摆动序列
     * 如果连续数字之间的差严格地在正数和负数之间交替，则数字序列称为 摆动序列 。第一个差（如果存在的话）可能是正数或负数。
     * 仅有一个元素或者含两个不等元素的序列也视作摆动序列。
     * 例如， [1, 7, 4, 9, 2, 5] 是一个 摆动序列 ，因为差值 (6, -3, 5, -7, 3) 是正负交替出现的。
     * 相反，[1, 4, 7, 2, 5] 和 [1, 7, 4, 5, 5] 不是摆动序列，第一个序列是因为它的前两个差值都是正数，第二个序列是因为它的最后一个差值为零。
     * 子序列 可以通过从原始序列中删除一些（也可以不删除）元素来获得，剩下的元素保持其原始顺序。
     * 给你一个整数数组 nums ，返回 nums 中作为 摆动序列 的 【最长子序列的长度】 。
     * <p>
     * 示例 1：
     * 输入：nums = [1,7,4,9,2,5]
     * 输出：6
     * 解释：整个序列均为摆动序列，各元素之间的差值为 (6, -3, 5, -7, 3) 。
     * <p>
     * 示例 2：
     * 输入：nums = [1,17,5,10,13,15,10,5,16,8]
     * 输出：7
     * 解释：这个序列包含几个长度为 7 摆动序列。
     * 其中一个是 [1, 17, 10, 13, 10, 16, 8] ，各元素之间的差值为 (16, -7, 3, -3, 6, -8) 。
     * <p>
     * 示例 3：
     * 输入：nums = [1,2,3,4,5,6,7,8,9]
     * 输出：2
     */
    @Test
    void wiggleMaxLength() {
        Assertions.assertEquals(7, GreedyUtil.wiggleMaxLength(new int[]{1, 17, 5, 10, 13, 15, 10, 5, 16, 8}));
    }

    /**
     * 122. 买卖股票的最佳时机 II
     * 给你一个整数数组 prices ，其中 prices[i] 表示某支股票第 i 天的价格。
     * 在每一天，你可以决定是否购买和/或出售股票。你在任何时候 最多 只能持有 一股 股票。然而，你可以在 同一天 多次买卖该股票，
     * 但要确保你持有的股票不超过一股。
     * 返回 你能获得的 最大 利润 。
     * <p>
     * 示例 1：
     * 输入：prices = [7,1,5,3,6,4]
     * 输出：7
     * 解释：在第 2 天（股票价格 = 1）的时候买入，在第 3 天（股票价格 = 5）的时候卖出, 这笔交易所能获得利润 = 5 - 1 = 4。
     * 随后，在第 4 天（股票价格 = 3）的时候买入，在第 5 天（股票价格 = 6）的时候卖出, 这笔交易所能获得利润 = 6 - 3 = 3。
     * 最大总利润为 4 + 3 = 7 。
     * <p>
     * 示例 2：
     * 输入：prices = [1,2,3,4,5]
     * 输出：4
     * 解释：在第 1 天（股票价格 = 1）的时候买入，在第 5 天 （股票价格 = 5）的时候卖出, 这笔交易所能获得利润 = 5 - 1 = 4。
     * 最大总利润为 4 。
     * <p>
     * 示例 3：
     * 输入：prices = [7,6,4,3,1]
     * 输出：0
     * 解释：在这种情况下, 交易无法获得正利润，所以不参与交易可以获得最大利润，最大利润为 0。
     */
    @Test
    void maxProfit() {
        Assertions.assertEquals(7, GreedyUtil.maxProfit(new int[]{7, 1, 5, 3, 6, 4}));
        Assertions.assertEquals(7, GreedyUtil.maxProfitDP(new int[]{7, 1, 5, 3, 6, 4}));
    }

    /**
     * 1005. K 次取反后最大化的数组和
     * 给你一个整数数组 nums 和一个整数 k ，按以下方法修改该数组：
     * 选择某个下标 i 并将 nums[i] 替换为 -nums[i] 。
     * 重复这个过程恰好 k 次。可以多次选择同一个下标 i 。
     * 以这种方式修改数组后，返回数组 【可能的最大和】 。
     * <p>
     * 示例 1：
     * 输入：nums = [4,2,3], k = 1
     * 输出：5
     * 解释：选择下标 1 ，nums 变为 [4,-2,3] 。
     * <p>
     * 示例 2：
     * 输入：nums = [3,-1,0,2], k = 3
     * 输出：6
     * 解释：选择下标 (1, 2, 2) ，nums 变为 [3,1,0,2] 。
     * <p>
     * 示例 3：
     * 输入：nums = [2,-3,-1,5,-4], k = 2
     * 输出：13
     * 解释：选择下标 (1, 4) ，nums 变为 [2,3,-1,5,4] 。
     */
    @Test
    void largestSumAfterKNegations() {
        Assertions.assertEquals(5, GreedyUtil.largestSumAfterKNegations(new int[]{4, 2, 3}, 1));
        Assertions.assertEquals(5, GreedyUtil.largestSumAfterKNegationsHeap(new int[]{4, 2, 3}, 1));
    }
}