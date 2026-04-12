import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 反向引用
 */
public class RegExp09 {
    public static void main(String[] args) {

        String content = "hello987633333 jack5225 tom11 jack22 yyy12345 xxx h12345-555666888";
        //找到两个连续相同的数字
//        String regStr = "(\\d)\\1";
        //找到连续五个相同的数字
//        String regStr = "(\\d)\\1{4}";
        //要匹配形如 1221，5225 的数
//        String regStr = "(\\d)(\\d)\\2\\1";
        //形如12345-333999666
        String regStr = "\\d{5}-(\\d)\\1{2}(\\d)\\2{2}(\\d)\\3{2}";


        Pattern pattern = Pattern.compile(regStr);
        Matcher matcher = pattern.matcher(content);

        while (matcher.find()){
            System.out.println(matcher.group(0));
        }
    }
}
