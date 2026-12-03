class Solution {
    static boolean ans;
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        ans = true;
        int [] vis = new int [n];
        Arrays.fill(vis,-1);
        for(int i = 0; i< n;i++){
            if(ans == false) return false;
            if( vis[i] == -1){
                bfs(i,graph,vis);
                
            }
        }
        return ans;
    }
    public void bfs(int i , int [][] adj, int [] vis){
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        vis[i] = 0;
        while(!q.isEmpty()){
            int  node = q.poll();
            int color = vis[node];
            for(int f : adj[node]){
                if(vis[f] == color) {ans = false; return;}
                if(vis[f] == -1) {
                    q.add(f);
                    vis[f] = 1-color;
                }
            }
        }
    }
}