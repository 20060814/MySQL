import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 */
public class exercise03 {
    public static void main(String[] args) {
        String content = "http://www.sohu.com:8080/abc/xxx/xyyy///index.htm";
        String regStr = "^([a-zA-Z]+)://([a-zA-Z.]+):(\\d+)[\\w-/]*/([\\w.]+)$";

        Pattern pattern = Pattern.compile(regStr);
        Matcher matcher = pattern.matcher(content);

        if (matcher.matches()){//整体匹配
            System.out.println("匹配成功 " + matcher.group(0));
            System.out.println("协议 " + matcher.group(1));
            System.out.println("域名 " + matcher.group(2));
            System.out.println("端口 " + matcher.group(3));
            System.out.println("文件 " + matcher.group(4));
        }else {
            System.out.println("匹配失败");
        }
    }
}
