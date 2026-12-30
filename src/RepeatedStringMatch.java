
/**
 * 686. Repeated String Match (Medium)
 * https://leetcode.com/problems/repeated-string-match/
 *
 * @author Timothy Julian
 * @version $Id: RepeatedStringMatch.java, v 0.1 2026‐12‐30 17.24 timothy.julian Exp $$
 */
public class RepeatedStringMatch {

    public RepeatedStringMatch() {
        Judge j = new Judge();
        j.check("3", repeatedStringMatch("abcd", "cdabcdab"));
        j.check("2", repeatedStringMatch("a", "aa"));
        j.check("4", repeatedStringMatch("abc", "cabcabca"));
        j.check("2", repeatedStringMatch("aaaaaaaaaaaaaaaaaaaaaab", "ba"));
        j.done();
    }

    // ==== leetcode:begin ====
    public int repeatedStringMatch(String a, String b) {
        int[] alphabet = new int[26];
        for (int i = 0; i < b.length(); i++) {
            alphabet[b.charAt(i) - 'a']++;
        }

        char max = 'a';
        int maxNum = alphabet[0];
        for(int i = 1; i < alphabet.length; i++) {
            if(alphabet[i] > maxNum) {
                max = (char) (i + 'a');
                maxNum = alphabet[i];
            }
        }

        int count = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) == max) count++;
        }

        if (count == 0) return -1;

        int repeat = maxNum / count + 1;
        StringBuilder compare = new StringBuilder(a);
        for (int i = 1; i <= repeat + 1; i++) {
//            System.out.println(compare);
//            System.out.println(b);
            if (compare.toString().contains(b)) return i;
            compare.append(a);
        }

        return -1;
    }
    // ==== leetcode:end ====

    public static void main(String[] args) {
        new RepeatedStringMatch();
    }
}
