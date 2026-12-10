
/**
 * 520. Detect Capital (Easy)
 * https://leetcode.com/problems/detect-capital/
 *
 * @author Timothy Julian
 * @version $Id: DetectCapital.java, v 0.1 2026‐12‐10 23.42 timothy.julian Exp $$
 */
public class DetectCapital {

    public DetectCapital() {
        Judge j = new Judge();
        j.check("true", detectCapitalUse("USA"));
        j.check("false", detectCapitalUse("FlaG"));
        j.done();
    }

    // ==== leetcode:begin ====
    public boolean detectCapitalUse(String word) {
        boolean firstLetter = false;
        char[] arr = word.toCharArray();
        int countUpper = 0;
        for (int i = 0; i < arr.length; i++) {
            if (i == 0 && Character.isUpperCase(arr[i])){
                firstLetter = true;
                countUpper++;
            } else if (Character.isUpperCase(arr[i])) {
                countUpper++;
            }
        }

        if (countUpper != arr.length) {
            if (!firstLetter && countUpper > 0) return false;
            else if (firstLetter && countUpper > 1) return false;
        }

        return true;
    }
    // ==== leetcode:end ====

    public static void main(String[] args) {
        new DetectCapital();
    }
}
