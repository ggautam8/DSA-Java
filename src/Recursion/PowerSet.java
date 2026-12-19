package Recursion;

import java.util.*;

class Solution3 {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        int n = nums.length;

        for (int num = 0; num < (1 << n); num++) {
            List<Integer> current = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                if ((num & (1 << i)) != 0) {
                    current.add(nums[i]);
                }
            }

            ans.add(current);
        }

        return ans;
    }
}

public class PowerSet {
    public static void main(String[] args) {

    }
}
