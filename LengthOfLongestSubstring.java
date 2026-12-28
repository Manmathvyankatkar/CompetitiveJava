import java.util.*;

public class LengthOfLongestSubstring {
    public int lengthOfLongestSubstring(String s) {
        if (s == null) {
            return 0;
        }

        Set<Character> characters = new HashSet<>();
        int longest = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char current = s.charAt(right);

            while (characters.contains(current)) {
                characters.remove(s.charAt(left));
                left++;
            }

            characters.add(current);
            longest = Math.max(longest, right - left + 1);
        }

        return longest;
    }
}
