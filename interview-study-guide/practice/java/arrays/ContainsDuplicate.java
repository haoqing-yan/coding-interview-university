package practice.java.arrays;

/**
 * 题目：003 存在重复元素
 * 题目描述：
 *   判断数组中是否存在重复元素。
 */

public class ContainsDuplicate {
    // TODO: implement
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1};
        boolean result = containsDuplicate(nums);
        System.out.println("Contains duplicate: " + result);
    }

    public static boolean containsDuplicate(int[] nums) {
        java.util.Set<Integer> set = new java.util.HashSet<>();
        for (int num : nums) {
            if (set.contains(num)) {
                return true;
            }
            set.add(num);
        }
        return false;
    }

}



