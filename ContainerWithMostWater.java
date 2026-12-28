public class ContainerWithMostWater {

    public int maxArea(int[] height) {
        // Your logic here

        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;

        while (left < right) {

            int width = right - left;

            int area = Math.min(height[left], height[right]) * width;

            maxArea = Math.max(maxArea, area);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }
}