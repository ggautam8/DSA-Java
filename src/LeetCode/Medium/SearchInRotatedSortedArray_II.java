class Solution81{
    public boolean search(int[] nums, int target){
        int low = 0;
        int high = nums.length - 1;

        while(low <= high){
            int mid = low + (high - low)  /2;

            if(nums[mid] == target){
                return true;
            }
            if(nums[low] == nums[mid] && nums[mid] == nums[high]){
                low = low + 1;
                high = high - 1;
                continue;
            }

            if(nums[low] <= nums[mid]){
                if(target >= nums[low] && target < nums[mid]){
                    high = mid - 1;
                }
                else{
                    low = mid + 1;
                }
            }
            else{
                if(target > nums[mid] && target <= nums[high]){
                    low = mid + 1;
                }
                else{
                    high = mid - 1;
                }
            }
        }

        return false;
    }
}
public class SearchInRotatedSortedArray_II {
    public static void main(String[] args) {
        Solution81 sol = new Solution81();

        int[] arr = { 1, 0, 1, 1, 1};

        if(sol.search(arr, 0)){
            System.out.print("True");
        }
        else{
            System.out.print("False");
        }
    }
}
