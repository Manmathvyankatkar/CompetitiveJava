import java.util.*;

public class MajorityElement {
    public int majorityElement(int[] nums) {

        // Your logic here
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int key : map.keySet()) {
            if (map.get(key) > nums.length / 2) {
                return key;
            }

            
        }

        return -1;

    }
    
}
