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
    private ListNode merge2Lists(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode();
        ListNode curr = dummy;
        while(l1 != null && l2 != null){
            if(l1.val <= l2.val){
                curr.next = l1;
                l1 = l1.next;
            } else {
                curr.next = l2;
                l2 = l2.next;
            }
            curr = curr.next;
        }
        if(l1 != null){
            curr.next = l1;
        } else {
            curr.next = l2;
        }
        return dummy.next;
    }

    public ListNode mergeKLists(ListNode[] lists) {
        if(lists == null || lists.length == 0) return null;

        List<ListNode> current = new ArrayList<>(Arrays.asList(lists));

        while(current.size() > 1){
            List<ListNode> merged = new ArrayList<>();
            for(int i=0; i<current.size(); i+=2){
                ListNode l1 = current.get(i);
                ListNode l2 = (i+1)<current.size()?current.get(i+1):null;
                merged.add(merge2Lists(l1,l2));
            }
            current = merged;
        }
        return current.get(0);
    }
}
