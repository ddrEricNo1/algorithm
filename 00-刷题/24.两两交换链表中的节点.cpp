/*
 * @lc app=leetcode.cn id=24 lang=cpp
 *
 * [24] 两两交换链表中的节点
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
    // a -> b -> 之后的节点
    // b -> a -> 之后的节点
    void reverse(ListNode *n1, ListNode *n2) {
        ListNode *nextPairBegin = n2 -> next;
        n2 -> next = n1;
        n1 -> next = nextPairBegin;
    }

    ListNode* swapPairs(ListNode* head) {
        if (head == nullptr || head -> next == nullptr) {
            return head;
        }

        // 头节点单独处理
        ListNode *begin = head;
        ListNode *end = head -> next;
        head = end;
        reverse(begin, end);
        ListNode *lastPairEnd = begin;
        
        while (lastPairEnd -> next != nullptr) {
            begin = lastPairEnd -> next;
            end = begin -> next;
            if (end == nullptr) {
                return head;
            }
            reverse(begin, end);
            lastPairEnd -> next = end;
            lastPairEnd = begin;
        }
        return head;
    }
};
// @lc code=end

