class Solution {
    public boolean winnerSquareGame(int n) {
        boolean [] arr= new boolean[n+1];
        for (int i=1;i<=n;i++){
            for(int k=1;k*k<=i;k++){
                if(!arr[i-k*k]){
                    arr[i]=true;
                    break;
                }
            }
        }
        return arr[n];
    }
}