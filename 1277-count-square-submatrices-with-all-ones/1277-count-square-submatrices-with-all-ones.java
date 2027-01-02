class Solution {
    public int countSquares(int[][] arr) {
        int m = arr.length;
        int n = arr[0].length;
        int [][] dp = new int [m][n];
        int ans = 0;
        for(int i = 0;i<m;i++){
            dp[i][0] = arr[i][0];
            ans+= arr[i][0];
        }
        for(int i = 1;i<n;i++){
            dp[0][i] = arr[0][i];
            ans += arr[0][i];
        }
        for(int i = 1;i<m;i++){
            for(int j = 1;j<n;j++){
                if(arr[i][j] != 0){
                dp[i][j] = arr[i][j] + Math.min(dp[i-1][j], Math.min(dp[i-1][j-1],dp[i][j-1]));}
                ans+= dp[i][j];
            }
        }
        return ans;
        
    }
}