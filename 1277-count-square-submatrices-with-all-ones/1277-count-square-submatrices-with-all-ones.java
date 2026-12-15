class Solution {
    int n;
    int m;
    public int countSquares(int[][] matrix) {
        n=matrix.length;
        m=matrix[0].length;
        int ans=0;
        int[][] dp=new int[n][m];
        for(int i=0;i<n;i++){
            dp[i][0]=matrix[i][0];
            ans+=matrix[i][0];
        }
        for(int i=1;i<m;i++){
            dp[0][i]=matrix[0][i];
            ans+=matrix[0][i];
        }
        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                if(matrix[i][j]==0) continue;
                int left=dp[i][j-1];
                int diag=dp[i-1][j-1];
                int top=dp[i-1][j];
                dp[i][j]=1+Math.min(Math.min(left,diag),top);
                ans+=dp[i][j];
            }
        }
        return ans;
        
    }
    // public int countSquares(int[][] matrix) {
    //     n=matrix.length;
    //     m=matrix[0].length;
    //     int ans=0;
    //     int[][] dp=new int[n][m];
    //     for(int[] d:dp){
    //         Arrays.fill(d,-1);
    //     }
    //     for(int i=n-1;i>=0;i--){
    //         for(int j=m-1;j>=0;j--){
    //             ans+=f(matrix,dp,i,j);
    //         }
    //     }
    //     return ans;
        
    // }
    // private int f(int[][] matrix,int[][] dp,int i,int j){
    //     if(matrix[i][j]==0){
    //         return dp[i][j]=0;
    //     }
    //     if(i==n-1 || j==m-1){
    //         return 1;
    //     }
        
    //     if(dp[i][j]!=-1){
    //         return dp[i][j];
    //     }
        
    //     int right=f(matrix,dp,i,j+1);
    //     int down=f(matrix,dp,i+1,j);
    //     int diag=f(matrix,dp,i+1,j+1);
    //     return dp[i][j]=1+Math.min(Math.min(right,down),diag);
    // }
}