class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }   
        for(int [] i : edges){
            int u = i[0];
            int v = i[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean [] vis = new boolean [n];

        return path(source, destination, vis, adj );
    }
    static boolean path(int s, int d, boolean [] vis, ArrayList<ArrayList<Integer>> adj){
        if(s == d) return true;
        vis[s] = true;
        for(int ne : adj.get(s)){
            if(!vis[ne]){
                if(path(ne, d, vis, adj )) return true;
            }
        }
        return false;
    }
}