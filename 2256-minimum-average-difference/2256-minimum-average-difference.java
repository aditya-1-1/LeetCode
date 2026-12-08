class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if(n== 0) return 0;
        if(n== 1) return 0;
        long total = 0;
        long [] pre = new long [n];
        int ind =0;
        for(int i : nums){
            total += i;
            pre[ind++] +=total; 
        }
        ind = 0;
        int ans = Integer.MAX_VALUE;
        for(int i = 0;i<n;i++){
            long left = pre[i] / (i + 1);
            long right = 0;
            if (i != n - 1) {
                right = (total - pre[i]) / (n - i - 1);
            }
            int diff = (int) Math.abs(left - right);

            if (diff < ans) {
                ans = diff;
                ind = i;
            }
        }
        return ind;

    }
}