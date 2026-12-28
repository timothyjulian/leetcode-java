import java.util.Arrays;

/**
 * 459. Repeated Substring Pattern (Easy)
 * https://leetcode.com/problems/repeated-substring-pattern/
 *
 * @author Timothy Julian
 * @version $Id: RepeatedSubstringPattern.java, v 0.1 2026‐12‐28 23.59 timothy.julian Exp $$
 */
public class RepeatedSubstringPattern {

    public RepeatedSubstringPattern() {
        Judge j = new Judge();
        j.check("true", repeatedSubstringPattern("abab"));
        j.check("false", repeatedSubstringPattern("aba"));
        j.check("true", repeatedSubstringPattern("abcabcabcabc"));
        j.check("false", repeatedSubstringPattern("abac"));
        j.check("false", repeatedSubstringPattern("a"));
        j.check("true", repeatedSubstringPattern("abaababaab"));
        j.done();
    }

    // ==== leetcode:begin ====
    public boolean repeatedSubstringPattern(String s) {
        if (s.length() < 2) return false;
        int[] repeatedString = new int[s.length()];

        int compareIndex = 0;
        int length = 0;
        boolean repeating = false;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(compareIndex)) {
                repeating = true;
                length++;
                compareIndex++;
            } else {
                if (repeating) {
                    repeating = false;
                    length = 0;
                    compareIndex = i-1;
                }
            }
            repeatedString[i] = length;
        }

        IO.println(Arrays.toString(repeatedString));

        int lengthZero = 0;
        for (int i = 0; i < repeatedString.length; i++) {
            if (repeatedString[i] == 0) lengthZero++;
            else break;
        }

        String sub = s.substring(0, lengthZero);
        IO.println(sub);

        if (s.length() % sub.length() != 0) return false;

        int repeatedTime = s.length() / sub.length();

        StringBuilder finalSub = new StringBuilder();
        for (int i = 0; i < repeatedTime; i++) {
            finalSub.append(sub);
        }


        return finalSub.toString().equals(s);
    }
    // ==== leetcode:end ====

    public static void main(String[] args) {
        new RepeatedSubstringPattern();
    }
}
