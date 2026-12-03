class Solution {
    public int findCircleNum(int[][] isc) {
        int n = isc.length;
        boolean [] vis = new boolean [n];
        int c = 0;
        for(int i = 0;i<n;i++){
            if(!vis[i]){
                dfs(i,isc,vis);
                c++;
            }
        }
        return c;
    }
    private void dfs(int node, int [][] isc, boolean [] vis){
        int s = isc.length;
        vis[node]= true;
        for(int i = 0;i<s;i++){
            if(isc[node][i] == 1 && !vis[i]){
                dfs(i,isc,vis);
            }
        }
    }
    private void bfs(int node, int [][] isc, boolean [] vis){
        int s = isc.length;
        vis[node]= true;
        Queue<Integer> q = new LinkedList<>();
        q.add(node);
        while(!q.isEmpty()){
            int n = q.poll();
            for(int i = 0;i< s;i++){
                if(isc[n][i] == 1 && !vis[i]) {
                q.add(i);
                vis[i] = true;}

            }
        }
    }
}