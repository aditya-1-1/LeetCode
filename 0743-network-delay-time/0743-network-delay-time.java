class Solution {
    private ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                       int src) {
                                           
        int n =adj.size();
        PriorityQueue<int []> pq = new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        int [] dis = new int [n];
        Arrays.fill(dis, Integer.MAX_VALUE);
        dis[src] = 0;
        pq.add(new int [] {src,0});
        
        while(!pq.isEmpty()){
            int [] curr = pq.poll();
            int node = curr[0];
            int distance = curr[1];
            if(distance>dis[node]) continue;
            for(ArrayList<Integer> edge : adj.get(node)){
                int v = edge.get(0);
                int weight = edge.get(1)+ dis[node];
                if(weight<dis[v]){
                    dis[v] = weight;
                    pq.add(new int []{v,dis[v]});
                }
            }
        }
        
        ArrayList<Integer> result = new ArrayList<>(n);
                for (int distance : dis) {
                    result.add(distance);
                }
                return result;
    }
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();
        for(int i = 0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        for(int [] edge : times){
            int u = edge[0];
            int v = edge[1];
            int c = edge[2];
            adj.get(u).add(new ArrayList<>(List.of(v, c)));
        }
        ArrayList<Integer> res = dijkstra(adj,k);
        int maxTime = 0;
        for (int i = 1; i <= n; i++) {
            if (res.get(i) == Integer.MAX_VALUE) {
                return -1;
            }
            maxTime = Math.max(res.get(i), maxTime);
        }

        return maxTime;


    }
}