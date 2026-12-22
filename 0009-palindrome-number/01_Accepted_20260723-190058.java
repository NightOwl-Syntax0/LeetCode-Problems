class Solution {
    public boolean isPalindrome(int x) {
        int n=x;
        int reversed = 0;
            while (x != 0) {
                int last = x % 10;
                reversed = (reversed * 10) + last;
                x = x / 10;
            }
            if ((n>0 && n == reversed) || (n<10 && n>=0)) {
                return true;
            } else {
                return false;
            }
    }
}