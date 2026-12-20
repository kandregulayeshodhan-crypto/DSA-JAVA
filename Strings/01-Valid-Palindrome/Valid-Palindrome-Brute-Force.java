class Solution {
    public boolean isPalindrome(String s) {

        String clean = "";

        // Step 1: Remove unwanted characters
        // and convert to lowercase
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                clean += Character.toLowerCase(ch);
            }
        }

        // Step 2: Create reversed string
        String reverse = "";

        for (int i = clean.length() - 1; i >= 0; i--) {
            reverse += clean.charAt(i);
        }

        // Step 3: Compare
        return clean.equals(reverse);
    }
}
