import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class CalculatorTest {
    Calculator cal = new Calculator();
    //加法测试
    @Test
    public void testAdd(){
        assertEquals("加法问题",5, cal.add(2,3));
        assertEquals("加法问题",0, cal.add(-2,2));
    }
    //减法测试
    @Test
    public void testSub(){
        assertEquals("减法问题",-1, cal.sub(2,3));
        assertEquals("减法问题",5, cal.sub(10,5));
    }
    //乘法测试
    @Test
    public void testMul(){
        assertEquals("乘法问题",6, cal.mul(2,3));
        assertEquals("乘法问题",0, cal.mul(0,99));
    }
    //除法正常情况
    @Test
    public void testDivNormal(){
        assertEquals("除法问题",2, cal.divide(6,3));
    }
    //除法除0异常测试
    @Test(expected = ArithmeticException.class)
    public void testDivZero(){
        cal.divide(5,0);
    }
}
