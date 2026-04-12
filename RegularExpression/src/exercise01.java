import java.util.regex.Pattern;

public class exercise01 {
    public static void main(String[] args) {
        String content = "21531@qq.com";
        boolean b = content.matches("^[\\w-]+@([a-zA-Z]+\\.)+[a-zA-Z]+$");
        System.out.println(b);
    }
}
