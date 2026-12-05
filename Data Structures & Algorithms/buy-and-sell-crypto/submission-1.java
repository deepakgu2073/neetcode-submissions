class Solution {
    public int maxProfit(int[] prices) {
        int suffix[] = new int[prices.length];
        int max = prices[prices.length-1];
        for(int i = prices.length-1; i>=0; i--){
            suffix[i] = max;
            max = Math.max(prices[i],max);
        }
        int profitMax = 0;
        for(int i = 0; i<prices.length-1;i++){
            if(suffix[i] - prices[i] > profitMax)               {          profitMax = suffix[i] - prices[i];
            }
        }
        return profitMax;
        
    }
}
