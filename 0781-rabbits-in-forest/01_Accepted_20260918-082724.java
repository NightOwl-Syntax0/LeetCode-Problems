class Solution {
    public int numRabbits(int[] answers) {
        int total = 0;
        int[] count = new int[1000];
        
        for (int answer : answers) {
            if (count[answer] % (answer + 1) == 0) {
                total += (answer + 1);
            }
            count[answer]++;
        }
        
        return total;
    }
}
