import java.util.ArrayList;
import java.util.List;

/**
 * 482. License Key Formatting (Easy)
 * https://leetcode.com/problems/license-key-formatting/
 *
 * @author Timothy Julian
 * @version $Id: LicenseKeyFormatting.java, v 0.1 2026‐12‐16 11.34 timothy.julian Exp $$
 */
public class LicenseKeyFormatting {

    public LicenseKeyFormatting() {
        Judge j = new Judge();
        j.check("5F3Z-2E9W", licenseKeyFormatting("5F3Z-2e-9-w", 4));
        j.check("2-5G-3J", licenseKeyFormatting("2-5g-3-J", 2));
        j.done();
    }

    // ==== leetcode:begin ====
    public String licenseKeyFormatting(String s, int k) {
        StringBuilder answer = new StringBuilder();
        List<Character> raw = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != '-') {
                raw.add(s.charAt(i));
            }
        }

        int count = 0;
        for (int i = raw.size(); i >= 1; i--) {
            if (count % k == 0 && i != raw.size()) {
                answer.insert(0, '-');
            }
            answer.insert(0, Character.toUpperCase(raw.get(i - 1)));
            count++;
        }

        return answer.toString();
    }
    // ==== leetcode:end ====

    public static void main(String[] args) {
        new LicenseKeyFormatting();
    }
}
