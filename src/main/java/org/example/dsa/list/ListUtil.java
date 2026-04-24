package org.example.dsa.list;

public class ListUtil {

    /**
     * tc: O(n), sc: O(1)
     * 遍历时当前节点每次都将next指向最后一次的节点
     *
     * @param head
     * @return
     */
    public static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode cur = head;
        while (null != cur) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }

    /**
     * tc: O(n), sc: O(1)
     * 一对一对翻转
     *
     * @param head
     * @return
     */
    public static ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode cur = dummy;

        while (cur.next != null && cur.next.next != null) {
            ListNode first = cur.next;
            ListNode second = cur.next.next;

            // 交换
            first.next = second.next;
            second.next = first;
            cur.next = second;// 指向头部

            // 下一个dummy变量
            cur = first;
        }

        return dummy.next;
    }

    /**
     * 有点类似双指针法
     *
     * @param head
     * @param n
     * @return
     */
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode right = dummy, left = dummy;
        // first 先走 n 步，让 first 与 left 间隔为 n
        for (int i = 0; i < n; i++) right = right.next;

        // 同步前进，直到 first 到末尾
        while (right.next != null) {
            left = left.next;
            right = right.next;
        }
        // 此时 left.next 就是要删的节点
        left.next = left.next.next;
        return dummy.next;
    }

    /**
     * tc: O(m+n), sc: O(1)
     *
     * @param headA
     * @param headB
     * @return
     */
    public static ListNode intersect(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) return null;

        ListNode pA = headA, pB = headB;
        while (pA != pB) {
            pA = pA == null ? headB : pA.next;
            pB = pB == null ? headA : pB.next;
        }
        return pA;
    }

    public static ListNode intersect2(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) return null;
        // 计算长度
        int lenA = 0;
        ListNode curA = headA;
        while (curA != null) {
            curA = curA.next;
            lenA++;
        }

        int lenB = 0;
        ListNode curB = headB;
        while (curB != null) {
            curB = curB.next;
            lenB++;
        }
        // 还原
        curA = headA;
        curB = headB;
        // 提前走几步
        if (lenA - lenB >= 0) {
            for (int i = 0; i < lenA - lenB; i++) {
                curA = curA.next;
            }
        } else {
            for (int i = 0; i < lenB - lenA; i++) {
                curB = curB.next;
            }
        }
        // 同长度遍历
        while (curA != null && curB != null) {
            if (curA == curB) return curA;
            curA = curA.next;
            curB = curB.next;
        }
        return null;
    }

    /**
     * floyd判圈法，类似龟兔赛跑
     * tc: O(N), sc: O(1)
     *
     * @param head
     * @return
     */
    public static ListNode detectCycle(ListNode head) {
        if (null == head || null == head.next) return null;

        ListNode slow = head, fast = head;

        while (fast != null && fast.next != null) {
            // 步长1步和2步，最终都会相遇
            slow = slow.next;
            fast = fast.next.next;

            // a表示head到环入口的长度，b表示环入口到相交点，c表示环内剩余长度
            // slow走了s = a + b + mL, fast走了2s = a + b + nL, L表示环即b+c，所以s=(n-m)L=kL
            // a + b + mL = kL, 所以a = (k - m) L - b = (k - m - 1)L + (L - b) = (k-m-1)L + c
            // 所以a mod L = c mod L，那么从head出发，和slow从相交点出发，最终会在环入口相遇
            if (slow == fast) {
                ListNode ptr = head;
                while (ptr != slow) {
                    ptr = ptr.next;
                    slow = slow.next;
                }
                return ptr;
            }
        }

        return null;
    }

    /**
     * 两个指针，起点和步长相差2步，走到结尾，first就是中点前一个元素
     * tc: O(n), sc: O(n)
     *
     * @param head
     * @return
     */
    public static ListNode delMidNode(ListNode head) {
        if (null == head) return head;
        //  不到3个元素直接返回结果
        if (null == head.next || null == head.next.next) return head.next;

        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;
        while (null != fast && null != fast.next) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        prev.next = slow.next;
        return head;
    }

    public static ListNode delSpecificNode(ListNode head, int a, int b) {
        if (null == head || a == 0 || a == b) return head;
        int len = 0;
        ListNode cur = head;
        while (null != cur) {
            cur = cur.next;
            len++;
        }
        // 删除第几个节点：1开始
        int n = (int) Math.ceil((a * len) * 1.0d / b);
        if (n == 1) {
            return head.next;
        }
        cur = head;
        ListNode prev = null;
        while (n-- > 1) {
            prev = cur;
            cur = cur.next;
        }
        prev.next = prev.next.next;
        return head;
    }

    public static ListNode reverseII(ListNode node, int left, int right) {
        ListNode dummy = new ListNode(0);
        dummy.next = node;
        ListNode prev = dummy;
        ListNode tail = null;
        ListNode next = null;
        for (int i = 1; i < left; i++) prev = prev.next;
        tail = prev.next;
        for (int i = 1; i <= right - left; i++) {
            next = tail.next;
            tail.next = next.next;
            next.next = prev.next;
            prev.next = next;
        }
        return node;
    }

    public static ListNode merge(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        // 归并思想
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                cur.next = l1;
                l1 = l1.next;
            } else {
                cur.next = l2;
                l2 = l2.next;
            }
            cur = cur.next;
        }
        // 还剩一个list时，则接上去
        cur.next = l1 == null ? l2 : l1;
        return dummy.next;
    }

    /**
     * 归并算法的list版本
     *
     * @param head
     * @return
     */
    public static ListNode mergeSortList(ListNode head) {
        if (null == head) return null;
        if (null == head.next) return head;
        // mid.next as the head in the right list
        ListNode nodeAfterMid = getRightAfterMid(head);
        // 从开头到mid的部分
        ListNode left = mergeSortList(head);
        // mid后的部分
        ListNode right = mergeSortList(nodeAfterMid);
        // 合并有序链表
        return merge(left, right);
    }

    private static ListNode getRightAfterMid(ListNode head) {
        ListNode slow = head, fast = head.next;
        while (null != fast && null != fast.next) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode nodeAfterMid = slow.next;
        // 巧妙的切断
        slow.next = null;
        return nodeAfterMid;
    }

    public static ListNode splitList(ListNode head, int x) {
        ListNode smallDummy = new ListNode(0);
        ListNode bigDummy = new ListNode(0);
        ListNode curSmall = smallDummy;
        ListNode curBig = bigDummy;
        ListNode p = head;
        while (null != p) {
            ListNode next = p.next;
            if (p.val < x) {
                curSmall.next = p;
                curSmall = curSmall.next;
            } else {
                curBig.next = p;
                curBig = curBig.next;
            }
            // 断开
            p.next = null;
            p = next;
        }
        curSmall.next = bigDummy.next;
        return smallDummy.next;
    }
}