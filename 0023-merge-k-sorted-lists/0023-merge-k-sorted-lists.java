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
        ListNode dummy = new ListNode(-1);
        ListNode ptr = dummy;
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a,b) -> a.val-b.val);
        for(int i = 0; i < lists.length; i++){
            if(lists[i] != null) pq.add(lists[i]);
        }

        while(!pq.isEmpty()){
            ListNode minNode = pq.poll();
            ptr.next = minNode;
            ptr = ptr.next;
            if(minNode.next != null){
                pq.add(minNode.next);
            }
        }

        return dummy.next;
    }
}