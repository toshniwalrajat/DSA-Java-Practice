
import java.util.*;

class Solution {
    public List<Integer> majorityElement(int[] nums) {

        // Step 1: Initialize two candidates
        int el1 = 0;
        int el2 = 0;

        // Step 2: Initialize their counts
        int count1 = 0;
        int count2 = 0;

        // Step 3: Find two potential majority elements
        for (int i = 0; i < nums.length; i++) {

            if (count1 == 0 && nums[i] != el2) {

                count1 = 1;
                el1 = nums[i];

            } else if (count2 == 0 && nums[i] != el1) {

                count2 = 1;
                el2 = nums[i];

            } else if (el1 == nums[i]) {

                count1++;

            } else if (el2 == nums[i]) {

                count2++;

            } else {

                count1--;
                count2--;
            }
        }

        // Step 4: Verify the actual frequency of both candidates
        count1 = 0;
        count2 = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == el1) {
                count1++;
            }

            if (nums[i] == el2) {
                count2++;
            }
        }

        // Step 5: Store the valid majority elements
        List<Integer> ans = new ArrayList<>();

        if (count1 > nums.length / 3) {
            ans.add(el1);
        }

        if (count2 > nums.length / 3 && el1 != el2) {
            ans.add(el2);
        }

        // Step 6: Return the answer
        return ans;
    }
}
