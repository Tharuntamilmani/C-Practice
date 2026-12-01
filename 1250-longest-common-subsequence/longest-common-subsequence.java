class Solution {
    public int longestCommonSubsequence(String t1, String t2) {
        int m = t1.length();
        int n = t2.length();
        int[][] dp = new int[m+1][n+1];
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                dp[i][j]=lc(t1,t2,i,j,dp);
            }
        }
        return dp[m][n];
    }
    public int lc(String t1, String t2, int m, int n,int[][] dp){
        if(m==0 || n==0){
            return 0;
        }
        if(t1.charAt(m-1)==t2.charAt(n-1)){
            return 1+dp[m-1][n-1];
        }
        int m1=dp[m-1][n];
        int n1=dp[m][n-1];
        return Math.max(m1, n1);
    }
}