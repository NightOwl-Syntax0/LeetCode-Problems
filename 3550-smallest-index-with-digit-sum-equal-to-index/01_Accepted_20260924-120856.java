class Solution {
    public int smallestIndex(int[] nums) {
           int n=nums.length;
           int number=0;
           for(int i=0;i<n;i++){
                if(sum(nums[i])==i){
                    return i;
                }
            }
            return -1;
    }

    public int sum(int n){
        int add=0;
        while(n!=0){
            add+=n%10;
            n=n/10;
        }
        return add;
    }
}