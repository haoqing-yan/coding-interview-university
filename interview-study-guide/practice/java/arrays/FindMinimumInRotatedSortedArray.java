package practice.java.arrays;

/**
 * 题目：007 寻找旋转排序数组中的最小值
 * 题目描述：
 *   返回旋转排序数组中的最小元素。
 */

public class FindMinimumInRotatedSortedArray {

    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int result = findMin(nums);
        System.out.println("Minimum element: " + result);
    }

    private static int findMin(int[] nums) {
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < result) {
                result = nums[i];
            }
        }

        return result;
    }

}



