import java.util.Arrays;

class Solution {
    public int removeDuplicates(int[] nums) {
        int writeIndex = 0;

        for (int num : nums) {
            if (writeIndex < 2 || num != nums[writeIndex - 2]) {
                nums[writeIndex] = num;
                writeIndex++;
            }
        }

        return writeIndex;
    }
}

public class RemoveDuplicateII {
    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 2, 3};
        int k = new Solution().removeDuplicates(nums);
        System.out.println("k = " + k + ", nums = " +
                Arrays.toString(Arrays.copyOf(nums, k)));
    }
}