class Solution {
    public boolean isPalindrome(String s) {
        int m = s.length() - 1;
        String word = s.toLowerCase();

        int i = 0;

        while (i < m) {

            if (!Character.isLetterOrDigit(word.charAt(i))) {
                i++;
            }
            else if (!Character.isLetterOrDigit(word.charAt(m))) {
                m--;
            }
            else if (word.charAt(i) == word.charAt(m)) {
                i++;
                m--;
            }
            else {
                return false;
            }
        }

        return true;
    }
}