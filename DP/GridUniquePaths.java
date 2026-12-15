class Solution {
    public int uniquePaths(int m, int n) {
      int[][] dp=new int[m+1][n+1];
      return fun(dp,m,n);


    }
    public int fun(int[][] dp,int r,int c){
        if(r==1 || c==1) return 1;
        if(dp[r][c]!=0) return dp[r][c];
        dp[r][c]=fun(dp,r-1,c)+fun(dp,r,c-1);
        return dp[r][c];
    }
}