class Solution {
    public int removeDuplicates(int[] nums) {

        ArrayList<Integer> temp = new ArrayList<>();

        for (int j = 0; j < nums.length; j++) {

            if (temp.isEmpty() || nums[j] != temp.get(temp.size() - 1)) {
                temp.add(nums[j]);
            }
        }

        // Copy unique elements back
        for (int i = 0; i < temp.size(); i++) {
            nums[i] = temp.get(i);
        }

        return temp.size();
    }
}
