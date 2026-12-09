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
    public ListNode middleNode(ListNode head) {
        
        ListNode temp=head;
        int size=0;
        while(temp!=null)
        {
            size++;
            temp=temp.next;
        }
        if(size==1)
        {
            return head;
        }
        int middle=size/2;
        int i=1;
        ListNode dummy=head;
        while(i<middle)
        {
            dummy=dummy.next;
            i++;
        }
        return dummy.next;
    }
}