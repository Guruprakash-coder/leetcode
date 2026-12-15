class Solution {
    int n;
    int m;
    public int countSquares(int[][] matrix) {
        n=matrix.length;
        m=matrix[0].length;
        int ans=0;
        int[][] dp=new int[n][m];
        for(int[] d:dp){
            Arrays.fill(d,-1);
        }
        for(int i=n-1;i>=0;i--){
            for(int j=m-1;j>=0;j--){
                ans+=f(matrix,dp,i,j);
            }
        }
        return ans;
        
    }
    private int f(int[][] matrix,int[][] dp,int i,int j){
        if(matrix[i][j]==0){
            return dp[i][j]=0;
        }
        if(i==n-1 || j==m-1){
            return 1;
        }
        
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        
        int right=f(matrix,dp,i,j+1);
        int down=f(matrix,dp,i+1,j);
        int diag=f(matrix,dp,i+1,j+1);
        return dp[i][j]=1+Math.min(Math.min(right,down),diag);
    }
}