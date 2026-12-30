import java.util.Arrays;

/**
 * 796. Rotate String (Easy)
 * https://leetcode.com/problems/rotate-string/
 *
 * @author Timothy Julian
 * @version $Id: RotateString.java, v 0.1 2026‐12‐30 17.03 timothy.julian Exp $$
 */
public class RotateString {

    public RotateString() {
        Judge j = new Judge();
        j.check("true", rotateString("abcde", "cdeab"));
        j.check("false", rotateString("abcde", "abced"));
        j.check("true", rotateString("abcdef", "efabcd"));
        j.check("true", rotateString("abcdef", "abcdef"));
        j.done();
    }

    // ==== leetcode:begin ====
    public boolean rotateString(String s, String goal) {
        if (s.length() != goal.length()) return false;
        for (int i = 0; i< s.length(); i++) {
            if (s.equals(goal)) return true;
//            System.out.println(goal);
            goal = goal.charAt(goal.length() - 1) + goal.substring(0, goal.length() - 1);
        }

        return false;
    }
    // ==== leetcode:end ====

    public static void main(String[] args) {
        new RotateString();
    }
}
