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
        if(head==null) return null;
        int n=0;
        ListNode curr=head;
        while(curr!=null){
            n++;
            curr=curr.next;
        }
        k=k%n;
        ListNode ans=new ListNode(0);
        ListNode slow=ans;
        ListNode temp=new ListNode(0);
        ListNode fast=temp;
        int i=0;
        int limit=n-k;
        while(head!=null){
            i++;
            if(i<=limit){
                slow.next=new ListNode(head.val);
                slow=slow.next;
            }else{
                fast.next=new ListNode(head.val);
                fast=fast.next;
            }
            head=head.next;
        }
        fast.next=ans.next;
        return temp.next;
    }
}