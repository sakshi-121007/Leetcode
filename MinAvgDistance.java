static class MinAvgDistance {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int bestIndex = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;

            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                bestIndex = i;
            }
        }

        return bestIndex;
    }
}

public static void main(String[] args) {
    MinAvgDistance sol = new MinAvgDistance();

    int[] example1 = { 2, 5, 3, 9, 5, 3 };
    System.out.println("Output 1: " + sol.minimumAverageDifference(example1)); // Expected: 3

    int[] example2 = { 0 };
    System.out.println("Output 2: " + sol.minimumAverageDifference(example2)); // Expected: 0
}
