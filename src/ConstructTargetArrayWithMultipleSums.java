import java.awt.desktop.PreferencesEvent;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * 1354. Construct Target Array With Multiple Sums (Hard)
 * https://leetcode.com/problems/construct-target-array-with-multiple-sums/
 *
 * @author Timothy Julian
 * @version $Id: ConstructTargetArrayWithMultipleSums.java, v 0.1 2026‐12‐08 15.25 timothy.julian Exp $$
 */
public class ConstructTargetArrayWithMultipleSums {

    public ConstructTargetArrayWithMultipleSums() {
        Judge j = new Judge();
        j.check("true", isPossible(new int[]{9, 3, 5}));
        j.check("false", isPossible(new int[]{1, 1, 1, 2}));
        j.check("true", isPossible(new int[]{8, 5}));
        j.check("false", isPossible(new int[]{8}));
        j.check("true", isPossible(new int[]{8, 1}));
        j.check("false", isPossible(new int[]{12, 3}));
        j.done();
    }

    // ==== leetcode:begin ====
    public boolean isPossible(int[] target) {
        var maxHeap = new PriorityQueue<Long>(Comparator.reverseOrder());
        long sum = 0;
        for (int i = 0; i < target.length; i++) {
            maxHeap.offer((long) target[i]);
            sum += target[i];
        }

        while (maxHeap.peek() != 1) {
            var largest = maxHeap.poll();
            var remainingSum = sum - largest;
            if (remainingSum == 0 || remainingSum > largest) return false;
            var replacedInitial = largest % remainingSum;
            if (replacedInitial == 0 && remainingSum != 1) return false;

            sum -= largest;
            sum += replacedInitial;
            maxHeap.offer(replacedInitial);
        }

        return true;
    }
    // ==== leetcode:end ====

    public static void main(String[] args) {
        new ConstructTargetArrayWithMultipleSums();
    }
}
