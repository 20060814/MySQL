import java.util.Arrays;

public class StrReg {
    public static void main(String[] args) {
        String content = "hello#bsa  fjd-jack1  2bjhcvhg~fekjhf";
        String[] split = content.split("#|-|~|\\d+");
//        System.out.println(Arrays.toString(split));
        for (String s : split) {
            System.out.println(s);
        }

    }
}
