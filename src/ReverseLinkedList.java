import java.util.Stack;

/**
 * 206. Reverse Linked List (Easy)
 * https://leetcode.com/problems/reverse-linked-list/
 *
 * @author Timothy Julian
 * @version $Id: ReverseLinkedList.java, v 0.1 2026‐12‐31 15.53 timothy.julian Exp $$
 */
public class ReverseLinkedList {

    public ReverseLinkedList() {
        Judge j = new Judge();
        j.check("[5,4,3,2,1]", Judge.values(reverseList(Judge.list(1, 2, 3, 4, 5))));
        j.check("[2,1]", Judge.values(reverseList(Judge.list(1, 2))));
        j.check("[]", Judge.values(reverseList(Judge.list())));
        j.done();
    }

    // ==== leetcode:begin ====
    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) return head;
        Stack<ListNode> stack = new Stack<>();
        ListNode curr = head;
        while (curr != null) {
            stack.push(curr);
            curr = curr.next;
        }

        ListNode answer = new ListNode(0);
        answer.next = stack.pop();
        curr = answer.next;
        while (!stack.isEmpty()) {
//            IO.println(stack.peek().val);
            curr.next = stack.pop();
            curr = curr.next;
        }
        curr.next = null;


        return answer.next;
    }
    // ==== leetcode:end ====

    public static void main(String[] args) {
        new ReverseLinkedList();
    }
}
