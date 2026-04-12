import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 演示限定符的使用
 */
public class RegExp03 {
    public static void main(String[] args) {

        String content = "111111aaaaa1hello222";
//        String regStr = "a{3}";//表示匹配aaa
//        String regStr = "1{4}";//表示匹配1111
//        String regStr = "\\d{2}";//表示匹配两位的任意数字字符
//        String regStr = "a{3,6}";//表示匹配 a 个数 在[3,6] 之间的字符串,贪婪匹配
//        String regStr = "1{3,5}";//表示匹配 1 个数 在[3,5] 之间的字符串,贪婪匹配
        String regStr = "1{3,}";//表示匹配 1 个数 至少为 3 的字符串,贪婪匹配
//        String regStr = "\\d{2,4}";//表示匹配 数字 个数 在[2,4] 之间的字符串,贪婪匹配
//        String regStr = "1+";//表示匹配 1个1 或 多个 1，默认贪婪匹配
//        String regStr = "\\d+";//表示匹配 1个数字 或 多个数字，默认贪婪匹配
//        String regStr = "1*";//表示匹配 0个1 或 多个 1，默认贪婪匹配
//        String regStr = "a1?";//表示匹配 a 或者 a1





        Pattern pattern = Pattern.compile(regStr);
        Matcher matcher = pattern.matcher(content);

        while (matcher.find()){
            System.out.println("找到:" + matcher.group(0));
        }
    }
}
