package reflect;

import java.util.Arrays;

public class InterfaceClass {
    public static void main(String[] args) {

        System.out.println(Arrays.toString(String[].class.getInterfaces()));
        System.out.println("------------------------");
        Class s = Integer.class;
        Class[] is = s.getInterfaces();
        for (Class i : is) {
            System.out.println(i);
        }
    }
}
