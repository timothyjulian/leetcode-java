import java.util.Arrays;

/**
 * 4134. K-Step Array Simulation (Easy)
 * https://leetcode.com/problems/k-step-array-simulation/
 *
 * @author Timothy Julian
 * @version $Id: KStepArraySimulation.java, v 0.1 2026‐12‐10 00.59 timothy.julian Exp $$
 */
public class KStepArraySimulation {

    public KStepArraySimulation() {
        Judge j = new Judge();
        j.check("[3,0,2,5,2]", simulateArray(new int[]{3, 1, 2, 4, 2}, 1));
        j.check("[-1,-1,2,2]", simulateArray(new int[]{1, 1, 2, 2}, 2));
        j.check("[90,95]", simulateArray(new int[]{93, 93}, 3));
        j.done();
    }

    // ==== leetcode:begin ====
    public int[] simulateArray(int[] nums, int k) {
        var n = nums.length;
        var updated = new int[n];
        while (k > 0) {
            for (var i = 0; i < n; i++) {
                var change = 0;
                if (i > 0 && nums[i] > nums[i-1]) change++;
                if (i < n - 1 && nums[i] <= nums[i+1]) change--;

                updated[i] = nums[i] + change;
            }
            nums = Arrays.copyOf(updated, updated.length);
            k--;
        }

        return updated;
    }
    // ==== leetcode:end ====

    public static void main(String[] args) {
        new KStepArraySimulation();
    }
}
