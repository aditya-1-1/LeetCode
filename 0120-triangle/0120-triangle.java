class Solution {
    public int minimumTotal(List<List<Integer>> t) {
        int m = t.size();
        if(m == 1) return t.get(0).get(0);
        int n =1;
        for(int i = 1;i<m;i++){
            n++;
            for(int j = 0;j<n;j++){
                int val = t.get(i).get(j);
                if(j == 0) t.get(i).set(j,val + t.get(i-1).get(j));
                else if(j== n-1) t.get(i).set(j,val+t.get(i-1).get(j-1));
                else{
                    t.get(i).set(j,val +Math.min(t.get(i-1).get(j),t.get(i-1).get(j-1)))  ;
                }
            }
            
        }
        int min = Integer.MAX_VALUE;
            for(int i = 0;i<n;i++){
                min = Math.min(min,t.get(m-1).get(i));
            }
            return min;
    }
}