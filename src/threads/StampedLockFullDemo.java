package threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.StampedLock;

/**
 * StampedLock完整demo：坐标点读写
 * 读多写少场景，优先乐观读；乐观读失败降级悲观读
 */
public class StampedLockFullDemo {
    // 共享数据
    private double x;
    private double y;
    // StampedLock
    private final StampedLock stampedLock = new StampedLock();

    public StampedLockFullDemo(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // ========== 写锁：修改坐标（排他） ==========
    public void move(double newX, double newY) {
        // 获取写锁，返回stamp版本戳，阻塞
        long stamp = stampedLock.writeLock();
        try {
            x = newX;
            y = newY;
            System.out.printf("[写线程] 修改坐标 x=%.2f,y=%.2f%n",x,y);
        } finally {
            // 释放写锁，必须传入本次的stamp
            stampedLock.unlockWrite(stamp);
        }
    }

    // ========== 乐观读【核心模板】计算两点到原点距离 ==========
    public double distanceFromOrigin() {
        // 1.乐观读，不加锁，拿到版本戳，不阻塞写线程
        long stamp = stampedLock.tryOptimisticRead();
        // 2.读取共享变量
        double curX = x;
        double curY = y;

        // 3.validate校验：从获取stamp到现在，有没有写锁操作发生
        if (!stampedLock.validate(stamp)) {
            // 乐观读失败！期间有写操作，降级为【悲观读锁】
            System.out.println("[读线程] 乐观读失败，降级悲观读");
            stamp = stampedLock.readLock(); // 获取悲观读锁（共享）
            try {
                curX = x;
                curY = y;
            } finally {
                stampedLock.unlockRead(stamp);
            }
        }
        // 计算距离
        return Math.sqrt(curX * curX + curY * curY);
    }

    // ========== 悲观读锁示例 ==========
    public double[] getPoint() {
        long stamp = stampedLock.readLock();
        try {
            return new double[]{x, y};
        } finally {
            stampedLock.unlockRead(stamp);
        }
    }

    // ========== 锁转换示例：悲观读尝试转写锁（原子尝试） ==========
    public void tryMoveIfAtOrigin(double newX, double newY) {
        long stamp = stampedLock.readLock();
        try {
            while (x == 0.0 && y == 0.0) {
                // 尝试把当前读锁转为写锁；成功返回新stamp，失败返回0
                long ws = stampedLock.tryConvertToWriteLock(stamp);
                if (ws != 0) {
                    stamp = ws;
                    x = newX;
                    y = newY;
                    System.out.printf("[锁转换成功] 更新坐标 x=%.2f,y=%.2f%n",x,y);
                    break;
                } else {
                    // 转换失败，释放读锁，重新拿写锁重试
                    stampedLock.unlockRead(stamp);
                    stamp = stampedLock.writeLock();
                }
            }
        } finally {
            // 根据stamp自动判断是读锁还是写锁并释放
            stampedLock.unlock(stamp);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        StampedLockFullDemo point = new StampedLockFullDemo(10,10);
        ExecutorService pool = Executors.newCachedThreadPool();

        // 5个读线程，高频读取
        for(int i=0;i<5;i++){
            pool.submit(() -> {
                for(int j=0;j<8;j++){
                    double dist = point.distanceFromOrigin();
                    System.out.printf("[读] 距离原点：%.2f%n",dist);
                    try {
                        Thread.sleep(200);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            });
        }

        // 1个写线程，间隔修改坐标
        pool.submit(() -> {
            for(int j=0;j<3;j++){
                point.move(Math.random()*100, Math.random()*100);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        Thread.sleep(4000);
        pool.shutdown();
    }
}

