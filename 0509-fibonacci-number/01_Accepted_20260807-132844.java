class Solution {
    public int fib(int n) {
        if(n==1){
            return 1;
        }
        int result=factorial(n-1)+factorial(n-2);
        return result;
    }
    public int factorial(int n){
        int a =0;
        int b=1;
        int temp=0;
        for(int i=1;i<=n;i++){
            temp=a+b;
            a=b;
            b=temp;
        }
        return a;
    }
}