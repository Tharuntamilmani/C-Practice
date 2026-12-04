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
    public ListNode mergeTwoLists(ListNode head1, ListNode head2) {
        ListNode d=new ListNode(0);
        ListNode cur=d;
        ListNode t1=head1,t2=head2;
        while(t1!=null && t2!=null){
            if(t1.val<=t2.val){
                cur.next=t1;
                t1=t1.next;
            }
            else{
                cur.next=t2;
                t2=t2.next;
            }
            cur=cur.next;
        }
        if(t1!=null){
            cur.next=t1;
        }
        else{
            cur.next=t2;
        }
        return d.next;
    }
}