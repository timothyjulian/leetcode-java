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
        int[] lps = new int[s.length()];
        int length = 0;
        for (int i = 1; i < s.length(); i++){
            while (length > 0 && s.charAt(i) != s.charAt(length)) {
                length = lps[length - 1];
            }

            if (s.charAt(i) == s.charAt(length)) {
                length++;
            }
            lps[i] = length;
        }

//        IO.println(Arrays.toString(lps));

        String lpsWord = s.substring(0, s.length() - lps[lps.length-1]);
        if (lps[lps.length-1] == 0) return false;
//        IO.println(lpsWord);
        if (lpsWord.isEmpty()) return false;
        if (s.length() % lpsWord.length() != 0) return false;
        StringBuilder fullWord = new StringBuilder();
        for (int i = 0; i < s.length() / lpsWord.length(); i++) {
            fullWord.append(lpsWord);
        }
//        IO.println(fullWord.toString());

        return s.contentEquals(fullWord);
    }
    // ==== leetcode:end ====

    public static void main(String[] args) {
        new RepeatedSubstringPattern();
    }
}
