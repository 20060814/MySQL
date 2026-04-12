import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 演示字符匹配符的使用
 */
public class RegExp01 {
    public static void main(String[] args) {

        String content = "a*@**1 1c8abcABCyy_&";
//        String regStr = "[a-z]";//匹配 a-z 之间任意一个字符
//        String regStr = "\\w";//匹配 字母、数字、下划线 之间任意字符
//        String regStr = "\\W";//匹配不是 字母、数字、下划线 之间任意字符
//        String regStr = "[A-Z]";//匹配 A-Z 之间任意一个字符
//        String regStr = "abc";//匹配 abc 字符串，默认区分大小写
//        String regStr = "(?i)abc";//匹配 abc 字符串，不区分大小写
//        String regStr = "[0-9]";//匹配 0-9 之间任意一个字符
//        String regStr = "\\d";//匹配 0-9 之间任意一个字符
//        String regStr = "\\D";//匹配不在 0-9 之间任意一个字符
//        String regStr = "[^a-z]";//匹配不在 a-z 之间的任意一个字符
//        String regStr = "[abcd]";//匹配不在 abcd 中的任意一个字符
//        String regStr = "\\s";//匹配 任何空白字符 的任意字符
//        String regStr = "\\S";//匹配 非任何空白字符 的任意字符
        String regStr = ".";//匹配 除\n 的所有字符

        //指定 Pattern.CASE_INSENSITIVE 表示不区分大小写
        Pattern pattern = Pattern.compile(regStr, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(content);

        while (matcher.find()) {
            System.out.println("找到:" + matcher.group(0));
        }
    }
}
