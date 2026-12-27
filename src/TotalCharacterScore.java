import java.util.Arrays;

/**
 * 4148. Total Character Score (Easy)
 * https://leetcode.com/problems/total-character-score/
 *
 * @author Timothy Julian
 * @version $Id: TotalCharacterScore.java, v 0.1 2026‐12‐27 15.08 timothy.julian Exp $$
 */
public class TotalCharacterScore {

    public TotalCharacterScore() {
        Judge j = new Judge();
        j.check("4", calculateScore("aabbc", "abc", new int[]{2, 1, 3}));
        j.check("2", calculateScore("aba", "abc", new int[]{1, 2, 5}));
        j.check("4", calculateScore("leetcode", "etc", new int[]{2, 1, 2}));
        j.done();
    }

    // ==== leetcode:begin ====
    public int calculateScore(String word, String chars, int[] limits) {
        var mapLetter = new int[26];
        var sum = 0;
        for(var i = 0; i < word.length(); i++) {
            mapLetter[word.charAt(i) - 'a']+=1;
        }

        for (int i = 0; i < chars.length(); i++) {
            sum += Math.min(mapLetter[chars.charAt(i) - 'a'], limits[i]);
        }


        return sum;
    }
    // ==== leetcode:end ====

    public static void main(String[] args) {
        new TotalCharacterScore();
    }
}
