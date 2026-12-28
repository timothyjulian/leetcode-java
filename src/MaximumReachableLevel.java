
/**
 * 4153. Maximum Reachable Level (Easy)
 * https://leetcode.com/problems/maximum-reachable-level/
 *
 * @author Timothy Julian
 * @version $Id: MaximumReachableLevel.java, v 0.1 2026‐12‐28 23.37 timothy.julian Exp $$
 */
public class MaximumReachableLevel {

    public MaximumReachableLevel() {
        Judge j = new Judge();
        j.check("71", maxLevel(68, 2, 5, 9));
        j.check("72", maxLevel(70, 2, 5, 12));
        j.check("2", maxLevel(1, 1, 1, 1));
        j.done();
    }

    // ==== leetcode:begin ====
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int maxLevel = x;

        if (x < 70) {
            int diff = 70 - x;
            int timeNeeded = diff * fastRate;
            if (t >= timeNeeded) {
                maxLevel = 70;
                t -= timeNeeded;
            } else {
                int stepAvail = t / fastRate;
                maxLevel += stepAvail;
                t -= stepAvail * fastRate;
            }
        }

        int stepAvail = t / slowRate;
        maxLevel += stepAvail;


        return Math.min(100, maxLevel);
    }
    // ==== leetcode:end ====

    public static void main(String[] args) {
        new MaximumReachableLevel();
    }
}
