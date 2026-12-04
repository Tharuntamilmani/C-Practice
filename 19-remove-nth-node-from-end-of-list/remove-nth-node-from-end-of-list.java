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
        if(head.next==null && n==1){
            return null;
        }
        ListNode temp=head;
        ListNode i=head,j=head;
        int l=1;
        while(l<n){
            j=j.next;
            l++;
        }
        if(j.next==null){
            return head.next;
        }
        ListNode p = i;
        while(j.next!=null){
            j=j.next;
            p=i;
            i=i.next;
        }
        p.next = i.next;
        return head;
    }
}