class Solution {
    public int gcdOfOddEvenSums(int n) {
      if(n==1){
            return 1;
        }
      int a=n*(n+1);
      int b=n*n;  
      return gcd(b,a);
    }
    public int gcd(int a, int b){
        while(b!=0){
            int temp=b;
            b=b%a;
            a=temp;
        }
        return a;
    }
}