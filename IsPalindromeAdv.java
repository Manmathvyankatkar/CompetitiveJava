public class IsPalindromeAdv {
    public boolean isPalindrome(String s) {
        char arr[] = s.toCharArray();
        
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            if (!Character.isLetterOrDigit(arr[left])) {
                // What should happen here?
                left++;
                continue;
            }

            if (!Character.isLetterOrDigit(arr[right])) {
                // What should happen here?
                right--;
                continue;
            }

            if (Character.toLowerCase(arr[left]) !=
                Character.toLowerCase(arr[right])) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
    
}
