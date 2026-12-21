 class Solution {
    public void moveZeroes(int[] nums) {

        int[] temp = new int[nums.length];
        int index = 0;

        // Store non-zero elements
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] != 0) {
                temp[index] = nums[i];
                index++;
            }
        }

        // Copy non-zero elements back
        for(int i = 0; i < index; i++) {
            nums[i] = temp[i];
        }

        // Fill remaining positions with zeros
        for(int i = index; i < nums.length; i++) {
            nums[i] = 0;
        }
    }
}