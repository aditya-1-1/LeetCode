class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean [][] vis = new boolean [n][m];
        int c = 0;
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
               if(grid[i][j]== '1' && !vis[i][j]){
                dfs(i,j,vis,grid);
                c++;
               } 
            }

        }
        return c;
    }
        private void dfs(int i, int j, boolean [][] vis, char [][] grid){
        vis[i][j] = true;
        int n = grid.length;
        int m = grid[0].length;
        if( i-1 >= 0 && !vis[i-1][j] && grid[i-1][j] == '1')
            dfs(i-1,j,vis,grid);
        if( i+1 < n && !vis[i+1][j] && grid[i+1][j] == '1')
            dfs(i+1,j,vis,grid);
        if( j-1 >= 0 && !vis[i][j-1] && grid[i][j-1] == '1')
        dfs(i,j-1,vis,grid);
        if( j+1 < m && !vis[i][j+1] && grid[i][j+1] == '1')
        dfs(i,j+1,vis,grid);
    }
    private void bfs(int i, int j, boolean [][] vis, char [][] grid){
        Queue<int []> q = new LinkedList<>();
        q.add(new int []{i,j});
        vis[i][j] = true;
        while(!q.isEmpty()){
            int [] ele = q.poll();
            int r = ele[0];
            int c = ele[1];
            if(r+1 < grid.length && grid[r+1][c] == '1' && !vis[r+1][c]){
                vis[r+1][c] = true;
                q.add(new int[]{r+1,c});
            }
             if (r - 1 >= 0 && grid[r - 1][c] == '1' && !vis[r - 1][c]) {
            vis[r - 1][c] = true;
            q.add(new int[]{r - 1, c});
        }
            if (c + 1 < grid[0].length && grid[r][c + 1] == '1' && !vis[r][c + 1]) {
                vis[r][c + 1] = true;
                q.add(new int[]{r, c + 1});
            }
            if (c - 1 >= 0 && grid[r][c - 1] == '1' && !vis[r][c - 1]) {
                vis[r][c - 1] = true;
                q.add(new int[]{r, c - 1});
            }
        }
    }
}