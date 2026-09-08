package threads;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class ConditionAwaitDemo {
    public static void main(String[] args) throws InterruptedException {
        ReentrantLock lock = new ReentrantLock();
        Condition condition = lock.newCondition();

        //等待线程
        new Thread(() -> {
            lock.lock();
            try {
                boolean signalled = condition.await(1, TimeUnit.SECONDS);
                if (signalled) {
                    System.out.println("被signal唤醒");
                } else {
                    System.out.println("等待超时");
                }
            } catch (InterruptedException e) {
                System.out.println("等待被中断");
            } finally {
                lock.unlock();
            }
        }).start();
        // ========== 修复：signalAll 必须加锁 ==========
        lock.lock();
        try {
            condition.signalAll();
        } finally {
            lock.unlock();
        }
    }
}

