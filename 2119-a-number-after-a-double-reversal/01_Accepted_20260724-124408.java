class Solution {
    public boolean isSameAfterReversals(int num) {
        int reversal = 0;
            int original = num;
            while (num != 0) {
                reversal = (reversal * 10) + num % 10;
                num /= 10;
            }
            num = reversal;
            int reversal1 = 0;
            while (num != 0) {
                reversal1 = (reversal1 * 10) + num % 10;
                num /= 10;
            }
            if (original == reversal1) {
                return true;
            } else {
                return false;
            }
    }
}