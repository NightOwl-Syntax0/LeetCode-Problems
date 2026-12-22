class Solution {
    public int maximumDifference(int[] nums) {
        int n=nums.length;
        int diff=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int minus=nums[j]-nums[i];
                if(minus>diff){
                    diff=minus;
                }
            }
        }
        if(diff==0){
            return -1;
        } else{
            return diff;
        }
    }
}