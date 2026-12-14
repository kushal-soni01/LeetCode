class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int total = count(grid, m, n);
        int[][] reversed = new int[m][n];
        for (int i = 0; i < m; i++) {
            reversed[i] = grid[m - 1 - i];
        }        
        total += count(reversed, m, n);
        return total;
    }
    
    private int count(int[][] grid, int m, int n) {
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            dp[i] = grid[i].clone();
        }
        
        int ans = 0;
        for (int r = m - 2; r >= 0; r--) {
            for (int c = 1; c < n - 1; c++) {
                if (dp[r][c] == 1) {
                    dp[r][c] = 1 + Math.min(dp[r + 1][c - 1], 
                                   Math.min(dp[r + 1][c], dp[r + 1][c + 1]));
                    ans += dp[r][c] - 1;
                }
            }
        }
        return ans;
    }
}
