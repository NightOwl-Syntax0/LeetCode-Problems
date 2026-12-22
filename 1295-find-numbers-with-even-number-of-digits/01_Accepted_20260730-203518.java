class Solution {
    public int findNumbers(int[] nums) {
        int n=nums.length;
        int count =0;
        for(int i=0;i<n;i++){
            if(sum(nums[i])%2==0){
                count++;
            }
        }
        return count;
    }
    public int sum(int a){
        int sum=0;
        while(a!=0){
            a/=10;
            sum++;
        }
        return sum;
    }
}