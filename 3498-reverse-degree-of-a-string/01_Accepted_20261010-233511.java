class Solution {
    public int reverseDegree(String s) {
        int result = 0;
        int n = s.length();
        for(int i =0;i<n;i++){
        int rev = 26-(s.charAt(i) - 'a' + 1) +1;
        result += rev*(i+1);
        }
        return result;
    }
}