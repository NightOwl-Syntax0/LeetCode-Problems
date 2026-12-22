class Solution {
    public boolean checkDivisibility(int n) {
        int k=n;
        int sum=0;
        int mul=1;
        while(n>0){
            sum += n%10;
            mul *= n%10;
            n /= 10;
        }
        if(k % (sum + mul) == 0){
            return true;
        }
        return false;
    }
}