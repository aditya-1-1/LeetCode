class Solution {
    public boolean canFinish(int n, int[][] edges) {
     ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
     for(int i = 0;i<n;i++){
        adj.add(new ArrayList<>());
     }
     int [] ind = new int [n];
     for(int[] edge : edges){
        int u = edge[0];
        int v = edge[1];
        adj.get(u).add(v);
        ind[v]++;
     }  
     Queue<Integer> q = new LinkedList<>();
     for(int i = 0;i<n;i++){
        if(ind[i] == 0) q.add(i);
     } 
     if(q.isEmpty()) return false;
     int c = 0;
     while(!q.isEmpty()){
        int node = q.poll();
        c++;
        for(int i : adj.get(node))
        {
            ind[i]--;
            if(ind[i] == 0) q.add(i);
        }
     }
     return c == n;

    }
}