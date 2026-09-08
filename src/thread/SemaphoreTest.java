package thread;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class SemaphoreTest {
    public static void main(String[] args) {
        Semaphore sem = new Semaphore(2); //最多2个线程同时执行

        Runnable task = () -> {
            try {
                sem.acquire();
                try {
                    System.out.println(Thread.currentThread().getName() + " 获取许可执行");
                    TimeUnit.SECONDS.sleep(1);
                } finally {
                    sem.release();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        //开启5个线程
        for (int i = 0; i < 5; i++) {
            new Thread(task).start();
        }

    }
}
