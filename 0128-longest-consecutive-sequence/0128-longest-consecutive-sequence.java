
import java.util.HashMap;
import java.util.Map;

class Solution {

    public int longestConsecutive(int[] nums) {

        // Store each number in HashMap with initial value false
        int longestLength = 0;

        Map<Integer, Boolean> exploredMap = new HashMap<>();

        // Step 1: Insert all numbers into HashMap
        for (int num : nums) {
            exploredMap.put(num, false);
        }

        // Step 2: Traverse each number
        for (int num : nums) {

            // Initially, current sequence length is 1
            int currentLength = 1;

            // Step 3: Check in forward direction
            int nextNum = num + 1;

            // Continue while next number exists and is not explored
            while (exploredMap.containsKey(nextNum)
                    && exploredMap.get(nextNum) == false) {

                currentLength++;

                // Mark the number as explored
                exploredMap.put(nextNum, true);

                // Move to the next number
                nextNum++;
            }

            // Step 4: Check in reverse direction
            int prevNum = num - 1;

            // Continue while previous number exists and is not explored
            while (exploredMap.containsKey(prevNum)
                    && exploredMap.get(prevNum) == false) {

                currentLength++;

                // Mark the number as explored
                exploredMap.put(prevNum, true);

                // Move to the previous number
                prevNum--;
            }

            // Step 5: Update maximum sequence length
            longestLength = Math.max(longestLength, currentLength);
        }

        // Step 6: Return the longest consecutive sequence length
        return longestLength;
    }
}
