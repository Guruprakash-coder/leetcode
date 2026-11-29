class Solution {
    public int minInsertions(String s) {
        int n=s.length();
        int[][] dp=new int[n][n];
        for(int[] d:dp){
            Arrays.fill(d,-1);
        }
        int num=f(s,dp,0,s.length()-1);
        
        return n-num;
    }
    private int f(String s,int[][] dp,int i, int j){
        if(i>j){
            return 0;
        }
        if(i==j){
            return 1;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s.charAt(i)==s.charAt(j)){
            return dp[i][j]=2+f(s,dp,i+1,j-1);
        }
        return dp[i][j]=Math.max(f(s,dp,i+1,j),f(s,dp,i,j-1));
    }
}