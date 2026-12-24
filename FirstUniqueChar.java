import java.util.HashMap;

class FirstUniqueChar {
    public int firstUniqChar(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        // First loop
        for (int i = 0; i < s.length(); i++) {

            // Write the frequency-counting statement here
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch, 0) + 1);

        }

        // We will write the second loop next.
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);
            if (map.get(ch) == 1) {
            return i;
            }
        }
        return -1;
    }
}