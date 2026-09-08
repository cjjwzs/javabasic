package thread;

import java.util.concurrent.LinkedBlockingQueue;

public class LinkedBlockingQueueTest {
    public static final LinkedBlockingQueue<Integer> queue = new LinkedBlockingQueue<>(1);

    public static void main(String[] args) throws InterruptedException {
        //消费者线程，take阻塞
        Thread consumer = new Thread(() -> {
            try {
                System.out.println("消费者准备take");
                Integer val = queue.take(); //队列为空，阻塞在这里
                System.out.println("消费者拿到：" + val);
            } catch (InterruptedException e) {
                System.out.println("take等待过程被中断");
            }
        });
        consumer.start();

        Thread.sleep(2000);
        System.out.println("主线程put数据");
        queue.put(100); //put之后，signalNotEmpty唤醒消费者
        queue.put(200);
    }
}
