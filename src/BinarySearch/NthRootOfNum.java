package BinarySearch;

class Solution15{
    public int NthRoot(int n, int num){
        int low = 0;
        int high = num;

        while(low <= high){
            int mid = low + (high - low) / 2;
            long ans = 1;

            for(int i = 0; i < n; i++){
                ans = ans * mid;

                if(ans > num){
                    break;
                }
            }

            if(ans == num){
                return mid;
            }
            else if(ans < num){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return -1;
    }
}
public class NthRootOfNum {
    public static void main(String[] args) {
        Solution15 sol = new Solution15();

        System.out.print(sol.NthRoot(5, 32));
    }
}
