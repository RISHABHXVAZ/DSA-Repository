class Solution {
    void dfs(int i, int j, char[][] grid, boolean[][] vis){
        int m = grid.length;
        int n = grid[0].length;
        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};
        vis[i][j] = true;
        for(int k = 0; k < 4; k++){
            int nr = i + dx[k];
            int nc = j + dy[k];
            if(nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] == '1' && !vis[nr][nc]){
                dfs(nr, nc, grid, vis);
            }
        }
    }
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] vis = new boolean[m][n];
        int ans = 0;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == '1' && !vis[i][j]){
                    ans++;
                    dfs(i,j,grid,vis);
                }
            }
        }

        return ans;
    }
}