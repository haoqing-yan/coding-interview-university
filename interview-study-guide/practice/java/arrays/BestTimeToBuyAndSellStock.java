package practice.java.arrays;

/**
 * 题目：002 买卖股票的最佳时机
 * 题目描述：
 *   给定每日股价，返回一次买卖可获得的最大利润。
 */

public class BestTimeToBuyAndSellStock {
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        int result = maxProfit(prices);
        System.out.println("Maximum profit: " + result);
    }

    private static int maxProfit(int[] nums) {
        if (nums == null || nums.length < 2) {
            return 0;
        }

        int minPrice = nums[0];
        int maxProfit = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < minPrice) {
                minPrice = nums[i];
            } else {
                maxProfit = Math.max(maxProfit, nums[i] - minPrice);
            }
        }

        return maxProfit;
    }
}


