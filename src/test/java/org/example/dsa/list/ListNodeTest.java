package org.example.dsa.list;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ListNodeTest {
    public static boolean isSameList(ListNode a, ListNode b) {
        while (a != null && b != null) {
            if (a.val != b.val) return false;
            a = a.next;
            b = b.next;
        }
        return a == null && b == null;
    }

    @Test
    void remove() {
        ListNode node1 = new ListNode(5);
        ListNode node2 = new ListNode(1);
        ListNode node3 = new ListNode(7);
        ListNode node4 = new ListNode(5);
        ListNode node5 = new ListNode(3);
        ListNode node6 = new ListNode(5);
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        node5.next = node6;

        ListNode expected = new ListNode(1);
        expected.next = new ListNode(7);
        expected.next.next = new ListNode(3);
        Assertions.assertTrue(isSameList(expected, node1.removeWithDummyHead(node1, 5)));

        node1 = new ListNode(5);
        node2 = new ListNode(1);
        node3 = new ListNode(7);
        node4 = new ListNode(5);
        node5 = new ListNode(3);
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;

        Assertions.assertTrue(isSameList(expected, node1.remove(node1, 5)));
    }

    /**
     * 83. 删除排序链表中的重复元素
     * 给定一个已排序的链表的头 head ， 删除所有重复的元素，使每个元素只出现一次 。返回 已排序的链表 。
     * <p>
     * 示例 1：
     * 输入：head = [1,1,2]
     * 输出：[1,2]
     * <p>
     * 示例 2：
     * 输入：head = [1,1,2,3,3]
     * 输出：[1,2,3]
     */
    @Test
    void removeDuplicate() {
        ListNode node1 = new ListNode(1);
        ListNode node2 = new ListNode(1);
        ListNode node3 = new ListNode(2);
        node1.next = node2;
        node2.next = node3;

        ListNode expected = new ListNode(1);
        expected.next = new ListNode(2);
        Assertions.assertTrue(isSameList(expected, node1.removeDuplicate(node1)));
        Assertions.assertTrue(isSameList(expected, node1.removeDuplicate2(node1)));
    }

    /**
     * reverse singly list
     * 输入：head = [1,2,3,4,5]
     * 输出：[5,4,3,2,1]
     * <p>
     * 输入：head = [1,2]
     * 输出：[2,1]
     * <p>
     * 输入：head = []
     * 输出：[]
     */
    @Test
    void reverseList() {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        ListNode output = new ListNode(5);
        output.next = new ListNode(5);
        output.next = new ListNode(4);
        output.next.next = new ListNode(3);
        output.next.next.next = new ListNode(2);
        output.next.next.next.next = new ListNode(1);
        Assertions.assertTrue(isSameList(output, ListUtil.reverse(head)));

        head = new ListNode(1);
        head.next = new ListNode(2);
        output = new ListNode(2);
        output.next = new ListNode(1);
        Assertions.assertTrue(isSameList(output, ListUtil.reverse(head)));

        Assertions.assertTrue(isSameList(null, ListUtil.reverse(null)));
    }

    /**
     * 给你一个链表，删除链表的倒数第 n 个结点，并且返回链表的头结点。
     * <p>
     * 示例 1：
     * 输入：head = [1,2,3,4,5], n = 2
     * 输出：[1,2,3,5]
     * <p>
     * 示例 2：
     * 输入：head = [1], n = 1
     * 输出：[]
     * <p>
     * 示例 3：
     * 输入：head = [1,2], n = 1
     * 输出：[1]
     */
    @Test
    void removeNthFromEnd() {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        ListNode output = new ListNode(1);
        output.next = new ListNode(2);
        output.next.next = new ListNode(3);
        output.next.next.next = new ListNode(5);
        Assertions.assertTrue(isSameList(output, ListUtil.removeNthFromEnd(head, 2)));

        head = new ListNode(1);
        Assertions.assertTrue(isSameList(null, ListUtil.removeNthFromEnd(head, 1)));

        head = new ListNode(1);
        head.next = new ListNode(2);
        output = new ListNode(1);
        Assertions.assertTrue(isSameList(output, ListUtil.removeNthFromEnd(head, 1)));
    }

    /**
     * 链表两两翻转：
     * 如2 5 3 4 1 -> 5 2 4 3 1
     */
    @Test
    void swapPairs() {
        // 2,5,3,4,6,2,2
        ListNode head = new ListNode(2);
        head.next = new ListNode(5);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(6);
        head.next.next.next.next.next = new ListNode(2);
        head.next.next.next.next.next.next = new ListNode(2);
        // 5,2,4,3,2,6,2
        ListNode output = new ListNode(5);
        output.next = new ListNode(2);
        output.next.next = new ListNode(4);
        output.next.next.next = new ListNode(3);
        output.next.next.next.next = new ListNode(2);
        output.next.next.next.next.next = new ListNode(6);
        output.next.next.next.next.next.next = new ListNode(2);
        Assertions.assertTrue(isSameList(output, ListUtil.swapPairs(head)));

        head = new ListNode(1, null);
        output = new ListNode(1, null);
        Assertions.assertTrue(isSameList(output, ListUtil.swapPairs(head)));

        Assertions.assertTrue(isSameList(null, ListUtil.swapPairs(null)));
    }

    /**
     * 给你两个单链表的头节点 headA 和 headB ，请你找出并返回两个单链表相交的起始节点。如果两个链表没有交点，返回 null 。
     * <p>
     * 图示两个链表在节点 c1 开始相交：
     * 题目数据 保证 整个链式结构中不存在环。
     * 注意，函数返回结果后，链表必须 保持其原始结构 。
     * 示例 1：
     * 输入：intersectVal = 8, listA = [4,1,8,4,5], listB = [5,0,1,8,4,5], skipA = 2, skipB = 3
     * 输出：Intersected at '8'
     * <p>
     * 示例 2：
     * 输入：intersectVal = 2, listA = [0,9,1,2,4], listB = [3,2,4], skipA = 3, skipB = 1
     * 输出：Intersected at '2'
     */
    @Test
    void intersectVal() {
        ListNode listA = new ListNode(4);
        listA.next = new ListNode(1);
        listA.next.next = new ListNode(8);
        listA.next.next.next = new ListNode(4);
        listA.next.next.next.next = new ListNode(5);
        ListNode listB = new ListNode(5);
        listB.next = new ListNode(0);
        listB.next.next = new ListNode(1);
        listB.next.next.next = listA.next.next;
        listB.next.next.next.next = listA.next.next.next;
        listB.next.next.next.next.next = listA.next.next.next.next;

        ListNode output = new ListNode(8);
        output.next = new ListNode(4);
        output.next.next = new ListNode(5);

        Assertions.assertTrue(isSameList(output, ListUtil.intersect(listA, listB)));
        Assertions.assertTrue(isSameList(output, ListUtil.intersect2(listA, listB)));
    }

    /**
     * 找环入口
     * 给定一个链表的头节点  head ，返回链表开始入环的第一个节点。 如果链表无环，则返回 null。
     * 如果链表中有某个节点，可以通过连续跟踪 next 指针再次到达，则链表中存在环。
     * 为了表示给定链表中的环，评测系统内部使用整数 pos 来表示链表尾连接到链表中的位置（索引从 0 开始）。
     * 如果 pos 是 -1，则在该链表中没有环。注意：pos 不作为参数进行传递，仅仅是为了标识链表的实际情况。不允许修改 链表。
     * <p>
     * 示例 1：
     * 输入：head = [3,2,0,-4], 假设-4又指向了2（pos = 1）
     * 输出：返回索引为 1 的链表节点
     * 解释：链表中有一个环，其尾部连接到第二个节点。
     */
    @Test
    void detectCycle() {
        ListNode node = new ListNode(3);
        node.next = new ListNode(2);
        node.next.next = new ListNode(0);
        ListNode lastNode = new ListNode(-4);
        node.next.next.next = lastNode;
        lastNode.next = node.next;
        Assertions.assertEquals(node.next.val, ListUtil.detectCycle(node).val);
    }

    /**
     * 2095. 删除链表的中间节点（快慢指针）
     * 给你一个链表的头节点 head 。删除 链表的 中间节点 ，并返回修改后的链表的头节点 head 。
     * 长度为 n 链表的中间节点是从头数起第 ⌊n / 2⌋ 个节点（下标从 0 开始），其中 ⌊x⌋ 表示小于或等于 x 的最大整数。
     * 对于 n = 1、2、3、4 和 5 的情况，中间节点的下标分别是 0、1、1、2 和 2 。
     * <p>
     * 示例 1：
     * 输入：head = [1,3,4,7,1,2,6]
     * 输出：[1,3,4,1,2,6]
     * 解释：
     * 上图表示给出的链表。节点的下标分别标注在每个节点的下方。
     * 由于 n = 7 ，值为 7 的节点 3 是中间节点，用红色标注。
     * 返回结果为移除节点后的新链表。
     * <p>
     * 示例 2：
     * 输入：head = [1,2,3,4]
     * 输出：[1,2,4]
     * 解释：
     * 上图表示给出的链表。
     * 对于 n = 4 ，值为 3 的节点 2 是中间节点，用红色标注。
     * <p>
     * 示例 3：
     * 输入：head = [2,1]
     * 输出：[2]
     * 解释：
     * 上图表示给出的链表。
     * 对于 n = 2 ，值为 1 的节点 1 是中间节点，用红色标注。
     * 值为 2 的节点 0 是移除节点 1 后剩下的唯一一个节点。
     */
    @Test
    void deleteNode() {
        ListNode input = new ListNode(1);
        input.next = new ListNode(2);
        input.next.next = new ListNode(3);
        input.next.next.next = new ListNode(4);

        ListNode output = new ListNode(1);
        output.next = new ListNode(3);
        output.next.next = new ListNode(4);
        Assertions.assertTrue(isSameList(output, ListUtil.delMidNode(input)));


        input = new ListNode(1);
        input.next = new ListNode(2);
        input.next.next = new ListNode(3);

        output = new ListNode(1);
        output.next = new ListNode(3);
        Assertions.assertTrue(isSameList(output, ListUtil.delMidNode(input)));

        input = new ListNode(1);
        input.next = new ListNode(2);
        input.next.next = new ListNode(3);
        input.next.next.next = new ListNode(4);
        input.next.next.next.next = new ListNode(5);

        output = new ListNode(1);
        output.next = new ListNode(2);
        output.next.next = new ListNode(3);
        output.next.next.next = new ListNode(5);
        Assertions.assertTrue(isSameList(output, ListUtil.delSpecificNode(input, 2, 3)));

        input = new ListNode(1);
        input.next = new ListNode(2);
        input.next.next = new ListNode(3);
        input.next.next.next = new ListNode(4);
        input.next.next.next.next = new ListNode(5);

        output = new ListNode(2);
        output.next = new ListNode(3);
        output.next.next = new ListNode(4);
        output.next.next.next = new ListNode(5);
        Assertions.assertTrue(isSameList(output, ListUtil.delSpecificNode(input, 1, 5)));

        input = new ListNode(1);
        input.next = new ListNode(2);
        input.next.next = new ListNode(3);
        input.next.next.next = new ListNode(4);
        input.next.next.next.next = new ListNode(5);

        output = new ListNode(1);
        output.next = new ListNode(2);
        output.next.next = new ListNode(3);
        output.next.next.next = new ListNode(4);
        output.next.next.next.next = new ListNode(5);
        Assertions.assertTrue(isSameList(output, ListUtil.delSpecificNode(input, 0, 5)));

        input = new ListNode(1);
        input.next = new ListNode(2);
        input.next.next = new ListNode(3);
        input.next.next.next = new ListNode(4);
        input.next.next.next.next = new ListNode(5);

        output = new ListNode(1);
        output.next = new ListNode(2);
        output.next.next = new ListNode(3);
        output.next.next.next = new ListNode(4);
        output.next.next.next.next = new ListNode(5);
        Assertions.assertTrue(isSameList(output, ListUtil.delSpecificNode(input, 5, 5)));
    }

    /**
     * 92. 反转链表 II
     * 给你单链表的头指针 head 和两个整数 left 和 right ，其中 left <= right 。请你反转从位置 left 到位置 right 的链表节点，返回 反转后的链表 。
     * <p>
     * 示例 1：
     * 输入：head = [1,2,3,4,5], left = 2, right = 4
     * 输出：[1,4,3,2,5]
     * <p>
     * 示例 2：
     * 输入：head = [5], left = 1, right = 1
     * 输出：[5]
     */
    @Test
    void reverseII() {
        ListNode input = new ListNode(1);
        input.next = new ListNode(2);
        input.next.next = new ListNode(3);
        input.next.next.next = new ListNode(4);
        input.next.next.next.next = new ListNode(5);

        ListNode output = new ListNode(1);
        output.next = new ListNode(4);
        output.next.next = new ListNode(3);
        output.next.next.next = new ListNode(2);
        output.next.next.next.next = new ListNode(5);
        Assertions.assertTrue(isSameList(output, ListUtil.reverseII(input, 2, 4)));
    }

    /**
     * 21. 合并两个有序链表
     * 将两个升序链表合并为一个新的 升序 链表并返回。新链表是通过拼接给定的两个链表的所有节点组成的。
     * <p>
     * 示例 1：
     * 输入：l1 = [1,2,4], l2 = [1,3,4]
     * 输出：[1,1,2,3,4,4]
     * <p>
     * 示例 2：
     * 输入：l1 = [], l2 = []
     * 输出：[]
     */
    @Test
    void merge() {
        ListNode input = new ListNode(1);
        input.next = new ListNode(2);
        input.next.next = new ListNode(4);

        ListNode input2 = new ListNode(1);
        input2.next = new ListNode(3);
        input2.next.next = new ListNode(4);

        ListNode output = new ListNode(1);
        output.next = new ListNode(1);
        output.next.next = new ListNode(2);
        output.next.next.next = new ListNode(3);
        output.next.next.next.next = new ListNode(4);
        output.next.next.next.next.next = new ListNode(4);
        Assertions.assertTrue(isSameList(output, ListUtil.merge(input, input2)));
    }

    /**
     * 148. 排序链表
     * 给你链表的头结点 head ，请将其按 升序 排列并返回 排序后的链表 。
     * <p>
     * 示例 1：
     * 输入：head = [4,2,1,3]
     * 输出：[1,2,3,4]
     * <p>
     * 示例 2：
     * 输入：head = [-1,5,3,4,0]
     * 输出：[-1,0,3,4,5]
     * <p>
     * 示例 3：
     * 输入：head = []
     * 输出：[]
     * 提示：
     * 链表中节点的数目在范围 [0, 5 * 104] 内
     * -105 <= Node.val <= 105
     * 进阶：你可以在 O(n log n) 时间复杂度和常数级空间复杂度下，对链表进行排序吗？
     */
    @Test
    void mergeSortList() {
        ListNode input = new ListNode(4);
        input.next = new ListNode(2);
        input.next.next = new ListNode(1);
        input.next.next.next = new ListNode(3);

        ListNode output = new ListNode(1);
        output.next = new ListNode(2);
        output.next.next = new ListNode(3);
        output.next.next.next = new ListNode(4);
        Assertions.assertTrue(isSameList(output, ListUtil.mergeSortList(input)));
    }

    /**
     * 86. 分隔链表
     * 给你一个链表的头节点 head 和一个特定值 x ，请你对链表进行分隔，使得所有 小于 x 的节点都出现在 大于或等于 x 的节点之前。
     * 你应当 保留 两个分区中每个节点的初始相对位置。
     * <p>
     * 示例 1：
     * 输入：head = [1,4,3,2,5,2], x = 3
     * 输出：[1,2,2,4,3,5]
     * <p>
     * 示例 2：
     * 输入：head = [2,1], x = 2
     * 输出：[1,2]
     */
    @Test
    void splitList() {
        ListNode input = new ListNode(1);
        input.next = new ListNode(4);
        input.next.next = new ListNode(3);
        input.next.next.next = new ListNode(2);
        input.next.next.next.next = new ListNode(5);
        input.next.next.next.next.next = new ListNode(2);

        ListNode output = new ListNode(1);
        output.next = new ListNode(2);
        output.next.next = new ListNode(2);
        output.next.next.next = new ListNode(4);
        output.next.next.next.next = new ListNode(3);
        output.next.next.next.next.next = new ListNode(5);
        Assertions.assertTrue(isSameList(output, ListUtil.splitList(input, 3)));
    }

}