import java.util.HashMap;

public class twoSum {
    public int[] twoSum(int[] nums, int target) {

        // Write your logic here

        HashMap<Integer, Integer> map = new HashMap<>();

        int i = 0;
        int j = 0;
        int complement = 0;

        for(i = 0; i < nums.length(); i++) {
            
            complement = target - nums[i];
            if(map.containsKey(complement)) {
                return new int[]{i, map.get(complement)};
            } else {
                map.put(nums[i], i);
            }
            
            
        }

        return new int[] {};
    }
} 