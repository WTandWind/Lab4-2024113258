/*
 * @Description:
 * 颜色分类（Lab2 题号 13，已 Debug）
 * 给定一个包含红色、白色和蓝色、共 n 个元素的数组 nums ，原地对它们进行排序，使得相同颜色的元素相邻，并按照红色、白色、蓝色顺序排列。
 * 我们使用整数 0、 1 和 2 分别表示红色、白色和蓝色。
 * 必须在不使用库内置的 sort 函数的情况下解决这个问题。
 *
 * 示例 1：
 * 输入：nums = [2,0,2,1,1,0]
 * 输出：[0,0,1,1,2,2]
 *
 * 示例 2：
 * 输入：nums = [2,0,1]
 * 输出：[0,1,2]
 *
 * 修复说明（共修复 4 处 bug）：
 * 1. nums.length() -> nums.length：数组的长度是属性而非方法，不能加括号。
 * 2. int ptr = 0 末尾缺少分号 -> int ptr = 0;
 * 3. nums(i) -> nums[i]：数组元素访问应使用方括号，不能用圆括号。
 * 4. for {int i = ptr; ...} -> for (int i = ptr; ...)：for 循环的条件部分应用圆括号包裹，而非花括号。
 *
 * 学号：2024113258   题号：13
 */
public class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        int ptr = 0;
        for (int i = 0; i < n; ++i) {
            if (nums[i] == 0) {
                int temp = nums[i];
                nums[i] = nums[ptr];
                nums[ptr] = temp;
                ++ptr;
            }
        }
        for (int i = ptr; i < n; ++i) {
            if (nums[i] == 1) {
                int temp = nums[i];
                nums[i] = nums[ptr];
                nums[ptr] = temp;
                ++ptr;
            }
        }
    }
}
