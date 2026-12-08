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
    public ListNode removeZeroSumSublists(ListNode head) {
        if(head==null) return null;
        HashMap<Integer,ListNode> m=new HashMap<>();
        ListNode temp=new ListNode(0,head);
        ListNode curr=temp;
        int i=0;
        int sum=0;
        while(curr!=null){
            sum+=curr.val;
            m.put(sum,curr);
            curr=curr.next;
        }
        sum=0;
        curr=temp;
        while(curr!=null){
            sum+=curr.val;
            curr.next=m.get(sum).next;
            curr=curr.next;
        }

        return temp.next;

    }
}