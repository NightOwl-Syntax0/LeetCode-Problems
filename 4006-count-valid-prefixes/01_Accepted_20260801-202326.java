class Solution {
    public int countValidPrefixes(String s) {
      int count=0;  
      int count1=0;  
      int result=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='0'){
                count++;
            } else{
                count1++;
            }
            if(Math.abs(count-count1)<=1){
                result++;
            }
        }
        return result;
    }
}