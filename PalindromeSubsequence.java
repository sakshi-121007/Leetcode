import java.util.Scanner;

public class PalindromeSubsequence {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextLine()) {
            String s = scanner.nextLine().trim();
            System.out.println(new Solution().countPalindromes(s));
        }

        scanner.close();
    }
}
class Solution {
    private static final int MOD = 1_000_000_007;

    public int countPalindromes(String s) {
        int n = s.length();
        if (n < 5) {
            return 0;
        }
        long[][][] prefixPairs = new long[n][10][10];
        long[] leftCount = new long[10];

        for (int i = 0; i < n; i++) {
            int curr = s.charAt(i) - '0';
            if (i > 0) {
                for (int a = 0; a < 10; a++) {
                    for (int b = 0; b < 10; b++) {
                        prefixPairs[i][a][b] = prefixPairs[i - 1][a][b];
                    }
                }
            }
            for (int a = 0; a < 10; a++) {
                prefixPairs[i][a][curr] = (prefixPairs[i][a][curr] + leftCount[a]) % MOD;
            }
            leftCount[curr]++;
        }

        long[][][] suffixPairs = new long[n][10][10];
        long[] rightCount = new long[10];

        for (int i = n - 1; i >= 0; i--) {
            int curr = s.charAt(i) - '0';
            if (i < n - 1) {
                for (int b = 0; b < 10; b++) {
                    for (int a = 0; a < 10; a++) {
                        suffixPairs[i][b][a] = suffixPairs[i + 1][b][a];
                    }
                }
            }
            for (int a = 0; a < 10; a++) {
                suffixPairs[i][curr][a] = (suffixPairs[i][curr][a] + rightCount[a]) % MOD;
            }
            rightCount[curr]++;
        }

        long ans = 0;
        for (int i = 2; i <= n - 3; i++) {
            for (int a = 0; a < 10; a++) {
                for (int b = 0; b < 10; b++) {
                    long left = prefixPairs[i - 1][a][b];
                    long right = suffixPairs[i + 1][b][a];
                    ans = (ans + (left * right) % MOD) % MOD;
                }
            }
        }

        return (int) ans;
    }
}