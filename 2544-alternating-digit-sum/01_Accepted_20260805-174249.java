class Solution {
    public int alternateDigitSum(int n) {
        int Sum = 0;
        int Sign = 1;
        while (n > 0) {
            Sign = -Sign; 
            Sum += Sign * (n % 10);
            n /= 10;
        }
        return Sign * Sum; 
    }
}
