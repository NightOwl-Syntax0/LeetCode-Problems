class Solution {
    public String capitalizeTitle(String title) {
        String arr[] = title.split(" ");
        int n = arr.length;
        
        for (int i = 0; i < n; i++) {
            if (arr[i].length() <= 2) {
                arr[i] = arr[i].toLowerCase();
            } else {
                String word = arr[i].toLowerCase();
                arr[i] = Character.toUpperCase(word.charAt(0)) + word.substring(1);
            }
        }
        return String.join(" ", arr);
    }
}
