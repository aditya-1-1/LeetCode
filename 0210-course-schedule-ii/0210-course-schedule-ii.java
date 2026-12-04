class Solution {
    public int[] findOrder(int n, int[][] p) {
        int [] ind = new int [n];
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        for(int [] i : p){
            ind[i[0]]++;
            adj.get(i[1]).add(i[0]);
        }

        Queue<Integer> q = new LinkedList<>();
        int [] ans = new int [n];
        Arrays.fill(ans,-1);
        for(int i = 0;i<n;i++){
            if(ind[i] == 0) q.add(i);
        }
        int c = 0;
        if(q.isEmpty()) return new int []{};
        while(!q.isEmpty()){
            int node = q.poll();
            for(int i : adj.get(node)){
                ind[i]--;
                if(ind[i]==0) q.add(i);
            }
            ans[c++]= node;
        }
        for(int i = 0;i<n;i++){
            if(ans[i] == -1) return new int[] {};
        }
        return ans;
    }
}