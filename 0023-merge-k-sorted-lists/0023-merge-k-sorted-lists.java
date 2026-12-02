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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length==0) return null;
        List<Integer> temp=new ArrayList<>();
        for(ListNode i:lists){
            ListNode head=i;
            while(head!=null){
                temp.add(head.val);
                head=head.next;
            }
        }
        Collections.sort(temp);
        ListNode dummy=new ListNode(0);
        ListNode curr=dummy;
        for(int i:temp){
            ListNode temp2=new ListNode(i);
            curr.next=temp2;
            curr=curr.next;
        }
        return dummy.next;
    }
}