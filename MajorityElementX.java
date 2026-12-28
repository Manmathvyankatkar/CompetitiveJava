import java.util.*;

public class MajorityElementX {
    public int majorityElement(int[] nums) {

        int candidate = 0;
        int count = 0;

       for ( int num : nums) {
            if (count == 0) {
                candidate = num;
            }

            if (num == candidate) {
                count++;
            } else {
                count--;
            }
       }

       int frequency = 0;

        for (int num : nums) {
            if (num == candidate) {
                frequency++;
            }
        }

        if (frequency > nums.length / 2) {
            return candidate;
        }

        return -1;

    }
    
}
