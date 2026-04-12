import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 特别分组(非捕获分组)
 */
public class RegExp06 {
    public static void main(String[] args) {
        String content = "I like Gension apple.I like Gension Impact.I like Gension pen.Gension";
        //查找 Gension apple 或 Gension Impact 或 Gension pen
//        String regStr = "Gension (?:apple|Impact|pen)";
        //找到 Gension 关键字，但是只要求查找 Gension apple和Gension Impact 中的Gension
//        String regStr = "Gension (?=apple|Impact)";
        //找到 Gension 关键字，但是只要求查找不是 Gension apple 和 Gension Impact 中的Gension
        String regStr = "Gension (?!apple|Impact)";


        Pattern pattern = Pattern.compile(regStr);
        Matcher matcher = pattern.matcher(content);

        while (matcher.find()) {
            System.out.println("找到 " + matcher.group(0));

        }
    }
}
