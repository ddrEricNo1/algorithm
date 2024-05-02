/*
 * @lc app=leetcode.cn id=25 lang=cpp
 *
 * [25] K 个一组翻转链表
 */

// @lc code=start
/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution {
public:
    // 给出head的头节点，返回k个元素之后的节点指针
    ListNode* teamGroupK(ListNode *head, int k) {
        while (--k > 0 && head != NULL) {
            head = head -> next;
        }
        return head;
    }

    // 翻转s到e之间的节点
    // s -> a -> b -> c -> d -> e -> 下一组的头节点
    // e -> d -> c -> b -> a -> s -> 下一组的头节点
    void reverse(ListNode *s, ListNode *e) {
        e = e -> next;
        ListNode *pre = nullptr, *cur = s, *next = nullptr;
        while (cur != e) {
            next = cur -> next;
            cur -> next = pre;
            pre = cur;
            cur = next;
        }
        s -> next = e;
    }

    ListNode* reverseKGroup(ListNode* head, int k) {
        if (head == nullptr) {
            return nullptr;
        }
        ListNode *start = head;
        ListNode *end = teamGroupK(head, k);
        
        // 表示链表元素不够k个
        if (end == nullptr) {
            return head;
        }
        head = end;
        reverse(start, end);
        
        // 翻转过后start变成上一组的结尾节点
        ListNode *lastTeamEnd = start;
        while (lastTeamEnd -> next != nullptr) {
            start = lastTeamEnd -> next;
            end = teamGroupK(start, k);
            if (end == nullptr) {
                return head;
            }
            reverse(start, end);
            lastTeamEnd -> next = end;
            lastTeamEnd = start;
        }
        return head;
    }
};
// @lc code=end

