
/**
 * 328. Odd Even Linked List (Medium)
 * https://leetcode.com/problems/odd-even-linked-list/
 *
 * @author Timothy Julian
 * @version $Id: OddEvenLinkedList.java, v 0.1 2026‐12‐31 14.37 timothy.julian Exp $$
 */
public class OddEvenLinkedList {

    public OddEvenLinkedList() {
        Judge j = new Judge();
        j.check("[1,3,5,2,4]", Judge.values(oddEvenList(Judge.list(1, 2, 3, 4, 5))));
        j.check("[2,3,6,7,1,5,4]", Judge.values(oddEvenList(Judge.list(2, 1, 3, 5, 6, 4, 7))));
        j.check("[1,3,5,7,2,4,6,8]", Judge.values(oddEvenList(Judge.list(1,2,3,4,5,6,7,8))));
        j.done();
    }

    // ==== leetcode:begin ====
    public ListNode oddEvenList(ListNode head) {
        if (head == null) return null;
        ListNode oddHead = null;
        ListNode evenHead = null;
        ListNode oddLast = null;
        ListNode evenLast = null;

        ListNode curr = head;
        int i = 1;
        while (curr != null) {
//            IO.println(curr.val);
            if (i % 2 == 1) {
                if (oddHead == null) {
                    oddHead = curr;
                    oddLast = curr;
                    curr = curr.next;
                    i++;
                    continue;
                }
                oddLast = insert(curr, oddLast);
            } else {
                if (evenHead == null) {
                    evenHead = curr;
                    evenLast = curr;
                    curr = curr.next;
                    i++;
                    continue;
                }
                evenLast = insert(curr, evenLast);
            }
//            IO.println(oddHead);
            curr = curr.next;
            i++;
        }
        i--;

        if (i % 2 == 1 && evenLast != null) {
            evenLast.next = null;
        }
        oddLast.next = evenHead;


//        print(oddHead);
//        print(evenHead);

        return oddHead;
    }

    public void print(ListNode head) {
        ListNode curr = head;
        while (curr != null) {
            IO.print(curr.val);
            curr = curr.next;
        }
        IO.println("=======");
    }

    public ListNode insert(ListNode curr, ListNode last) {
        last.next = curr;
        last = last.next;
        return last;
    }
    // ==== leetcode:end ====

    public static void main(String[] args) {
        new OddEvenLinkedList();
    }
}
