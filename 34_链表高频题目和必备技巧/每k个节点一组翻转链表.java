// 每k个节点一组翻转链表
// 测试链接：https://leetcode.cn/problems/reverse-nodes-in-k-group/
public class 每k个节点一组翻转链表 {
    public static class ListNode {
        public int val;
        public ListNode next;
        ListNode() {}
        ListNode(int val) {this.val = val;}
        ListNode(int val, ListNode next) {this.val = val; this.next = next;}
    }    

    public static ListNode reverseKGroup(ListNode head, int k) {
        ListNode start = head;
        ListNode end = teamEnd(start, k);
        // 如果这个链表个数比k小, 直接返回头节点, 不做任何翻转
        if (end == null) {
            return start;
        }
        // 第一组涉及换头的问题
        head = end;
        reverse(start, end);

        // 翻转之后start变成上一组的结尾节点
        ListNode lastTeamEnd = start;
        while (lastTeamEnd.next != null) {
            start = lastTeamEnd.next;
            end = teamEnd(start, k);
            if (end == null) {
                return head;
            }
            reverse(start, end);
            lastTeamEnd.next = end;
            lastTeamEnd = start;
        }
        return head;
    }

    // 当前组的开始节点为start, 往下数k个找到当前组的结束节点并返回
    public static ListNode teamEnd(ListNode start, int k) {
        while (--k != 0 && start != null) {
            start = start.next;
        }
        return start;
    }

    // 翻转操作, start -> a -> b -> c -> end -> 下一组开始的节点
    // 将上述链表翻转为: end -> c -> b -> a -> start -> 下一组开始的节点
    public static void reverse(ListNode start, ListNode end) {
        end = end.next;
        ListNode pre = null, cur = start, next = null;
        while (cur != end) {
            next = cur.next;
            cur.next = pre;
            pre = cur;
            cur = next;
        }
        start.next = end;
    }
}
