public class ProductExceptSelf {

    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;

        int[] ans = new int[n];
        int[] pre = new int[n];
        int[] suff = new int[n];

        // Prefix 
        pre[0] = 1;

        for (int i = 1; i < n; i++) {
            pre[i] = pre[i - 1] * nums[i - 1]; 
        }

        // Suffix
        suff[n-1] = 1;

        for (int i = n-2; i < n; i--) {
            suff[i] = suff[i + 1] * nums[i + 1];
        }

        // Product of Array
        for (int i = 0; i < n; i++) {
            ans[i] = pre[i] * suff[i];
        }

        return ans;
    }
}