import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 正则表达式应用实例
 */
public class RegExp07 {
    public static void main(String[] args) {
        String content = "13186038709";
        //汉字
//        String regStr = "^[\u0391-\uffe5]+$";
        //1-9 开头的一个六位数
//        String regStr = "^[1-9]\\d{5}$";
        //1-9 开头的五位到十位的字符串
//        String regStr = "^[1-9]\\d{4,9}";
        //必须以13，14，15，18 开头的11位数
        String regStr = "^1[3|4|5|8]\\d{9}$";



        Pattern pattern = Pattern.compile(regStr);
        Matcher matcher = pattern.matcher(content);

        while (matcher.find()){
            System.out.println("找到:" + matcher.group(0));
        }
    }
}
