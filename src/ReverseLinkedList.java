
/**
 * 206. Reverse Linked List (Easy)
 * https://leetcode.com/problems/reverse-linked-list/
 *
 * @author Timothy Julian
 * @version $Id: ReverseLinkedList.java, v 0.1 2026‐12‐31 15.36 timothy.julian Exp $$
 */
public class ReverseLinkedList {

    public ReverseLinkedList() {
        Judge j = new Judge();
        j.check("[5,4,3,2,1]", Judge.values(reverseList(Judge.list(1, 2, 3, 4, 5))));
        j.check("[2,1]", Judge.values(reverseList(Judge.list(1, 2))));
        j.check("[]", Judge.values(reverseList(Judge.list())));
        j.check("[1]", Judge.values(reverseList(Judge.list(1))));
        j.done();
    }

    // ==== leetcode:begin ====
    public ListNode reverseList(ListNode head) {
        if (head == null) return null;
        ListNode answer = new ListNode(0);

        ListNode result = reverse(head, answer);
        return result;
    }

    public ListNode reverse(ListNode curr, ListNode before) {
        if (curr.next == null) {
            curr.next = before;
            if (before.next == null) curr.next = null;
            return curr;
        }
        ListNode last = reverse(curr.next, curr);
        curr.next = before;
        if (before.next == null) curr.next = null;
        return last;
    }

    // ==== leetcode:end ====

    public static void main(String[] args) {
        new ReverseLinkedList();
    }
}
