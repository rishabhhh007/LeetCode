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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy=new ListNode(0);
        ListNode curr=dummy;
        ListNode temp=new ListNode(0);
        ListNode tail=temp;
        int i=0;
        while(head!=null){
            tail.next=new ListNode(head.val);
            tail=tail.next;
            head=head.next;
            i++;
            if(i==k) {
                i=0;
                ListNode temp2=reverse(temp.next);
                curr.next=temp2;
                curr=temp.next;
                temp=new ListNode(0);
                tail=temp;
            }
        }
        curr.next=temp.next;
        return dummy.next;
    }
    ListNode reverse(ListNode head){
        ListNode prev=null;
        while(head!=null){
            ListNode curr=head.next;
            head.next=prev;
            prev=head;
            head=curr;
        }
        return prev;
    }
}