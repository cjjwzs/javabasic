package threads;


import java.util.concurrent.TimeUnit;

public class VolatileTest {
    // 去掉volatile
    static boolean stop = false;
    static  int inc;

    public static void main(String[] args) throws InterruptedException {
        new Thread(() -> {
            while (!stop) {
                //空循环
                //System.out.println("======= "+ (inc++));
            }
            System.out.println("线程退出");
        }).start();

        TimeUnit.SECONDS.sleep(1);
        stop = true;
        System.out.println("main 设置 stop=true");
    }
}

