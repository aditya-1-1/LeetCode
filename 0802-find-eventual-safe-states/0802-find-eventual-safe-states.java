class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        List<List<Integer>> adj = new ArrayList<>();
        int [] out = new int [n];
        for(int i = 0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0;i<n;i++){
            out[i] = graph[i].length;
            for(int j : graph[i]){
                adj.get(j).add(i);
            }
        }
        List<Integer> ans = new ArrayList<>();
        boolean [] inans = new boolean[n];
        Queue<Integer> q = new ArrayDeque<>();
        for(int i = 0;i<n;i++){
            if(out[i] == 0) q.add(i);
        }
        while(!q.isEmpty()){
            int node = q.poll();
            for(int i : adj.get(node)){
                out[i]--;
                if(out[i]==0) q.add(i);
            }
            inans[node] = true;
        }
        for(int i = 0;i<n;i++){
            if(inans[i] == true) ans.add(i);
        }
        return ans;
    }
}