package enums;

import java.util.EnumSet;

public class EmumSetExample {
    public static void main(String[] args) {
        EnumSet<Color> set = EnumSet.noneOf(Color.class);
        set.add(Color.RED);
        set.add(Color.BLUE);
        //set.add(null); 不允许会返回 java.lang.NullPointerException

        for (Color c : set) {
            System.out.println(c);
        }

        // 2.创建包含所有枚举值的集合
        EnumSet<Color> all = EnumSet.allOf(Color.class);
        for (Color c : all) {
            System.out.println(c);
        }
    }
}

enum Color {RED, GREEN, BLUE}
