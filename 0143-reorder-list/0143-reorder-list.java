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
    public ListNode rev(ListNode h){
        ListNode prev=null;
        while(h!=null){
            ListNode curr=h.next;
            h.next=prev;
            prev=h;
            h=curr;
        }
        return prev;
    }
    public void reorderList(ListNode head) {
        if (head==null||head.next==null) return;
        ListNode slow=head;
        ListNode fast=head.next;
        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode reverse=rev(slow.next);
        slow.next=null;
        ListNode curr=head;
        ListNode temp2=reverse;
        while(temp2!=null){
            ListNode t1=curr.next;
            ListNode t2=temp2.next;
            curr.next=temp2;
            temp2.next=t1;
            curr=t1;
            temp2=t2;
        }
    }
}