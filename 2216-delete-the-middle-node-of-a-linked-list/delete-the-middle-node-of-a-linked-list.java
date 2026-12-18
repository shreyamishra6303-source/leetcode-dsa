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
    public ListNode deleteMiddle(ListNode head) {
        if(head==null)
        return head;
        ListNode temp=head;
        int count=0;
        while(temp!=null)
        {
            count++;
            temp=temp.next;
        }
        int n=count/2;
        ListNode prev=head;
        ListNode curr=head.next;
        if(n==0)
        return null;
        for(int i=1;i<count;i++)
        {
             if(i==n)
             {
                prev.next=curr.next;
                break;
                
             }
             else
             {
                prev=prev.next;
                curr=curr.next;
             }
        }
        return head;
        
    }
}