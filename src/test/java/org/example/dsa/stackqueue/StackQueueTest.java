package org.example.dsa.stackqueue;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Stack;

class StackQueueTest {
    private final MiniStackUtil miniStackUtil = new MiniStackUtil();

    /**
     * 实现一个mini stack功能，返回stack最小值
     */
    @Test
    void miniStack() {
        miniStackUtil.push(3);
        miniStackUtil.push(11);
        miniStackUtil.push(2);
        miniStackUtil.push(1);
        miniStackUtil.push(2);
        miniStackUtil.push(1);

        miniStackUtil.pop();
        Assertions.assertEquals(1, miniStackUtil.min());

        miniStackUtil.pop();
        Assertions.assertEquals(1, miniStackUtil.min());

        miniStackUtil.pop();
        Assertions.assertEquals(2, miniStackUtil.min());

        miniStackUtil.pop();
        Assertions.assertEquals(3, miniStackUtil.min());

        miniStackUtil.push(11);
        Assertions.assertEquals(3, miniStackUtil.min());

        miniStackUtil.push(2);
        Assertions.assertEquals(2, miniStackUtil.min());

        miniStackUtil.push(3);
        Assertions.assertEquals(2, miniStackUtil.min());
    }

    /**
     * 使用链表构建queue，操作O(1)
     */
    @Test
    void queueCreatedByNode() {
        MyQueue3 myQueue = new MyQueue3();
        myQueue.push(1);
        myQueue.push(2);
        myQueue.push(3);
        myQueue.push(4);
        Assertions.assertEquals(1, myQueue.pop());
        Assertions.assertEquals(2, myQueue.pop());
        Assertions.assertEquals(3, myQueue.pop());
        Assertions.assertEquals(4, myQueue.peek());
        Assertions.assertEquals(4, myQueue.pop());
        Assertions.assertTrue(myQueue.isEmpty());
    }

    /**
     * 使用数组构建queue，操作O(1)
     */
    @Test
    void queueCreatedByArray() {
        MyArrayQueue myQueue = new MyArrayQueue(4);
        myQueue.push(1);
        myQueue.push(2);
        myQueue.push(3);
        myQueue.push(4);
        Assertions.assertTrue(myQueue.isFull());
        Assertions.assertEquals(1, myQueue.pop());
        Assertions.assertEquals(2, myQueue.pop());
        Assertions.assertEquals(3, myQueue.pop());
        Assertions.assertEquals(4, myQueue.peek());
        Assertions.assertEquals(4, myQueue.pop());
        Assertions.assertTrue(myQueue.isEmpty());
    }

    /**
     * 使用两个stack构建queue，操作O(1)
     */
    @Test
    void queueCreatedByStack() {
        MyQueue2 myQueue = new MyQueue2();
        myQueue.push(1);
        myQueue.push(2);
        Assertions.assertEquals(1, myQueue.pop());
        myQueue.push(3);
        myQueue.push(4);
        Assertions.assertEquals(2, myQueue.pop());
        Assertions.assertEquals(3, myQueue.pop());
        Assertions.assertEquals(4, myQueue.peek());
        Assertions.assertEquals(4, myQueue.pop());
        Assertions.assertTrue(myQueue.isEmpty());
    }

    /**
     * 使用单向链表创建stack
     */
    @Test
    void stackCreatedByNode() {
        MyStack stack = new MyStack();
        stack.push(1);
        stack.push(2);
        Assertions.assertEquals(2, stack.pop());
        stack.push(3);
        stack.push(4);
        Assertions.assertEquals(4, stack.pop());
        Assertions.assertEquals(3, stack.pop());
        Assertions.assertEquals(1, stack.peek());
        Assertions.assertEquals(1, stack.pop());
        Assertions.assertTrue(stack.isEmpty());
    }

    /**
     * 使用一个queue创建stack
     */
    @Test
    void stackCreatedByQueue() {
        MyStack2 stack = new MyStack2();
        stack.push(1);
        stack.push(2);
        Assertions.assertEquals(2, stack.pop());
        stack.push(3);
        stack.push(4);
        Assertions.assertEquals(4, stack.pop());
        Assertions.assertEquals(3, stack.pop());
        Assertions.assertEquals(1, stack.peek());
        Assertions.assertEquals(1, stack.pop());
        Assertions.assertTrue(stack.isEmpty());
    }

    /**
     * 给定一个只包括 '('，')'，'{'，'}'，'['，']' 的字符串 s ，判断字符串是否有效。
     * 有效字符串需满足：左括号必须用相同类型的右括号闭合。左括号必须以正确的顺序闭合。每个右括号都有一个对应的相同类型的左括号。
     * <p>
     * 示例 1：
     * 输入：s = "()"
     * 输出：true
     * <p>
     * 示例 2：
     * 输入：s = "()[]{}"
     * 输出：true
     * <p>
     * 示例 3：
     * 输入：s = "(]"
     * 输出：false
     * <p>
     * 示例 4：
     * 输入：s = "([])"
     * 输出：true
     */
    @Test
    void isValid() {
        Assertions.assertTrue(StackQueueUtil.isValid("()"));
        Assertions.assertTrue(StackQueueUtil.isValid("()[]{}"));
        Assertions.assertFalse(StackQueueUtil.isValid("(]"));
        Assertions.assertTrue(StackQueueUtil.isValid("([])"));
    }

    /**
     * 给出由小写字母组成的字符串 s，重复项删除操作会选择两个相邻且相同的字母，并删除它们。
     * 在 s 上反复执行重复项删除操作，直到无法继续删除。
     * 在完成所有重复项删除操作后返回最终的字符串。答案保证唯一。
     * <p>
     * 示例：
     * 输入："abbaca"
     * 输出："ca"
     * 解释：
     * 例如，在 "abbaca" 中，我们可以删除 "bb" 由于两字母相邻且相同，这是此时唯一可以执行删除操作的重复项。之后我们得到字符串 "aaca"，
     * 其中又只有 "aa" 可以执行重复项删除操作，所以最后的字符串为 "ca"。
     */
    @Test
    void removeDuplicates() {
        Assertions.assertEquals("ca", StackQueueUtil.removeDuplicates("abbaca"));
    }

    /**
     * 给你一个字符串数组 tokens ，表示一个根据 逆波兰表示法 表示的算术表达式。
     * 请你计算该表达式。返回一个表示表达式值的整数。
     * 注意：
     * 有效的算符为 '+'、'-'、'*' 和 '/' 。
     * 每个操作数（运算对象）都可以是一个整数或者另一个表达式。
     * 两个整数之间的除法总是 向零截断 。
     * 表达式中不含除零运算。
     * 输入是一个根据【逆波兰】表示法表示的算术表达式。
     * 答案及所有中间计算结果可以用 32 位 整数表示。
     * <p>
     * 示例 1：
     * 输入：tokens = ["2","1","+","3","*"]
     * 输出：9
     * 解释：该算式转化为常见的中缀算术表达式为：((2 + 1) * 3) = 9
     * <p>
     * 示例 2：
     * 输入：tokens = ["4","13","5","/","+"]
     * 输出：6
     * 解释：该算式转化为常见的中缀算术表达式为：(4 + (13 / 5)) = 6
     */
    @Test
    void evalRPN() {
        Assertions.assertEquals(9, StackQueueUtil.evalRPN(new String[]{"2", "1", "+", "3", "*"}));
        Assertions.assertEquals(6, StackQueueUtil.evalRPN(new String[]{"4", "13", "5", "/", "+"}));
    }

    /**
     * 排序 stack
     */
    @Test
    void sortStack() {
        Stack<Integer> stack = new Stack<>();
        stack.push(3);
        stack.push(1);
        stack.push(4);
        stack.push(2);
        StackQueueUtil.sortStack(stack);

        Assertions.assertEquals(4, stack.pop());
        Assertions.assertEquals(3, stack.pop());
        Assertions.assertEquals(2, stack.pop());
        Assertions.assertEquals(1, stack.pop());
    }

    /**
     * 不借用额外的数据结构，用递归函数和栈操作实现逆序一个栈
     */
    @Test
    void reverse() {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        StackQueueUtil.reverse(stack);
        Assertions.assertEquals(1, stack.pop());
        Assertions.assertEquals(2, stack.pop());
        Assertions.assertEquals(3, stack.pop());
        Assertions.assertEquals(4, stack.pop());
    }

    /**
     * 队列问题
     * 给你一个整数数组 nums，有一个大小为 k 的滑动窗口从数组的最左侧移动到数组的最右侧。
     * 你只可以看到在滑动窗口内的 k 个数字。滑动窗口每次只向右移动一位。
     * 返回 滑动窗口中的最大值 。
     * <p>
     * 示例 1：
     * 输入：nums = [1,3,-1,-3,5,3,6,7], k = 3
     * 输出：[3,3,5,5,6,7]
     * 解释：
     * 滑动窗口的位置                最大值
     * ---------------               -----
     * [1  3  -1] -3  5  3  6  7      3
     * 1 [3  -1  -3] 5  3  6  7       3
     * 1  3 [-1  -3  5] 3  6  7       5
     * 1  3  -1 [-3  5  3] 6  7       5
     * 1  3  -1  -3 [5  3  6] 7       6
     * 1  3  -1  -3  5 [3  6  7]      7
     * <p>
     * 示例 2：
     * 输入：nums = [1], k = 1
     * 输出：[1]
     */
    @Test
    void maxSlidingWindow() {
        Assertions.assertArrayEquals(new int[]{3, 3, 5, 5, 6, 7},
                StackQueueUtil.maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3));
        Assertions.assertArrayEquals(new int[]{1}, StackQueueUtil.maxSlidingWindow(new int[]{1}, 1));
    }

    /**
     * 猫狗队列问题，提供Pet类和子类Dog, Cat，包含type字段区分类型，实现一个队列：
     * add：将Pet实例放入队列中
     * pollAll：依次弹出所有元素
     * pollDog, pollCat：分别弹出dog和cat实例
     * isEmpty：返回队列是否为空
     * isDogEmpty, isCatEmpty：返回dog是否为空，cat是否为空
     */
    @Test
    void dogCatQueue() {
        DogCatQueue dogCatQueue = new DogCatQueue();
        Pet pet1 = new Pet("dog", 1);
        Pet pet2 = new Pet("cat", 1);
        Pet pet3 = new Pet("dog", 2);
        Pet pet4 = new Pet("cat", 2);
        Pet pet5 = new Pet("dog", 3);
        dogCatQueue.add(pet1);
        dogCatQueue.add(pet2);
        dogCatQueue.add(pet3);
        dogCatQueue.add(pet4);
        dogCatQueue.add(pet5);
        Assertions.assertEquals(1, dogCatQueue.pollDog().getId());
        Pet pet = dogCatQueue.pollAll();
        Assertions.assertEquals(1, pet.getId());
        Assertions.assertEquals("cat", pet.getType());
        Assertions.assertEquals("dog", dogCatQueue.pollAll().getType());
        Assertions.assertEquals(2, dogCatQueue.pollAll().getId());
        Assertions.assertTrue(dogCatQueue.isCatEmpty());
        Assertions.assertEquals(3, dogCatQueue.pollAll().getId());
        Assertions.assertTrue(dogCatQueue.isDogEmpty());
        Assertions.assertTrue(dogCatQueue.isEmpty());
    }

    /**
     * 994. 腐烂的橘子
     * 在给定的 m x n 网格 grid 中，每个单元格可以有以下三个值之一：
     * <p>
     * 值 0 代表空单元格；
     * 值 1 代表新鲜橘子；
     * 值 2 代表腐烂的橘子。
     * 每分钟，腐烂的橘子 周围 4 个方向上相邻 的新鲜橘子都会腐烂。
     * 返回 直到单元格中没有新鲜橘子为止所必须经过的最小分钟数。如果不可能，返回 -1 。
     * <p>
     * 示例 1：
     * 输入：grid = [[2,1,1],[1,1,0],[0,1,1]]
     * 输出：4
     * <p>
     * 示例 2：
     * 输入：grid = [[2,1,1],[0,1,1],[1,0,1]]
     * 输出：-1
     * 解释：左下角的橘子（第 2 行， 第 0 列）永远不会腐烂，因为腐烂只会发生在 4 个方向上。
     */
    @Test
    void orangesRotting() {
        Assertions.assertEquals(4,
                StackQueueUtil.orangesRotting(
                        new int[][]{
                                new int[]{2, 1, 1},
                                new int[]{1, 1, 0},
                                new int[]{0, 1, 1}
                        }
                )
        );
    }

    /**
     * DESCRIPTION
     * You have a grid representing a floor plan with rooms, walls, and gates.
     * The grid is an m x n matrix where each cell contains one of three values:
     * <p>
     * -1 → a wall or obstacle that cannot be passed through
     * 0 → a gate
     * 2147483647 (which is 2^31 - 1, also referred to as INF) → an empty room
     * You are tasked to fill each empty room with its shortest distance to the nearest gate.
     * <p>
     * Distance is measured as the minimum number of steps needed to reach a gate.
     * Movement is only allowed horizontally or vertically (not diagonally).
     * If an empty room cannot reach any gate (blocked by walls), it should remain INF.
     * Input:
     * <p>
     * [[2147483647,-1,0,2147483647],
     * [2147483647,2147483647,2147483647,-1],
     * [2147483647,-1,2147483647,-1],
     * [0,-1,2147483647,2147483647]]
     * Output:
     * <p>
     * [[3,-1,0,1],
     * [2,2,1,-1],
     * [1,-1,2,-1],
     * [0,-1,3,4]]
     * <p>
     * Explanation: Each empty room is filled with its shortest distance to the nearest gate.
     * <p>
     * Constraints:
     * <p>
     * m == rooms.length
     * n == rooms[i].length
     * 1 <= m, n <= 250
     * rooms[i][j] is -1, 0, or 2^31 - 1
     * Note: The algorithm modifies the input grid in-place
     * <p>
     * Movement is only allowed horizontally or vertically
     * <p>
     * Unreachable rooms remain as INF
     */
    @Test
    void wallDoor() {
        Assertions.assertArrayEquals(
                new int[][]{
                        new int[]{3, -1, 0, 1},
                        new int[]{2, 2, 1, -1},
                        new int[]{1, -1, 2, -1},
                        new int[]{0, -1, 3, 4},
                },
                StackQueueUtil.wallDoor(
                        new int[][]{
                                new int[]{2147483647, -1, 0, 2147483647},
                                new int[]{2147483647, 2147483647, 2147483647, -1},
                                new int[]{2147483647, -1, 2147483647, -1},
                                new int[]{0, -1, 2147483647, 2147483647},
                        }
                ));
    }
}