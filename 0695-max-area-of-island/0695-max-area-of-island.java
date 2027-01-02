class Solution {
    int bfs(int i, int j, int[][] grid, boolean[][] vis) {
        int m = grid.length;
        int n = grid[0].length;
        int area = 1;
        Queue<int[]> q = new LinkedList<>();
        int[] dx = { 1, -1, 0, 0 };
        int[] dy = { 0, 0, 1, -1 };
        q.add(new int[] { i, j });
        vis[i][j] = true;
        while (!q.isEmpty()) {
            int[] p = q.poll();
            int r = p[0], c = p[1];
            for (int k = 0; k < 4; k++) {
                int nr = r + dx[k];
                int nc = c + dy[k];
                if (nr >= 0 && nc >= 0 && nr < m && nc < n && grid[nr][nc] == 1 && !vis[nr][nc]) {
                    vis[nr][nc] = true;
                    area++;
                    q.add(new int[] { nr, nc });
                }
            }
        }

        return area;
    }
    public int maxAreaOfIsland(int[][] grid) {
         int m = grid.length;
        int n = grid[0].length;
        int ans = 0;
        boolean[][] vis = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1 && !vis[i][j]) {
                    int area = bfs(i, j, grid, vis);
                    ans = Math.max(area, ans);
                }
            }
        }

        return ans;
    }
}