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
    public ListNode reverseEvenLengthGroups(ListNode head) {
        if(head==null) return null;
        ListNode toreverse=new ListNode(0);
        ListNode temp=toreverse;
        ListNode dummy=new ListNode(0);
        ListNode curr=dummy;
        int group=1;
        int comp=0;
        while(head!=null){
            temp.next=new ListNode(head.val);
            temp=temp.next;
            comp+=1;
            if(group==comp){
                if(group%2==0){
                    ListNode temp2=reverse(toreverse.next);
                    curr.next=temp2;
                    while(curr.next!=null) curr=curr.next;
                }else{
                    curr.next=toreverse.next;
                    while(curr.next!=null) curr=curr.next;
                }
                toreverse=new ListNode(0);
                temp=toreverse;
                group+=1;
                comp=0;
            }
            head=head.next;
        }

        if(comp>0){
            if(comp%2==0){
                curr.next=reverse(toreverse.next);
            }else{
                curr.next=toreverse.next;
            }
        }
        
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
