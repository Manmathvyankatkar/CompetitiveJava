public class MaximumSumArray {
    public int maxSubArray(int[] nums) {

        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int start = 0; start < nums.length; start++) {
            currentSum = 0;
            for (int end = start; end < nums.length; end++) {
                currentSum = currentSum + nums[end];
                
                maxSum = Math.max(currentSum, maxSum);
            }
        }

        return maxSum;
    }
}
