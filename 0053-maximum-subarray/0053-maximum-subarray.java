
class Solution {
    public int maxSubArray(int[] nums) {

        int currentSum = 0;
        int maxSum = nums[0];

        for (int i = 0; i < nums.length; i++) {

            // Add current element
            currentSum += nums[i];

            // Update maximum sum
            maxSum = Math.max(maxSum, currentSum);

            // If sum becomes negative, reset it
            if (currentSum < 0) {
                currentSum = 0;
            }
        }

        return maxSum;
    }
}
