class Solution {
    public int maxProfit(int[] prices) {
        int max=0;
        int buy=prices[0];
        for(int i: prices){
           if(i<buy){
            buy=i;
           }
           int profit= i-buy;
           if(profit>max){
            max = profit;
           } }
 return max;
        }
}