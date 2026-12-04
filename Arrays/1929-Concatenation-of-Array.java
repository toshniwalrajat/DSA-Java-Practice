class Solution {
    public int[] getConcatenation(int[] nums) {


        int n = nums.length;

        int[] ans = new int[2*n];

        for(int i = 0; i < n; i++){

            ans[i] = nums[i];          // first copy
            ans[i + n] = nums[i];      // second copy , shifted by n
        }
        return ans;


        
    }
        public static void main(String[] args) {
        Solution sol = new Solution();

        int[][] inputs = {
            {1, 2, 1},
            {1, 3, 2, 1},
            {1}
        };

        int[][] expected = {
            {1, 2, 1, 1, 2, 1},
            {1, 3, 2, 1, 1, 3, 2, 1},
            {1, 1}
        };

        for (int t = 0; t < inputs.length; t++) {
            int[] result = sol.getConcatenation(inputs[t]);
            boolean pass = Arrays.equals(result, expected[t]);

            System.out.println("Test " + (t + 1) + ": " + (pass ? "PASS" : "FAIL"));
            System.out.println("  Input:    " + Arrays.toString(inputs[t]));
            System.out.println("  Output:   " + Arrays.toString(result));
            System.out.println("  Expected: " + Arrays.toString(expected[t]));
        }
    }

}