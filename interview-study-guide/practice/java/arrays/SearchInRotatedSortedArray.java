package practice.java.arrays;

/**
 * 题目：008 搜索旋转排序数组
 * 题目描述：
 *   在旋转排序数组中查找目标值并返回下标；不存在则返回 -1。
 */

public class SearchInRotatedSortedArray {

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int result = findTargetLocation(target, nums);
        System.out.println("Indices: " + result);
    }

    private static int findTargetLocation(int target, int[] nums) {
        int location = 0;

        for (int i = 0; i < nums.length; i++) {
            if (target == nums[i]) {
                location = i;
                break;
            }
            location = -1;
        }

        return location;
    }
}



