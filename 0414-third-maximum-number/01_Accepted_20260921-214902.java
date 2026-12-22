class Solution {
    public int thirdMax(int[] nums) {
        int n =nums.length;
        Arrays.sort(nums);
        int Count = 1;
        for(int k=n-2;k>=0;k--){
            if(nums[k]!= nums[k+1]){
                Count++;
            }
            if(Count == 3){
                return nums[k];
            }
        }
        return nums[n-1];
    }
}