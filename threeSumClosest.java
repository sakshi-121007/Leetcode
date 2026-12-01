import java.util.Arrays;

class threeSumClosest {
    public static void main(String[] args) {
        int[] nums = { -1, 2, 1, -4 };
        int target = 1;

        threeSumClosest solution = new threeSumClosest();
        System.out.println(solution.threeSumClosest(nums, target));
    }

    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        long closestSum = (long) nums[0] + nums[1] + nums[2];

        for (int i = 0; i < n - 2; i++) {
            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                long currentSum = (long) nums[i] + nums[left] + nums[right];

                if (Math.abs((long) target - currentSum) < Math.abs((long) target - closestSum)) {
                    closestSum = currentSum;
                }

                if (currentSum < target) {
                    left++;
                } else if (currentSum > target) {
                    right--;
                } else {
                    return (int) currentSum;
                }
            }
        }

        return (int) closestSum;
    }
}