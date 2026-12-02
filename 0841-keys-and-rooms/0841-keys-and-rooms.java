class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {

        int n = rooms.size();

        boolean [] vis = new boolean [n];
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        while(!q.isEmpty()){
            int node = q.poll();
            vis[node] = true;
            for(int i : rooms.get(node)){
                if(!vis[i]){
                    q.add(i);
                }
            }
        }
        for(int i = 0;i<n;i++){
            if(!vis[i]) return false;
        }
        return true;

    }
}