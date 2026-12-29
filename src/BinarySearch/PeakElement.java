package BinarySearch;

class Solution13{
    public int findPeakElement(int[] nums){
        int low = 0;
        int high = nums.length - 1;

        while(low < high){
            int mid = low + (high - low) / 2;

            if(nums[mid] > nums[mid + 1]){
                high = mid;
            }
            else{
                low = mid + 1;
            }
        }
        return low;

    }
}
public class PeakElement {
    public static void main(String[] args) {
        Solution13 sol = new Solution13();

        int[] arr = { 1, 2, 1, 3, 5, 6, 4};

        System.out.println(sol.findPeakElement(arr));
    }
}
