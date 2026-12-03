class Solution{
    public int maxProfit(int[] prices) {
        int mip=prices[0];
        int profit=0;
        for(int i=0;i<prices.length;i++){
            if(mip>prices[i]){
                mip=prices[i];
            }
            profit = Math.max(profit,(prices[i]-mip));
        }
        return profit;
    }
}