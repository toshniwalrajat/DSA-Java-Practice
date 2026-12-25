
class Solution {
    public int maxTurbulenceSize(int[] arr) {

        int up = 1;
        int down = 1;

        int maxLength = 1;

        for (int i = 1; i < arr.length; i++) {

            // Current element is greater
            if (arr[i] > arr[i - 1]) {

                up = down + 1;
                down = 1;
            }

            // Current element is smaller
            else if (arr[i] < arr[i - 1]) {

                down = up + 1;
                up = 1;
            }

            // Equal elements break the pattern
            else {

                up = 1;
                down = 1;
            }

            // Update maximum length
            maxLength = Math.max(
                maxLength,
                Math.max(up, down)
            );
        }

        return maxLength;
    }
}
