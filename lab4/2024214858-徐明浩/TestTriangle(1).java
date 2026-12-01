import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;

/**
 * Triangle类单元测试
 */
public class TestTriangle {
    private Triangle triangle;

    // @Before：每个@Test测试方法执行前，初始化对象
    @Before
    public void setUp() {
        triangle = new Triangle();
    }

    // 测试等边三角形
    @Test
    public void testEquilateralTriangle() {
        assertEquals("等边三角形测试失败", "等边三角形", triangle.judgeTriangle(5, 5, 5));
    }

    // 测试等腰三角形
    @Test
    public void testIsoscelesTriangle() {
        assertEquals("等腰三角形测试失败", "等腰三角形", triangle.judgeTriangle(5, 5, 8));
    }

    // 测试不规则普通三角形
    @Test
    public void testScaleneTriangle() {
        assertEquals("不规则三角形测试失败", "不规则三角形", triangle.judgeTriangle(3, 4, 6));
    }

    // 测试边长含有0，无法构成三角形
    @Test
    public void testSideZero() {
        assertEquals("零边长测试失败", "不能构成三角形", triangle.judgeTriangle(0, 4, 5));
    }

    // 测试边长为负数
    @Test
    public void testSideNegative() {
        assertEquals("负边长测试失败", "不能构成三角形", triangle.judgeTriangle(-3, 4, 5));
    }

    // 两边之和等于第三边，不满足三角条件
    @Test
    public void testNotTriangle1() {
        assertEquals("三边约束测试失败", "不能构成三角形", triangle.judgeTriangle(2, 3, 5));
    }

    // 两边之和小于第三边
    @Test
    public void testNotTriangle2() {
        assertEquals("三边约束测试失败", "不能构成三角形", triangle.judgeTriangle(2, 2, 5));
    }
}
