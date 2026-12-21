import java.util.HashSet;

class Solution {
    public int missingNumber(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        // Store all array elements
        for(int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        // Find the missing number
        for(int i = 0; i <= nums.length; i++) {
            if(!set.contains(i)) {
                return i;
            }
        }

        return -1;
    }
}