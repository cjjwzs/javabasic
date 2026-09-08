package thread;

import java.util.concurrent.TimeUnit;

public class Calculator extends Thread {
    int total;

    public void run() {
//        try {
//            TimeUnit.SECONDS.sleep(2);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
        synchronized (this) {
            for (int i = 0; i < 101; i++) {
                total += i;
            }
            //通知所有在此对象上等待的线程
            notifyAll();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Calculator calculator = new Calculator();
        //启动三个线程，分别获取计算结果
        new ReaderResult(calculator).start();
        new ReaderResult(calculator).start();
        new ReaderResult(calculator).start();
        //启动计算线程
        calculator.start();

        TimeUnit.MILLISECONDS.sleep(3000);
    }

}

/**
 * 获取计算结果并输出
 *
 * @author leizhimin 2008-9-20 11:15:22
 */
class ReaderResult extends Thread {
    Calculator c;

    public ReaderResult(Calculator c) {
        this.c = c;
    }

    public void run() {
        synchronized (c) {
            try {
                System.out.println(Thread.currentThread() + "等待计算结果。。。");
                c.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(Thread.currentThread() + "计算结果为：" + c.total);
        }
    }
}
