class Solution {
    public int largestAltitude(int[] gain) {
        int n=0;
        int max=0;
        for(int i: gain){
            n += i;
            if(max<n){
                max=n;
            }
        }
        return max;
    }
}