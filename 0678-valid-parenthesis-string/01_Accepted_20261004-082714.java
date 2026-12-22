class Solution {
    public boolean checkValidString(String s) {
        int min = 0;
        int max = 0;
        
        for (char c : s.toCharArray()) {
            if (c == '(') {
                min++;
                max++;
            } else if (c == ')') {
                min = Math.max(0, min - 1);
                max--;
            } else { // c == '*'
                min = Math.max(0, min - 1); // treat '*' as ')'
                max++;                          // treat '*' as '('
            }
            
            if (max < 0) {
                return false; // More ')' than '(' and '*' combined
            }
        }
        
        return min == 0;
    }
}
