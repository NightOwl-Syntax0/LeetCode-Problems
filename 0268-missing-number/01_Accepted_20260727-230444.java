class Solution {
    public int missingNumber(int[] nums) {
         int n = nums.length;
        int total = n + 1;
        int expected = (total * (total - 1)) / 2;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
        }
        return(expected - sum);
    }
}