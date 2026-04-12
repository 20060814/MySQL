import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 定位符
 */
public class RegExp04 {
    public static void main(String[] args) {

//        String content = "123-abc";
        String content = "xingzeying nbxing nnxingh xing";
//        String regStr = "^[0-9]+[a-z]*";//以至少一个数字开头，后接任意小写字母的字符串
//        String regStr = "^[0-9]+[a-z]+$";//以至少一个数字开头，后接至少一个小写字母结尾的字符串
//        String regStr = "^[0-9]+-[a-z]*";//以至少一个数字开头，接-，后接至少一个小写字母结尾的字符串
//        String regStr = "xing\\b";//匹配边界的xing
//        String regStr = "xing\\B";//匹配非边界的xing
        String regStr = "\\bxing";//匹配边界的xing



        Pattern pattern = Pattern.compile(regStr);
        Matcher matcher = pattern.matcher(content);

        while (matcher.find()) {
            System.out.println("找到 " + matcher.group(0));
        }
    }
}
