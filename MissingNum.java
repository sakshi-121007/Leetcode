class Solution {
    public int missingNumber(int[] nums) {
        int xor = nums.length;
        for (int i = 0; i < nums.length; i++) {
            xor ^= i ^ nums[i];
        }
        return xor;
    }
}

public class MissingNum {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[][] testCases = {
            {3, 0, 1},
            {0, 1},
            {9, 6, 4, 2, 3, 5, 7, 0, 1}
        };

        for (int[] nums : testCases) {
            System.out.println(solution.missingNumber(nums));
        }
    }
}