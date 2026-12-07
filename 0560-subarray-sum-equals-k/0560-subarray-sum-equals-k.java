
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int subarraySum(int[] nums, int k) {

        // Step 1: Create HashMap to store prefix sum and its frequency
        Map<Integer, Integer> sumCountMap = new HashMap<>();

        // Step 2: Initialize prefix sum 0 with frequency 1
        sumCountMap.put(0, 1);

        // Step 3: Initialize result and prefix sum
        int result = 0;
        int prefixSum = 0;

        // Step 4: Traverse the array
        for (int num : nums) {

            // Calculate running prefix sum
            prefixSum += num;

            // Check if prefixSum - k exists in HashMap
            if (sumCountMap.containsKey(prefixSum - k)) {

                // Add its frequency to the result
                result += sumCountMap.get(prefixSum - k);
            }

            // Update frequency of the current prefix sum
            sumCountMap.put(
                prefixSum,
                sumCountMap.getOrDefault(prefixSum, 0) + 1
            );
        }

        // Step 5: Return total number of subarrays
        return result;
    }
}
