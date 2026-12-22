class Solution {
    public int smallestNumber(int n, int t) {
        int k=0;
        for(int i=n;i<=100;i++){
            if(product(i)%t==0){
                k=i;
                break;
            }
        }
        return k;
    }
    public int product(int a){
        int product=1;
        while(a!=0){
            product *= a%10;
            a=a/10;
        }
        return product;
    }
}