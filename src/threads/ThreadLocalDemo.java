package threads;

import java.util.Random;

public class ThreadLocalDemo {
    private static ThreadLocal<Integer> value =
            new ThreadLocal<Integer>() {
                private Random rand = new Random(47);
                @Override
                protected synchronized Integer initialValue() {
                    return rand.nextInt(10000);
                }
            };

    public static void main(String[] args) {
        new Thread(() -> {
            System.out.println("t1:" + value.get());
            System.out.println("t1 again:" + value.get());
            value.remove();
        }).start();

        new Thread(() -> {
            System.out.println("t2:" + value.get());
            value.remove();
        }).start();
    }
}
