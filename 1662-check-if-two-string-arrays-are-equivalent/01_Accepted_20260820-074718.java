class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        String w1="";
        String w2="";
        int n= word1.length;
        int m= word2.length;
        for(int i=0;i<n;i++){
            w1 += word1[i];
        }
        for(int i=0;i<m;i++){
            w2 += word2[i];
        }
        return w1.equals(w2);
    }
}