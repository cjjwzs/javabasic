package threads;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockExample {
    private final ReadWriteLock rwlock = new ReentrantReadWriteLock();
    // 注意: 一对读锁和写锁必须从同一个rwlock获取:
    private final Lock rlock = rwlock.readLock();
    private final Lock wlock = rwlock.writeLock();
    private int[] counts = new int[10];
    static int counter = 0;
    public void inc(int index) {
        wlock.lock(); // 加写锁
        try {
            counts[index] = counter++;
        } finally {
            wlock.unlock(); // 释放写锁
        }
    }
    public int[] get() {
        rlock.lock(); // 加读锁
        try {
            return Arrays.copyOf(counts, counts.length);
        } finally {
            rlock.unlock(); // 释放读锁
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ReadWriteLockExample readWriteLockExample = new ReadWriteLockExample();


        Thread t1 = new Thread(new Runnable() {
            public void run() {
                for (int i = 0; i < 10; i++) {
                    readWriteLockExample.inc(i);
                }
            }
        });

        Thread t2 = new Thread(new Runnable() {
            public void run() {
                int[] ints1 = readWriteLockExample.get();
                System.out.println(Arrays.toString(ints1));
            }
        });
        t1.start();
        t2.start();
        t1.join();
        TimeUnit.MILLISECONDS.sleep(100);
        t2.join();

    }
}