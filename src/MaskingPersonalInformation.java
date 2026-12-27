import java.util.Locale;

/**
 * 831. Masking Personal Information (Medium)
 * https://leetcode.com/problems/masking-personal-information/
 *
 * @author Timothy Julian
 * @version $Id: MaskingPersonalInformation.java, v 0.1 2026‐12‐27 16.38 timothy.julian Exp $$
 */
public class MaskingPersonalInformation {

    public MaskingPersonalInformation() {
        Judge j = new Judge();
        j.check("l*****e@leetcode.com", maskPII("LeetCode@LeetCode.com"));
        j.check("a*****b@qq.com", maskPII("AB@qq.com"));
        j.check("***-***-7890", maskPII("1(234)567-890"));
        j.done();
    }

    // ==== leetcode:begin ====
    public String maskPII(String s) {
        StringBuilder ans = new StringBuilder();
        if (s.contains("@")){
            int indexAt = s.indexOf('@');
            char firstLetter = Character.toLowerCase(s.charAt(0));
            char lastLetter = Character.toLowerCase(s.charAt(indexAt-1));
            String domain = s.substring(indexAt);
            ans.append(firstLetter).append("*****").append(lastLetter).append(domain.toLowerCase(Locale.ROOT));
        } else {
            String trimmedPhone = s.replace("+", "").replace("-", "").replace("(", "").replace(")", "").replace(" ", "");
            int size = trimmedPhone.length();
            if (size > 10) {
                ans.append("+");
                for (int i = 0; i < size - 10;i ++) {
                    ans.append("*");
                }
                ans.append("-");
            }
            ans.append("***-***-");
            StringBuilder lastNumber = new StringBuilder();
            for (int i = 1; i <= 4; i++) {
                lastNumber.append(trimmedPhone.charAt(trimmedPhone.length() - i));
            }
            ans.append(lastNumber.reverse());
        }

        return ans.toString();
    }
    // ==== leetcode:end ====

    public static void main(String[] args) {
        new MaskingPersonalInformation();
    }
}
