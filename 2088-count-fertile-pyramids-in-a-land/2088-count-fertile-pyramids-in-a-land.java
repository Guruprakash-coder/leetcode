class Solution {
    int n;
    int m;
    public int countPyramids(int[][] grid) {
        n=grid.length;
        m=grid[0].length;
        int[][] dp=new int[n][m];
        
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==0){
                    dp[i][j]=-1;
                }else if(i==0 || j==0 || j==m-1){
                    dp[i][j]=0;
                }else{
                    dp[i][j]=Math.min(Math.min(dp[i-1][j-1],dp[i-1][j+1]),dp[i-1][j])+1;
                    ans+=dp[i][j];
                }
            }
        }
        //dp=new int[n][m];
        for(int i=n-1;i>=0;i--){
            for(int j=0;j<m;j++){
                if(grid[i][j]==0){
                    dp[i][j]=-1;
                }else if(i==n-1 || j==0 || j==m-1){
                    dp[i][j]=0;
                }else{
                    dp[i][j]=Math.min(Math.min(dp[i+1][j-1],dp[i+1][j+1]),dp[i+1][j])+1;
                    ans+=dp[i][j];
                }
            }
        }
        
        return ans;
    }
    // public int countPyramids(int[][] grid) {
    //     n=grid.length;
    //     m=grid[0].length;
    //     int[][] dp1=new int[n][m];
    //     int[][] dp2=new int[n][m];
    //     int ans=0;
    //     for(int[] d:dp1){
    //         Arrays.fill(d,-1);
    //     }
    //     for(int[] d:dp2){
    //         Arrays.fill(d,-1);
    //     }
    //     for(int r=0;r<n;r++){
    //         for(int c=0;c<m;c++){
    //             if(f1(grid,dp1,r,c)>1) ans+=f1(grid,dp1,r,c)-1;
    //             if(f2(grid,dp2,r,c)>1) ans+=f2(grid,dp2,r,c)-1;
    //         }
    //     }
        
    //     return ans;
    // }
    // private int f1(int[][] grid,int[][] dp,int r, int c){
    //     if(r==n || c<0 || c==m || grid[r][c]==0) return 0;
    //     if(dp[r][c]!=-1){
    //         return dp[r][c];
    //     }
    //     return dp[r][c]=Math.min(f1(grid,dp,r+1,c),Math.min(f1(grid,dp,r+1,c+1),f1(grid,dp,r+1,c-1)))+1;
    // }

    // private int f2(int[][] grid,int[][] dp,int r, int c){
    //     if(r<0 || c<0 || c==m || grid[r][c]==0) return 0;
    //     if(dp[r][c]!=-1){
    //         return dp[r][c];
    //     }
    //     return dp[r][c]=Math.min(f2(grid,dp,r-1,c),Math.min(f2(grid,dp,r-1,c+1),f2(grid,dp,r-1,c-1)))+1;
    // }

}