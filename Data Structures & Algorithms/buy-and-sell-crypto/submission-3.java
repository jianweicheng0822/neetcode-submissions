class Solution {
    /*
    maxProfit

    A single day to buy in and a different day to sell in the future

    min(buy in) + max(sell)


    Rule:
    Don't let the profile be negative 
    */
    public int maxProfit(int[] prices) {
        if(prices == null || prices.length ==0){
            return 0;
        }
        int min_b = Integer.MAX_VALUE;
        int profit = 0;
        for(int p : prices){
            min_b = Math.min(min_b, p);
            profit = Math.max(p - min_b, profit);
        }
        return profit;
    }
}
