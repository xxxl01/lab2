import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class SanjiaoTest {
    snajiao s=new snajiao();

    @Test
    //不能构成三角形
    public void test1(){
        assertEquals("不能构成三角形",s.requireSanjiao(-1,2,2));
        assertEquals("不能构成三角形",s.requireSanjiao(1,2,3));
    }
    //为等边三角形
    @Test
    public void test2(){
        assertEquals("等边三角形",s.requireSanjiao(3,3,3));

    }
    //为等腰三角形
    @Test
    public void test3(){
        assertEquals("等腰三角形",s.requireSanjiao(3,3,4));
    }

    //为不规则三角形
    @Test
    public void test4(){
        assertEquals("不规则三角形",s.requireSanjiao(3,4,5));
    }
}
