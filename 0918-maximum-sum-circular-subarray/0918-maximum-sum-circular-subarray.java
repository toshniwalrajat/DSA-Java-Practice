
class Solution {
    public int maxSubarraySumCircular(int[] nums) {

        int totalSum = 0;

        int currentMax = 0;
        int maxSum = nums[0];

        int currentMin = 0;
        int minSum = nums[0];

        for (int num : nums) {

            // Calculate maximum subarray sum
            currentMax = Math.max(num, currentMax + num);
            maxSum = Math.max(maxSum, currentMax);

            // Calculate minimum subarray sum
            currentMin = Math.min(num, currentMin + num);
            minSum = Math.min(minSum, currentMin);

            // Calculate total array sum
            totalSum += num;
        }

        // Handle all-negative array
        if (maxSum < 0) {
            return maxSum;
        }

        // Maximum circular subarray sum
        int circularSum = totalSum - minSum;

        // Return the better of two cases
        return Math.max(maxSum, circularSum);
    }
}
