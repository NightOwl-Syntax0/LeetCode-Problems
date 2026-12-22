class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int arr[]=new int[2*n];
        int m=arr.length;
        int i=0;
        while(i<n){
            arr[i]=nums[i];
            arr[n+i]=nums[i];
            i++;
        }
        return arr;
    }
}