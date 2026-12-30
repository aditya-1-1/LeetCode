class Solution {
    private int solve(int [] nums,int start, int n){
        int prev2 = 0;
        int prev = nums[start];
        for(int i = start+1;i<n;i++){
            int curr = Math.max((nums[i]+prev2), prev);
            prev2 = prev;
            prev = curr;
        }
        return prev;
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];
        if(n==2) return Math.max(nums[0],nums[1]);
        return Math.max(solve(nums,0,n-1),solve(nums,1,n));
    }
}