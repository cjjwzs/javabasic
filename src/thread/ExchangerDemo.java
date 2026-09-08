package thread;

import java.util.concurrent.Exchanger;

public class ExchangerDemo {
    public static void main(String[] args) {
        Exchanger<String> exchanger = new Exchanger<>();

        //线程A
        new Thread(() -> {
            try {
                String myData = "A的数据";
                System.out.println("线程A准备交换：" + myData);
                //阻塞，等待另一个线程，拿到对方数据
                String other = exchanger.exchange(myData);
                System.out.println("线程A收到：" + other);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();

        //线程B
        new Thread(() -> {
            try {
                String myData = "B的数据";
                System.out.println("线程B准备交换：" + myData);
                String other = exchanger.exchange(myData);
                System.out.println("线程B收到：" + other);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();


        //线程C
        new Thread(() -> {
            try {
                String myData = "C的数据";
                System.out.println("线程C准备交换：" + myData);
                String other = exchanger.exchange(myData);
                System.out.println("线程C收到：" + other);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();

    }
}

