class Solution {
    public int minDistance(String t1, String t2) {
        int m=t1.length();
        int n=t2.length();
        int[][] dp = new int[m+1][n+1];
        for(int i=1;i<=m;i++){
            Arrays.fill(dp[i],-1);
        }
        return m+n-2*lc(t1,t2,m,n,dp);
    }
    public int lc(String t1, String t2, int m, int n,int[][] dp){
        if(m==0 || n==0){
            return 0;
        }
        if(dp[m][n]!=-1){
            return dp[m][n];
        }

        if(t1.charAt(m-1)==t2.charAt(n-1)){
            return dp[m][n]=1+lc(t1,t2,m-1,n-1,dp);
        }
        int m1=lc(t1,t2,m-1,n,dp);
        int n1=lc(t1,t2,m,n-1,dp);
        return dp[m][n]=Math.max(m1, n1);
    }
}