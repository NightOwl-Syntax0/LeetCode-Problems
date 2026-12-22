class Solution {
    public boolean isValid(String s) {
        if (s.length() % 2 != 0) return false;
        char[] stack = new char[s.length()];
        int p = 0; 
        
        for (char c : s.toCharArray()){
            if (c == '(') {
                stack[p++] = ')'; 
            } else if (c == '{') {
                stack[p++] = '}';
            } else if (c == '[') {
                stack[p++] = ']';
            } 
            else if (p == 0 || stack[--p] != c) {
                return false;
            }
        }
        
        return p == 0;
    }
}
