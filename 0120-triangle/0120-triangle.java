class Solution {
    public int minimumTotal(List<List<Integer>> t) {
        int m = t.size();
        for(int i = m-2;i>=0;i--){
            for(int j = 0;j<=i;j++){
                int val = t.get(i).get(j);
                val += Math.min(t.get(i+1).get(j),t.get(i+1).get(j+1)); 
                t.get(i).set(j,val);
            }
        }
        return t.get(0).get(0);
    }
}