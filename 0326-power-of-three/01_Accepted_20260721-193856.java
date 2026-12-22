class Solution {
    public boolean isPowerOfThree(int n) {
        int x = 0;
            for (int i = 0; i < 31; i++) {
                if (Math.pow(3, i) == n) {
                    x = i;
                    break;
                } else {
                    x = -1;
                }
            }
            if (x>=0) {
                return true;
            } else {
                return false;
            }
    }
}