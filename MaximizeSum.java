import java.util.Arrays;

public class MaximizeSum {

    public int maximizeSum(int[] arr, int k) {

        // Your logic here
        Arrays.sort(arr);

        for ( int i = 0; i < arr.length; i++) {

            if ( arr[i] < 0 && k > 0 ) {
                arr[i] = -arr[i];
                k--;
            }
        }

        if(k % 2 != 0) {
            arr[0] = -arr[0];
        }

        int sum = 0;

        for ( int num : arr) {
            sum += num;
        }

        return sum;

    }
}