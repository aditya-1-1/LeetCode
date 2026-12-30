class Solution {
   
    public int minFallingPathSum(int[][] arr) {
        int m = arr.length;
        int n = arr[0].length;
        for(int i = 1;i<m;i++){
            for(int j = 0;j<n;j++){
                int x = Integer.MAX_VALUE;
                int y = arr[i-1][j];
                int z = Integer.MAX_VALUE;
                if(j>0) x = arr[i-1][j-1];
                if(j<n-1) z = arr[i-1][j+1];
                arr[i][j] += Math.min(y, Math.min(x,z));
            }

        }
        int min = Integer.MAX_VALUE;
        for(int i = 0;i<n;i++){
            min = Math.min(min,arr[m-1][i]);
        }
        return min;

    }
}