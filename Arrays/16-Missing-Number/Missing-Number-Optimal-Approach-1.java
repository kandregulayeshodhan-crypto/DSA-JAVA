class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        long expectedSum=(long)n*(n+1)/2;
        long originalSum=0;
        for(int i=0;i<n;i++) {
            originalSum+=nums[i];
        }
        return (int)(expectedSum-originalSum);
    }
}