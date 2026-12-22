class Solution {
    public int addDigits(int num) {

        while (num >= 10) {
            num = add(num); 
        }
        return num;
    }

    public int add(int n) {
        int addition = 0;
        while (n != 0) {
            addition += n % 10;
            n = n / 10;
        }
        return addition;
    }
}
