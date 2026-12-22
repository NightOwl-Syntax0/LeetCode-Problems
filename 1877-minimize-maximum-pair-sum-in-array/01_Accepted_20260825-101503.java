class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int max=0;
        int n=nums.length;
        int left=0;
        int right=n-1;
        while(left<right){
            if(nums[left]+nums[right]>max){
                max=nums[left]+nums[right];
            }
            left++;
            right--;
        }
        return max;
    }
}