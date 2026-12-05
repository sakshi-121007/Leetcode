import java.util.Scanner;

public class NQueensII {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            System.err.println("Please provide the board size as an integer.");
            return;
        }

        int n = scanner.nextInt();
        if (n < 1) {
            System.err.println("The board size must be at least 1.");
            return;
        }

        System.out.println(new Solution().totalNQueens(n));
    }
}

class Solution {
    private int n;
    private int fullMask;

    public int totalNQueens(int n) {
        if (n < 1) {
            return 0;
        }
        this.n = n;
        this.fullMask = (1 << n) - 1;
        return backtrack(0, 0, 0, 0);
    }

    private int backtrack(int row, int cols, int diag1, int diag2) {
        if (row == n) {
            return 1;
        }
        int count = 0;
        int available = fullMask & ~(cols | diag1 | diag2);
        while (available != 0) {
            int pick = available & -available;
            available &= available - 1;
            count += backtrack(
                    row + 1,
                    cols | pick,
                    (diag1 | pick) << 1,
                    (diag2 | pick) >>> 1);
        }
        return count;
    }
}