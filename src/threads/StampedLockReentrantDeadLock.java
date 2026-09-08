package threads;

import java.util.concurrent.locks.StampedLock;

public class StampedLockReentrantDeadLock {
    private final StampedLock sl = new StampedLock();

    public void writeMethodA() {
        long stamp = sl.writeLock(); // 获取写锁
        try {
            System.out.println("成功拿到写锁A");
            writeMethodB(); // 内部再次尝试获取写锁 → 死锁！
        } finally {
            sl.unlockWrite(stamp);
        }
    }

    public void writeMethodB() {
        System.out.println("准备再次获取写锁B");
        long stamp = sl.writeLock(); // ❌同一个线程，再次申请写锁，阻塞死锁
        try {
            System.out.println("拿到写锁B");
        } finally {
            sl.unlockWrite(stamp);
        }
    }

    public static void main(String[] args) {
        StampedLockReentrantDeadLock demo = new StampedLockReentrantDeadLock();
        demo.writeMethodA();
        System.out.println("main执行完毕"); // 这行永远不会打印
    }
}

