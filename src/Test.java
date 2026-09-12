import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Test {
    public static void main(String[] args) {

        Map<String,String> test = new HashMap<>();
        test.put(null,null);

        List<String> immutable = Collections.nCopies(3,"x");
        //Collections.fill(immutable,"y");
        // do‑while
        int a = 100;
        do {
            System.out.println(a);
        } while (a < 0);
//输出：100，只执行1次。条件直接false，但循环体跑了一遍。


//        System.out.println(new Boolean("FaLse"));//打印false
//        System.out.println(new Boolean("TrUe"));//打印true
//        System.out.println(new Boolean("AAAA"));//打印false
//        System.out.println(new Boolean("1234"));//打印false
//        System.out.println(new Boolean(true));//打印true
//        System.out.println(new Boolean(false));//打印false

        String re1 = "abc";
        System.out.println("abc".matches(re1));
        System.out.println("Abc".matches(re1));
        System.out.println("abcd".matches(re1));
        String re2 = "a\\&c"; // 对应的正则是a\&c
        System.out.println("a&c".matches(re2));
        System.out.println("a-c".matches(re2));
        System.out.println("a&&c".matches(re2));

        Pattern p = Pattern.compile("(\\d{3,4})\\-(\\d{7,8})");
        Matcher m = p.matcher("010-12345678");
        if (m.matches()) {
            String g1 = m.group(1);
            String g2 = m.group(2);
            System.out.println(g1); // 010
            System.out.println(g2); // 12345678
        } else {
            System.out.println("匹配失败!");
        }

        Pattern pattern = Pattern.compile("(\\d+)(0*)");
        Matcher matcher = pattern.matcher("1230000");
        if (matcher.matches()) {
            System.out.println("group1=" + matcher.group(1)); // "1230000"
            System.out.println("group2=" + matcher.group(2)); // ""
        }

        byte x = -1;
        byte y = 127;
        System.out.println(Byte.toUnsignedInt(x)); // 255
        System.out.println(Byte.toUnsignedInt(y)); // 127

    }
}
