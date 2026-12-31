class Solution {
    public int findCenter(int[][] edges) {
        int a = edges[0][0];
        int b = edges[0][1];

        if (a == edges[1][0] || a == edges[1][1]) {
            return a;
        }
        return b;
    }
}

public class StarGraph {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[][] edges = {{1, 2}, {2, 3}, {4, 2}};

        System.out.println(solution.findCenter(edges));
    }
}