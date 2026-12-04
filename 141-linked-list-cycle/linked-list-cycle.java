/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode f = head;
        ListNode l = head;
        while(f!=null && f.next!=null){
            f=f.next.next;
            l=l.next;
            if(f==l){
                return true;
            }
        }
        return false;
    }
}