
class Solution {
    public int firstMissingPositive(int[] nums) {

        // Step 1: Clean the array
        // Replace all negative numbers, zero, and numbers greater than n
        // with n + 1 because they are not useful for finding the answer.

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] <= 0 || nums[i] > nums.length) {

                nums[i] = nums.length + 1;
            }
        }

        // Step 2: Mark the presence of positive numbers
        // Use the index (number - 1) to mark the number as present.

        for (int i = 0; i < nums.length; i++) {

            int num = Math.abs(nums[i]);

            // Ignore numbers greater than n
            if (num > nums.length) {
                continue;
            }

            // Mark the corresponding index as negative
            if (nums[num - 1] > 0) {

                nums[num - 1] = -nums[num - 1];
            }
        }

        // Step 3: Find the first missing positive number
        // The first positive value represents a missing number.

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] > 0) {

                return i + 1;
            }
        }

        // If all numbers from 1 to n are present,
        // the answer will be n + 1.

        return nums.length + 1;
    }
}
