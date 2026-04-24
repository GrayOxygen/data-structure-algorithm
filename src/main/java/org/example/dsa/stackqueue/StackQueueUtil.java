package org.example.dsa.stackqueue;

import java.util.*;

public class StackQueueUtil {
    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char t = stack.pop();
                if ((t == '(' && c != ')') || (t == '[' && c != ']') || (t == '{' && c != '}')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    /*
     * tc: O(n), sc: O(n)
     */
    public static String removeDuplicates(String s) {
        Deque<Character> q = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (!q.isEmpty() && c == q.peek()) {
                q.pop();
            } else {
                q.push(c);
            }
        }
        StringBuffer buffer = new StringBuffer();
        while (!q.isEmpty()) {
            buffer.insert(0, q.pop());
        }
        return buffer.toString();
    }

    public static int evalRPN(String[] strArray) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (String c : strArray) {
            switch (c) {
                case "+": {
                    int second = stack.pop();
                    int first = stack.pop();
                    stack.push(first + second);
                    break;
                }
                case "-": {
                    int second = stack.pop();
                    int first = stack.pop();
                    stack.push(first - second);
                    break;
                }
                case "*": {
                    int second = stack.pop();
                    int first = stack.pop();
                    stack.push(first * second);
                    break;
                }
                case "/": {
                    int second = stack.pop();
                    int first = stack.pop();
                    stack.push(first / second);
                    break;
                }
                default:// 数字
                    stack.push(Integer.parseInt(c));
            }
        }
        return stack.pop();
    }


    /**
     * 使用monotonous queue实现，从左至右，由大到小
     * tc: O(n) (遍历需要n次，但因为每个元素都是被放入队列一次，最多也只会被移除一次，所以O(n)), sc: O(k)
     *
     * @param nums
     * @param k
     * @return
     */
    public static int[] maxSlidingWindow(int[] nums, int k) {
        int[] res = new int[nums.length - k + 1];
        int index = 0;
        // save index
        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < nums.length; i++) {
            // 移除过期元素
            while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) deque.pollFirst();
            // 保持单调递减
            while (!deque.isEmpty() && nums[i] > nums[deque.peekLast()]) deque.pollLast();

            deque.offerLast(i);

            // 4. 当窗口形成时，记录最大值
            if (i >= k - 1) {
                res[index++] = nums[deque.peekFirst()];
            }
        }

        return res;
    }

    /**
     * tc :O(n*n), sc :O(n)
     *
     * @param stack
     */
    public static void sortStack(Stack<Integer> stack) {
        Deque<Integer> reverseStack = new ArrayDeque<>();
        while (!stack.isEmpty()) {
            int cur = stack.pop();
            while (!reverseStack.isEmpty() && cur > reverseStack.peek()) {
                stack.push(reverseStack.pop());
            }
            reverseStack.push(cur);
        }

        for (Integer item : reverseStack) {
            stack.push(item);
        }
    }

    public static void reverse(Stack<Integer> stack) {
        if (stack.isEmpty()) return;
        int bottom = getBottom(stack);
        reverse(stack);
        stack.push(bottom);
    }

    /**
     * 返回bottom，并保存元素相对顺序
     *
     * @param stack
     * @return
     */
    public static int getBottom(Stack<Integer> stack) {
        int top = stack.pop();
        if (stack.isEmpty()) return top;
        int bottom = getBottom(stack);
        stack.push(top);
        return bottom;
    }

    /**
     * BFS，一个个腐烂橘子的影响，有点类似于层序遍历，所以想到BFS，所以用queue
     * 其实这个时间数，就是层级数
     * <p>
     * 每个腐烂橘子扩散
     *
     * @param grid
     * @return
     */
    public static int orangesRotting(int[][] grid) {
        Queue<int[]> queue = new LinkedList<>();
        int fresh = 0;
        int row = grid.length, column = grid[0].length;
        // 初始化
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                if (grid[i][j] == 2) {
                    queue.offer(new int[]{i, j});
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }
        int minutes = 0;
        int[][] dirs = new int[][]{new int[]{0, 1}, new int[]{0, -1}, new int[]{1, 0}, new int[]{-1, 0}};
        while (!queue.isEmpty() && fresh > 0) {
            // BFS：一批批处理或者说一层层处理
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] rotted = queue.poll();
                for (int[] d : dirs) {
                    int r = rotted[0] + d[0];
                    int c = rotted[1] + d[1];
                    if (r >= 0 && r < row && c >= 0 && c < column && grid[r][c] == 1) {
                        grid[r][c] = 2;
                        queue.offer(new int[]{r, c});
                        fresh--;
                    }
                }
            }
            minutes++;
        }
        return minutes;
    }

    /**
     * 橘子问题的变形：从每个gate扩散
     *
     * @param rooms
     * @return
     */
    public static Object[] wallDoor(int[][] rooms) {
        Queue<int[]> queue = new LinkedList<>();
        int row = rooms.length, column = rooms[0].length;
        // 初始化
        for (int i = 0; i < row; i++) {
            for (int j = 0; i < column; j++) {
                if (rooms[i][j] == 0) {// gate
                    queue.offer(new int[]{i, j});
                }
            }
        }
        int[][] dirs = new int[][]{new int[]{0, 1}, new int[]{0, -1}, new int[]{1, 0}, new int[]{-1, 0}};
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            for (int[] d : dirs) {
                int r = cur[0] + d[0];
                int c = cur[1] + d[1];
                // 遇到空房间
                if (r >= 0 && r < row && c >= 0 && c < column && rooms[r][c] == Integer.MIN_VALUE) {
                    // 扩散出来的格子，依赖当前格子
                    rooms[r][c] = rooms[cur[0]][cur[1]] + 1;
                    queue.offer(new int[]{r, c});
                }
            }
        }

        return null;
    }
}