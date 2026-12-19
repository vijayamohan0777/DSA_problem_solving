class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit=0;
          int buy=prices[0];
        for(int x:prices){
            if(x <=buy){
              buy=x;
            }else{
                maxprofit=Math.max(maxprofit,x-buy);
            }
        }
        return maxprofit;
    }
}