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
    ListNode merge(ListNode head1, ListNode head2){
        ListNode t1 = head1, t2 = head2;
        ListNode dummy = new ListNode(-1);
        ListNode ptr = dummy;
        if(t1 == null) return t2;
        if(t2 == null) return t1;
        while(t1 != null && t2 != null){
            if(t1.val <= t2.val){
                ptr.next = t1;
                t1 = t1.next;
            }else{
                ptr.next = t2;
                t2 = t2.next;
            }
            ptr = ptr.next;
        }

        if(t1 != null){
            ptr.next = t1;
            ptr = ptr.next;
        }

        if(t2 != null) {
            ptr.next = t2;
            ptr = ptr.next;
        }

        return dummy.next;
    }
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode head = null;
        for(int i = 0; i < lists.length; i++){
            head = merge(head, lists[i]);
        }

        return head;
    }
}