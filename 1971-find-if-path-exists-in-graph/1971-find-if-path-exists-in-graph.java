class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(source == destination) return true;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int [] edge : edges){
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        Queue<Integer> q = new LinkedList<>();
        q.add(source);
        boolean [] vis = new boolean [n];
        while(!q.isEmpty()){
            int node = q.poll();
            vis[node] = true;
            for(int i : adj.get(node)){
                if(i == destination) return true;
                if(!vis[i]){
                    q.add(i);
                    vis[i] = true;
                }
            }
        }
        return false;
    }
}