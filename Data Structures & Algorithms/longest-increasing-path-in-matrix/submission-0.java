class Solution {
    public int dfs(int[][]matrix,int i,int j,int[][]dp){
        if(dp[i][j]!=0)return dp[i][j];
        int max=1;
        int[]dr={-1,1,0,0};
        int[]dc={0,0,-1,1};
        for(int k=0;k<4;k++){
            int nr=i+dr[k];
            int nc=j+dc[k];
            if(nr>=0&&nc>=0 && nr<matrix.length&&nc<matrix[0].length &&matrix[nr][nc]>matrix[i][j])
            {
                max=Math.max(max,1+dfs(matrix,nr,nc,dp));
            }
        }
        dp[i][j]=max;
        return max;
    }
    public int longestIncreasingPath(int[][] matrix) {
        int max=0;
        int n=matrix.length;
        int m=matrix[0].length;
        int[][]dp=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                max=Math.max(max,dfs(matrix,i,j,dp));
            }

        }
        return max;
    }
}
