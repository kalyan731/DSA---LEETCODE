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
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k <= 0) return head;
            int n = 1;
        
            ListNode temp = head;
            while(temp.next != null){
                temp = temp.next;
                n++;
            }
            k %= n;
            if (k == 0) return head;
            ListNode temp1 = head;
            for(int i = 1;i < n-k;i++){
                temp1 = temp1.next;

            }
            ListNode last = temp1.next;
            temp1.next = null;
            temp.next = head;
            
        return last;
        
    }
}