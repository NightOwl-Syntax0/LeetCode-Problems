class Solution {
    public int[] getStrongest(int[] arr, int k) {
        Arrays.sort(arr);
        int n = arr.length;
        int median = arr[(n - 1) / 2];
        
        int left = 0;
        int right = n - 1;
        int[] res = new int[k];
        
        for (int i = 0; i < k; i++) {
            if (Math.abs(arr[right] - median) >= Math.abs(arr[left] - median)) {
                res[i] = arr[right];
                right--;
            } else {
                res[i] = arr[left];
                left++;
            }
        }
        return res;
    }
}
