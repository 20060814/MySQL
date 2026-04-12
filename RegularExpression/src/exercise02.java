/**
 * 验证是不是整数或小数
 */
public class exercise02 {
    public static void main(String[] args) {
        String content = "+37.0";
        String regStr = "^[+-]?([1-9]\\d*|0)(\\.\\d+)?$";

        if (content.matches(regStr)){
            System.out.println("匹配成功 " + content + " 是整数或小数");
        }else {
            System.out.println("匹配失败");
        }
    }
}
