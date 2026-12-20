class Solution {
    public int maxSubArray(int[] nums) {
        int currBest = nums[0];
        int maxSum = nums[0];
        for(int i = 1; i < nums.length; i++){
            currBest = Math.max(currBest + nums[i], nums[i]);
            maxSum = Math.max(currBest, maxSum);
        }
        return maxSum;
    }
}
