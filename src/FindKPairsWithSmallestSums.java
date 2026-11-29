
import java.util.*;

/**
 * 373. Find K Pairs with Smallest Sums (Medium)
 * https://leetcode.com/problems/find-k-pairs-with-smallest-sums/
 *
 * @author Timothy Julian
 * @version $Id: FindKPairsWithSmallestSums.java, v 0.1 2026‐11‐29 19.50 timothy.julian Exp $$
 */
public class FindKPairsWithSmallestSums {

    public FindKPairsWithSmallestSums() {
        Judge j = new Judge();
        j.check("[[1,2],[1,4],[1,6]]", kSmallestPairs(new int[]{1, 7, 11}, new int[]{2, 4, 6}, 3));
        j.check("[[1,1],[1,1]]", kSmallestPairs(new int[]{1, 1, 2}, new int[]{1, 2, 3}, 2));
        j.done();
    }

    // ==== leetcode:begin ====
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        record Node(int sum, int i, int j){};
        List<List<Integer>> answer = new ArrayList<>();
        Queue<Node> heap = new PriorityQueue<>(Comparator.comparingInt(Node::sum));
        for (int i = 0; i < Math.min(k, nums1.length); i++) {
            heap.offer(new Node(nums1[i] + nums2[0], i, 0));
        }

        while (answer.size() < k && !heap.isEmpty()){
            Node smallest = heap.poll();
            answer.add(new ArrayList<>(List.of(nums1[smallest.i], nums2[smallest.j])));
            if (smallest.j + 1 < nums2.length) {
                heap.offer(new Node(nums1[smallest.i] + nums2[smallest.j + 1], smallest.i, smallest.j+1));
            }
        }


        return answer;
    }
    // ==== leetcode:end ====

    public static void main(String[] args) {
        new FindKPairsWithSmallestSums();
    }
}
