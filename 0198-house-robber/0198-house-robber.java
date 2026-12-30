class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int i = 0;
        int j = nums[0];
        for(int m = 2;m<=n;m++){
            int k = Math.max((i+nums[m-1]), j);
            i = j;
            j = k;
        }
        return j;
    }
}