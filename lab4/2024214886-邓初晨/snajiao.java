public class snajiao {
    public String requireSanjiao(int a,int b,int c) {
        //边长必须大于0
           if (a <= 0 || b <= 0 || c <= 0) {
            return "不能构成三角形";
           }
        //三角条件：任意两边之和大于第三边
           if ((a + b <= c) || (a + c <= b) || (b + c <= a)) {
            return "不能构成三角形";
           }
        // 下面等边代码永远执行不到
           if (a == b && b == c) {
               return "等边三角形";
           }
            //【BUG位置！先判断等腰】等边同时满足等腰条件，直接返回等腰
            if (a == b || a == c || b == c) {
                return "等腰三角形";
            }
            //普通三角形
            return "不规则三角形";
        }
    }
