package practice.java.arrays;

/**
 * 题目：005 最大子数组和
 * 题目描述：
 *   找出和最大的连续子数组并返回其和。
 */

public class MaximumSubarray {
    // TODO: implement

    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int result = maxSubArray(nums);
        System.out.println("Maximum subarray sum: " + result);
    }

    private static int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int currentSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
}



