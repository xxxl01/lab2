/**
 * 三角形判断类
 */
public class Triangle {
    /**
     * 根据三边边长判断三角形类型
     * @param a 边长1
     * @param b 边长2
     * @param c 边长3
     * @return 返回三角形类型字符串
     */
    public String judgeTriangle(int a, int b, int c) {
        // 边长不能小于等于0
        if (a <= 0 || b <= 0 || c <= 0) {
            return "不能构成三角形";
        }
        // 三角形三边规则：任意两边之和大于第三边
        if ((a + b <= c) || (a + c <= b) || (b + c <= a)) {
            return "不能构成三角形";
        }

        // 等边三角形：三边全部相等
        if (a == b && b == c) {
            return "等边三角形";
        }
        // 等腰三角形：任意两边相等
        else if (a == b || a == c || b == c) {
            return "等腰三角形";
        }
        // 普通不规则三角形
        else {
            return "不规则三角形";
        }
    }
}
