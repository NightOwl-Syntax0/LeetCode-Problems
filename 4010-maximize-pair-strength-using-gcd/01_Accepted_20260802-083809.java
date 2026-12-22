class Solution {
    public long maxPairStrength(int[] nums) {
        int n=nums.length;
        long max=0;
        for(int i=0;i<n;i++){
            for(int j=1;j<n;j++){
                long g=gcd(nums[i], nums[j]);
                long product=(long)nums[i]*nums[j];
                long result=product/(g*g);
                if(max<result){
                    max=result;
                }
            }
        }
        return max;
    }
    public long gcd(long a, long b){
        while(b!=0){
            long temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}