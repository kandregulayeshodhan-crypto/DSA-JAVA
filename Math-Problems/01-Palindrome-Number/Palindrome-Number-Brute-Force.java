class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        String original = String.valueOf(x);
        String reversed = "";

        for (int i = original.length() - 1; i >= 0; i--) {
            reversed += original.charAt(i);
        }

        return original.equals(reversed);
    }
}
