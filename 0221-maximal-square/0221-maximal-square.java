class Solution {
    public int maximalSquare(char[][] arr) {
        int m = arr.length;
        int n = arr[0].length;
        int max = 0;
        for(int i = 0;i<m;i++){
            for(int  j = 0;j<n;j++){
                if(arr[i][j] == '0') continue;
                if(i > 0 && j > 0){
                int x = arr[i-1][j-1]-'0';
                int y = arr[i-1][j]-'0';
                int z = arr[i][j-1]-'0';
                int val = 1 + Math.min(x, Math.min(y,z));

                arr[i][j] = (char)(val + '0');
            }
                max = Math.max(max,arr[i][j]-'0');
            }
        }
        return max*max;
    }
}