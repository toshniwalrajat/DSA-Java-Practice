
class Solution {
    public boolean canJump(int[] nums) {

        int maxReach = 0;

        for (int i = 0; i < nums.length; i++) {

            // Check whether current index is reachable
            if (i > maxReach) {
                return false;
            }

            // Update farthest reachable position
            maxReach = Math.max(maxReach, i + nums[i]);

            // If we can reach the last index
            if (maxReach >= nums.length - 1) {
                return true;
            }
        }

        return true;
    }
}
