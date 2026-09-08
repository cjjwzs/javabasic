package thread;

import java.util.concurrent.locks.ReentrantLock;

/**
 * 简易对象池演示
 * Not a particularly efficient data structure; just for demo
 */
public class SimpleObjectPool {
    //最大资源数量
    private static final int MAX_AVAILABLE = 5;

    //真正的资源对象数组
    protected Object[] items;
    //标记对应下标对象是否被占用 true=已借出；false=空闲
    protected boolean[] used;

    //加锁保证线程安全
    private final ReentrantLock lock = new ReentrantLock();

    public SimpleObjectPool() {
        items = new Object[MAX_AVAILABLE];
        used = new boolean[MAX_AVAILABLE];
        //初始化池内对象
        for (int i = 0; i < MAX_AVAILABLE; i++) {
            items[i] = new PoolResource("Resource-" + i);
        }
    }

    /**
     * 获取资源：遍历找空闲位置
     *
     * @return 空闲对象，没有空闲返回null
     */
    public Object acquire() {
        lock.lock();
        try {
            for (int i = 0; i < MAX_AVAILABLE; i++) {
                if (!used[i]) {
                    used[i] = true; //标记占用
                    return items[i];
                }
            }
            //全部资源被占用
            return null;
        } finally {
            lock.unlock();
        }
    }

    /**
     * 归还资源
     *
     * @param obj 需要归还的对象
     */
    public void release(Object obj) {
        lock.lock();
        try {
            for (int i = 0; i < MAX_AVAILABLE; i++) {
                if (items[i] == obj) {
                    used[i] = false; //标记空闲
                    return;
                }
            }
            //传入对象不属于本池，什么都不做
        } finally {
            lock.unlock();
        }
    }

    /**
     * 获取当前空闲资源数量
     */
    public int getIdleCount() {
        lock.lock();
        try {
            int cnt = 0;
            for (boolean b : used) {
                if (!b) cnt++;
            }
            return cnt;
        } finally {
            lock.unlock();
        }
    }

    //池内资源类
    public static class PoolResource {
        private String name;

        public PoolResource(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    //测试
    public static void main(String[] args) {
        SimpleObjectPool pool = new SimpleObjectPool();

        Object r1 = pool.acquire();
        Object r2 = pool.acquire();
        System.out.println("拿到：" + r1 + " , " + r2);
        System.out.println("空闲数量：" + pool.getIdleCount());

        pool.release(r1);
        System.out.println("归还r1后空闲数量：" + pool.getIdleCount());

        Object r3 = pool.acquire();
        System.out.println("再次获取：" + r3);
    }
}

