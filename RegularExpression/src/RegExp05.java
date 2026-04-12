import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 常用分组
 */
public class RegExp05 {
    public static void main(String[] args) {

        String content = "xingzeying s1054 nn4452xing";
//        String regStr = "(\\d\\d)(\\d)(\\d)";
        String regStr = "(?<g1>\\d\\d)(?<g2>\\d\\d)";


        Pattern pattern = Pattern.compile(regStr);
        Matcher matcher = pattern.matcher(content);

        while (matcher.find()) {
            System.out.println("找到 " + matcher.group(0));
            System.out.println("第一组 " + matcher.group(1));
            System.out.println("第一组 " + matcher.group("g1"));
            System.out.println("第二组 " + matcher.group(2));
            System.out.println("第二组 " + matcher.group("g2"));
        }
    }
}

