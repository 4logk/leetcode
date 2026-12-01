package com.nchu.hot100.problem40;

import com.nchu.hot100.problem6.ListNode;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode p = new ListNode(0);
        p.next = head;
        ListNode newHead = p;
        int size = getSize(head);
        for(int i = 0;i < size - n;i++) {
            p = p.next;
        }
        p.next = p.next.next;
        return newHead.next;
    }
    public int getSize(ListNode head) {
        int size = 0;
        while(head != null) {
            head = head.next;
            size++;
        }
        return size;
    }
}
