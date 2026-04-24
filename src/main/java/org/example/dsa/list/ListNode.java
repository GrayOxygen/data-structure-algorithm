package org.example.dsa.list;

/**
 * dummy head可以让插入、删除等操作，无需特殊考虑头结点，保持处理任何节点代码一致，可读性更好
 */
public class ListNode {
    int val;
    ListNode next;

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    /**
     * 使用dummy head保持遍历删除的方式统一
     *
     * @param head
     * @param val
     * @return
     */
    public ListNode removeWithDummyHead(ListNode head, int val) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode cur = dummy;

        while (null != cur.next) {
            if (cur.next.val == val) {
                cur.next = cur.next.next;
            } else {
                cur = cur.next;
            }
        }
        return dummy.next;
    }

    /**
     * 分情况处理
     *
     * @param head
     * @param val
     * @return
     */
    public ListNode remove(ListNode head, int val) {
        // 处理头结点
        while (null != head && head.val == val) {
            head = head.next;
        }

        // 处理非头结点
        ListNode curNode = head;
        while (null != curNode && null != curNode.next) {
            if (curNode.next.val == val) {
                curNode.next = curNode.next.next;
            } else {
                curNode = curNode.next;
            }
        }
        return head;
    }

    /**
     * 双指针法：看看是否要断尾
     *
     * @param head
     * @return
     */
    public ListNode removeDuplicate(ListNode head) {
        if (null == head) return null;
        if (null == head.next) return head;
        ListNode left = head;
        ListNode right = head.next;
        while (null != right) {
            if (left.val != right.val) {
                left.next = right;
                left = right;
            }
            right = right.next;
        }
        left.next = null;
        return head;
    }

    // 相当于每次相同，就不断切到next.next
    public ListNode removeDuplicate2(ListNode head) {
        ListNode cur = head;
        while (null != cur && null != cur.next) {
            if (cur.val == cur.next.val) {
                cur.next = cur.next.next;
            } else {
                cur = cur.next;
            }
        }
        return head;
    }
}