public class IsPalindrome {
    public boolean isPalindrome(String s) {
        s = s.trim();
        s = s.toLowerCase();
        s = s.replaceAll("\\s+"," ");

        char arr[] = s.toCharArray();
        
        int left = 0;
        int right = s.length() - 1;
        boolean bFlag = false;

        while (left < right) {
            if (arr[left] == arr[right]) {
                bFlag = true;
            } else {
                bFlag = false;
            }
            left++;
            right--;
        }

        return bFlag;
    }
}
