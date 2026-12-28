class Solution {
    public int mySqrt(int x) {
        int start = 0;
        int end = x;
        int ans = 0;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            // Your logic here
            if (mid * mid == x) {
                ans = mid;
                break;
            }
            
            if (mid * mid > x) {
                end = mid - 1;
            } else {
                ans = mid;
                start = mid + 1;
            }
            
        }
        return ans;
    }
}