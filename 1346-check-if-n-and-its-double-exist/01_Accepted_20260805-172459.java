import java.util.Arrays;

class Solution {
    public boolean checkIfExist(int[] arr) {

        Arrays.sort(arr);
        
        for (int i = 0; i < arr.length; i++) {
            int target = arr[i] * 2;
            int index = binarySearch(arr, target);
          
            if (index != -1 && index != i) {
                return true;
            }
        }
        
        return false;
    }
    
    private int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return -1;
    }
}
