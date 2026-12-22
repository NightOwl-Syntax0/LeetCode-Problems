class Solution {
    public int[] shuffle(int[] nums, int n) {
        int a=nums.length;
        int[]arr=new int[a];
        int one=0;
        int two=n;
        for(int i=0;i<a;i++){
            if(i%2==0){
                arr[i]=nums[one];
                one++;
            }else{
                arr[i]=nums[two];
                two++;
            }
        }
        return arr;
    }
}