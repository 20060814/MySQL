import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 验证url
 */
public class RegExp08 {
    public static void main(String[] args) {
        String content = "https://ys.mihoyo.com/";
        String regStr = "^((https|http)://)?([\\w-]+\\.)+[\\w-]+(/[\\w-?=&%.#]*)?$";

        Pattern pattern = Pattern.compile(regStr);
        Matcher matcher = pattern.matcher(content);

        if (matcher.find()){
            System.out.println("满足格式 " + matcher.group(0));
        }else {
            System.out.println("不满足格式");
        }
    }
}
