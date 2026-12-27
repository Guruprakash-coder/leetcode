class Solution {
    int n;
    int m;
    public int minDistance(String word1, String word2) {
        n=word1.length();
        m=word2.length();
        int[][] dp=new int[n+1][m+1];
        for(int i=0;i<=n;i++){
            dp[i][0]=i;
        }
        for(int i=0;i<=m;i++){
            dp[0][i]=i;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(word1.charAt(i-1)==word2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1];
                }else{
                    dp[i][j]=1+Math.min(Math.min(dp[i][j-1],dp[i-1][j]),dp[i-1][j-1]);
                }
            }
        }

        return dp[n][m];

    }
    // public int minDistance(String word1, String word2) {
    //     n=word1.length();
    //     m=word2.length();
    //     int[][] dp=new int[n+1][m+1];
    //     for(int[] d:dp){
    //         Arrays.fill(d,-1);
    //     }
    //     return f(dp,word1,word2,n,m);

    // }
    // private int f(int[][] dp,String s1,String s2,int i,int j){
    //     if(j==0) return i;
    //     if(i==0) return j;

    //     if(dp[i][j]!=-1) return dp[i][j];

    //     if(s1.charAt(i-1)==s2.charAt(j-1)){
    //         return dp[i][j]=f(dp,s1,s2,i-1,j-1);
    //     }
    //     return dp[i][j]=Math.min(Math.min(f(dp,s1,s2,i-1,j-1),f(dp,s1,s2,i-1,j)),f(dp,s1,s2,i,j-1))+1;
    // }
}