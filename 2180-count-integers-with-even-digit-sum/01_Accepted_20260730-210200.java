class Solution {
    public int countEven(int num) {
        int count=0;
        for(int i=2;i<=num;i++){
            if(sum(i)%2==0){
                count++;
            }
        }
        return count;
    }
    public int sum(int a){
        int add=0;
        while(a!=0){
            add+=a%10;
            a/=10;
        }
        return add;
    }
}