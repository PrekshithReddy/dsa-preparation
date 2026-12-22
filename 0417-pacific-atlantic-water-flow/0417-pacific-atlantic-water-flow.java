class Solution {
    int m, n;
    int[][] heights;
    boolean[][] pacific;
    boolean[][] atlantic;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        this.heights = heights;
        m = heights.length;
        n = heights[0].length;

        pacific = new boolean[m][n];
        atlantic = new boolean[m][n];

        // Pacific: top and left boundaries
        for (int i = 0; i < m; i++)
            dfs(i, 0, pacific);

        for (int j = 0; j < n; j++)
            dfs(0, j, pacific);

        // Atlantic: bottom and right boundaries
        for (int i = 0; i < m; i++)
            dfs(i, n - 1, atlantic);

        for (int j = 0; j < n; j++)
            dfs(m - 1, j, atlantic);

        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    ans.add(Arrays.asList(i, j));
                }
            }
        }

        return ans;
    }

    void dfs(int r, int c, boolean[][] visited) {
        if (visited[r][c]) return;

        visited[r][c] = true;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int k = 0; k < 4; k++) {
            int nr = r + dr[k];
            int nc = c + dc[k];

            if (nr >= 0 && nr < m &&
                nc >= 0 && nc < n &&
                !visited[nr][nc] &&
                heights[nr][nc] >= heights[r][c]) {

                dfs(nr, nc, visited);
            }
        }
    }
}