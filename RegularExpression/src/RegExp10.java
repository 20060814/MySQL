import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 结巴去重案例
 */
public class RegExp10 {
    public static void main(String[] args) {

        String content = "我...我要....学学学学....编程java!";

        Pattern pattern = Pattern.compile("\\.");
        Matcher matcher = pattern.matcher(content);
        content = matcher.replaceAll("");

//        pattern = Pattern.compile("(.)\\1+");
//        matcher = pattern.matcher(content);
//        while (matcher.find()) {
//            System.out.println(matcher.group(0));
//        }
//        //使用反向引用$1 来替换匹配到的内容()
//        content = matcher.replaceAll("$1");
//        System.out.println(content);


     content = Pattern.compile("(.)\\1+").matcher(content).replaceAll("$1");

    }
}
