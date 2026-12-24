
class Solution {
    public boolean lemonadeChange(int[] bills) {

        int five = 0;
        int ten = 0;

        for (int bill : bills) {

            // Customer gives $5
            if (bill == 5) {
                five++;
            }

            // Customer gives $10
            else if (bill == 10) {

                // Need one $5 as change
                if (five > 0) {
                    five--;
                    ten++;
                } else {
                    return false;
                }
            }

            // Customer gives $20
            else if (bill == 20) {

                // Greedy: Prefer $10 + $5
                if (ten > 0 && five > 0) {
                    ten--;
                    five--;
                }

                // Otherwise use three $5 bills
                else if (five >= 3) {
                    five -= 3;
                }

                // Cannot provide $15 change
                else {
                    return false;
                }
            }
        }

        return true;
    }
}
