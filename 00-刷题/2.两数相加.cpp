/*
 * @lc app=leetcode.cn id=2 lang=cpp
 *
 * [2] 两数相加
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
    ListNode* addTwoNumbers(ListNode* l1, ListNode* l2) {
        // 进位符号
        int last = 0;
        int ansVal = l1 -> val + l2 -> val;
        last = ansVal >= 10 ? 1 : 0;

        // 头节点
        ListNode *ans = new ListNode(last == 1 ? ansVal - 10 : ansVal);
        ListNode *cur = ans;
        l1 = l1 -> next, l2 = l2 -> next;
        while (l1 != nullptr && l2 != nullptr) {
            ansVal = l1 -> val + l2 -> val + last;
            last = ansVal >= 10 ? 1 : 0;
            cur -> next = new ListNode(last == 1 ? ansVal - 10 : ansVal);
            cur = cur -> next;
            l1 = l1 -> next, l2 = l2 -> next;
        }
        
        // 下面的两个while只会有一个成立
        while (l1 != nullptr) {
            ansVal = l1 -> val + last; 
            last = ansVal >= 10 ? 1 : 0;
            cur -> next = new ListNode(last == 1 ? ansVal - 10 : ansVal);
            cur = cur -> next;
            l1 = l1 -> next;
        }

        while (l2 != nullptr) {
            ansVal = l2 -> val + last;
            last = ansVal >= 10 ? 1 : 0;
            cur -> next = new ListNode(last == 1 ? ansVal - 10 : ansVal);
            cur = cur -> next;
            l2 = l2 -> next;
        }

        if (last == 1) {
            cur -> next = new ListNode(last);
        }
        return ans;
    }
};
// @lc code=end

