import java.util.HashMap;

public class ValidAnagram {

    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        // First loop: Count characters in s
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);

            // Write your condition here
            if (!map.containsKey(ch) || map.get(ch) == 0) {
                return false;
            }

            // Decrease frequency here
            map.put(ch, map.getOrDefault(ch, 0) - 1);
            
        }

        return true;
    }
}