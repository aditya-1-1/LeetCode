class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {

        int n = rooms.size();

        boolean [] vis = new boolean [n];
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        vis[0] = true;
        int visc = 1;
        while(!q.isEmpty()){
            int node = q.poll();
            
            for(int i : rooms.get(node)){
                if(!vis[i]){
                    vis[i] = true;
                    q.add(i);
                    visc++;
                }
            }
        }
        for(int i = 0;i<n;i++){
            if(!vis[i]) return false;
        }
        return visc == n;

    }
}