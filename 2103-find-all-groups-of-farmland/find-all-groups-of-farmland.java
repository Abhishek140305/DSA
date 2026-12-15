class Solution {
    int m, n, maxR, maxC;

    void dfs(int[][] land, int r, int c) {
        if (r < 0 || c < 0 || r >= m || c >= n || land[r][c] != 1) return;
        land[r][c] = 2;
        maxR = Math.max(maxR, r);
        maxC = Math.max(maxC, c);
        dfs(land, r + 1, c);
        dfs(land, r - 1, c);
        dfs(land, r, c + 1);
        dfs(land, r, c - 1);
    }

    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;
        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    maxR = i;
                    maxC = j;
                    dfs(land, i, j);
                    ans.add(new int[]{i, j, maxR, maxC});
                }
            }
        }

        return ans.toArray(new int[0][]);
    }
}