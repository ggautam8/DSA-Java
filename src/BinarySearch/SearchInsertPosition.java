package BinarySearch;

class Solution3{
    public int searchInsert(int[] nums, int target){
        int low = 0;
        int high = nums.length - 1;
        int ans = nums.length;

        while(low <= high){
            int mid = low + (high - low) / 2;

            if(nums[mid] >= target){
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return ans;
    }
}

public class SearchInsertPosition {
    public static void main(String[] args) {
        Solution3 sol = new Solution3();

        int[] arr = { 1, 3, 5, 6};

        int ind = sol.searchInsert(arr, 5);
        System.out.print(ind);
    }
}
