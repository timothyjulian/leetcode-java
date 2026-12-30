import java.util.HashSet;

/**
 * 83. Remove Duplicates from Sorted List (Easy)
 * https://leetcode.com/problems/remove-duplicates-from-sorted-list/
 *
 * @author Timothy Julian
 * @version $Id: RemoveDuplicatesFromSortedList.java, v 0.1 2026‐12‐30 18.29 timothy.julian Exp $$
 */
public class RemoveDuplicatesFromSortedList {

    public RemoveDuplicatesFromSortedList() {
        Judge j = new Judge();
        j.check("[1,2]", Judge.values(deleteDuplicates(Judge.list(1, 1, 2))));
        j.check("[1,2,3]", Judge.values(deleteDuplicates(Judge.list(1, 1, 2, 3, 3))));
        j.done();
    }

    // ==== leetcode:begin ====
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) return null;
        var temp = head;
        while (temp.next != null) {
            if (temp.val == temp.next.val) {
                temp.next = temp.next.next;
            } else {
                temp = temp.next;
            }
        }

        return head;
    }
    // ==== leetcode:end ====

    public static void main(String[] args) {
        new RemoveDuplicatesFromSortedList();
    }
}
