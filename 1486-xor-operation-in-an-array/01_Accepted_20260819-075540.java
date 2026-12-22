class Solution {
    public int xorOperation(int n, int start) {
        int k=0;
        for(int i=start; i<start+n*2; i=i+2){
            k ^= i;
        }
        return k;
    }
}