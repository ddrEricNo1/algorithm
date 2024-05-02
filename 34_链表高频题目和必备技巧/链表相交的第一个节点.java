// 返回两个无环链表相交的第一个节点
// 测试链接 : https://leetcode.cn/problems/intersection-of-two-linked-lists/
public class 链表相交的第一个节点 {
    public static class ListNode {
        public int val;
        public ListNode next;
    }

    public static ListNode getIntersectionNode(ListNode h1, ListNode h2) {
        if (h1 == null || h2 == null) {
            return null;
        }
        // a存储相对长的链表的头节点，b是短的
        ListNode a = h1, b = h2;
        int diff = 0;
        while (a.next != null) {
            a = a.next;
            diff++;
        }
        while (b.next != null) {
            b = b.next;
            diff--;
        }

        // 如果最终a和b不相同，表明两个链表一定没有相交的节点
        if (a != b) {
            return null;
        }

        // 判断diff的值正负并重新赋值头节点, 此时a对应的就是相对长的链表的头节点
        a = (diff > 0) ? h1 : h2;
        b = (a == h1) ? h2 : h1;

        diff = Math.abs(diff);

        while (diff != 0) {
            a = a.next;
            diff--;
        }

        while (a != b) {
            a = a.next;
            b = b.next;
        }
        return a;
    }
}