public class BuySellStock {
    public int maxProfit(int[] prices) {

        int buyPrice = prices[0];
        int profit = 0;

        for (int i = 0; i < prices.length; i++) {

            // if current price is less then update the buy_price
            if (prices[i] < buyPrice) {

                buyPrice = prices[i];

            } else {

            // else check if we can get better profit

                int currentProfit = prices[i] - buyPrice;
                profit = Math.max(currentProfit, profit);
            }

        }

        return profit;
    }
}