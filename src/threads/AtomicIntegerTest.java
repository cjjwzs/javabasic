package threads;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicIntegerTest {
    public static void main(String[] args) {
        AtomicInteger num = new AtomicInteger(5);

        boolean b1 = num.compareAndSet(5, 10);
        System.out.println(b1); // true，原值是5，更新成功

        boolean b2 = num.compareAndSet(5, 20);
        System.out.println(b2); // false，现在值已经是10，期望值5不匹配，更新失败
    }
}
