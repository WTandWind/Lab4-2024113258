import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

/**
 * 测试用例设计总体原则：
 * 本测试类针对颜色分类问题（sortColors）采用【等价类划分】与【边界值分析】相结合的方法设计测试用例。
 *
 * 等价类划分依据数组中颜色（0/1/2）的构成情况，将输入划分为以下等价类：
 *   - E1：全部为同一颜色（全0 / 全1 / 全2）
 *   - E2：仅包含两种颜色（0+1 / 1+2 / 0+2）
 *   - E3：包含全部三种颜色（0+1+2，含乱序、示例输入）
 *   - E4：特殊情形（空数组、单元素）
 *
 * 边界值分析：
 *   - 数组长度边界：长度为 0（空数组）、长度为 1（单元素）
 *   - 颜色取值边界：每个等价类中分别只取该颜色，以及混合时的最左/最右位置
 *
 * 预期结果验证：调用 sortColors 后，原数组应被原地修改为非递减（0..0 1..1 2..2）排列。
 * 学号：2024113258   题号：13
 */
public class L2024113258_13_Test {

    /**
     * 测试目的：验证方法对输入数组的原地修改行为，保证返回后原数组已被排序。
     * 测试用例：直接调用后比对原数组内容，而非返回值（方法返回 void）。
     */
    private static void assertSorted(int[] input, int[] expected) {
        Solution solution = new Solution();
        solution.sortColors(input);
        assertArrayEquals(expected, input,
                "输入 " + Arrays.toString(input) + " 排序后应为 " + Arrays.toString(expected));
    }

    // ===== 等价类 E1：全部为同一颜色 =====

    /**
     * 测试目的：全为红色(0)时，排序后应保持不变。
     * 测试用例：[0,0,0] -> [0,0,0]
     */
    @Test
    public void testAllZeros() {
        assertSorted(new int[]{0, 0, 0}, new int[]{0, 0, 0});
    }

    /**
     * 测试目的：全为白色(1)时，排序后应保持不变。
     * 测试用例：[1,1,1] -> [1,1,1]
     */
    @Test
    public void testAllOnes() {
        assertSorted(new int[]{1, 1, 1}, new int[]{1, 1, 1});
    }

    /**
     * 测试目的：全为蓝色(2)时，排序后应保持不变。
     * 测试用例：[2,2,2] -> [2,2,2]
     */
    @Test
    public void testAllTwos() {
        assertSorted(new int[]{2, 2, 2}, new int[]{2, 2, 2});
    }

    // ===== 等价类 E2：仅包含两种颜色 =====

    /**
     * 测试目的：仅含 0 和 1 时，应将所有 0 排在前面、1 排在后面。
     * 测试用例：[1,0,1,0] -> [0,0,1,1]
     */
    @Test
    public void testZerosAndOnes() {
        assertSorted(new int[]{1, 0, 1, 0}, new int[]{0, 0, 1, 1});
    }

    /**
     * 测试目的：仅含 1 和 2 时，应将所有 1 排在前面、2 排在后面。
     * 测试用例：[2,1,2,1] -> [1,1,2,2]
     */
    @Test
    public void testOnesAndTwos() {
        assertSorted(new int[]{2, 1, 2, 1}, new int[]{1, 1, 2, 2});
    }

    /**
     * 测试目的：仅含 0 和 2 时，应将所有 0 排在前面、2 排在后面。
     * 测试用例：[2,0,0,2] -> [0,0,2,2]
     */
    @Test
    public void testZerosAndTwos() {
        assertSorted(new int[]{2, 0, 0, 2}, new int[]{0, 0, 2, 2});
    }

    // ===== 等价类 E3：包含全部三种颜色 =====

    /**
     * 测试目的：验证题目示例 1 的正确性。
     * 测试用例：[2,0,2,1,1,0] -> [0,0,1,1,2,2]
     */
    @Test
    public void testExample1() {
        assertSorted(new int[]{2, 0, 2, 1, 1, 0}, new int[]{0, 0, 1, 1, 2, 2});
    }

    /**
     * 测试目的：验证题目示例 2 的正确性。
     * 测试用例：[2,0,1] -> [0,1,2]
     */
    @Test
    public void testExample2() {
        assertSorted(new int[]{2, 0, 1}, new int[]{0, 1, 2});
    }

    /**
     * 测试目的：三种颜色交替乱序排列，验证排序正确性。
     * 测试用例：[1,2,0,1,2,0] -> [0,0,1,1,2,2]
     */
    @Test
    public void testThreeColorsShuffled() {
        assertSorted(new int[]{1, 2, 0, 1, 2, 0}, new int[]{0, 0, 1, 1, 2, 2});
    }

    /**
     * 测试目的：完全逆序输入（2,1,0 顺序），验证边界情形下的排序正确性。
     * 测试用例：[2,1,0] -> [0,1,2]
     */
    @Test
    public void testReverseOrder() {
        assertSorted(new int[]{2, 1, 0}, new int[]{0, 1, 2});
    }

    /**
     * 测试目的：输入已经是正确顺序时，应保持不变。
     * 测试用例：[0,1,2,0,1,2] -> [0,0,1,1,2,2]
     */
    @Test
    public void testAlreadyOrdered() {
        assertSorted(new int[]{0, 1, 2, 0, 1, 2}, new int[]{0, 0, 1, 1, 2, 2});
    }

    // ===== 等价类 E4：特殊情形（边界值） =====

    /**
     * 测试目的：空数组输入，不应抛出异常且保持为空。
     * 测试用例：[] -> []
     */
    @Test
    public void testEmptyArray() {
        assertSorted(new int[]{}, new int[]{});
    }

    /**
     * 测试目的：单元素 0，长度边界值。
     * 测试用例：[0] -> [0]
     */
    @Test
    public void testSingleZero() {
        assertSorted(new int[]{0}, new int[]{0});
    }

    /**
     * 测试目的：单元素 1，长度边界值。
     * 测试用例：[1] -> [1]
     */
    @Test
    public void testSingleOne() {
        assertSorted(new int[]{1}, new int[]{1});
    }

    /**
     * 测试目的：单元素 2，长度边界值。
     * 测试用例：[2] -> [2]
     */
    @Test
    public void testSingleTwo() {
        assertSorted(new int[]{2}, new int[]{2});
    }

    /**
     * 测试目的：两元素 [2,0] 这种最小规模的逆序，验证两元素交换逻辑。
     * 测试用例：[2,0] -> [0,2]
     */
    @Test
    public void testTwoElementsReverse() {
        assertSorted(new int[]{2, 0}, new int[]{0, 2});
    }

    /**
     * 测试目的：较大规模的随机乱序数据，验证算法在一般输入下的正确性与稳定性。
     * 测试用例：[2,1,0,0,1,2,2,1,0] -> [0,0,0,1,1,1,2,2,2]
     */
    @Test
    public void testLargeRandomInput() {
        assertSorted(new int[]{2, 1, 0, 0, 1, 2, 2, 1, 0}, new int[]{0, 0, 0, 1, 1, 1, 2, 2, 2});
    }
}
