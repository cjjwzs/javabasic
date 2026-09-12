package threads;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class RecursiveTaskDemo {

    // 求和任务
    static class SumTask extends RecursiveTask<Long> {
        private static final int THRESHOLD = 1000; // 阈值：小于这个数直接算
        private int[] arr;
        private int start;
        private int end;

        public SumTask(int[] arr, int start, int end) {
            this.arr = arr;
            this.start = start;
            this.end = end;
        }

        @Override
        protected Long compute() {
            // 任务足够小，直接求和
            if (end - start <= THRESHOLD) {
                long sum = 0;
                for (int i = start; i < end; i++) {
                    sum += arr[i];
                }
                return sum;
            }
            // 拆分成两半
            int mid = (start + end) / 2;
            SumTask left = new SumTask(arr, start, mid);
            SumTask right = new SumTask(arr, mid, end);

            // 左任务 fork（交给其他线程），右任务当前线程 compute
            left.fork();
            long rightResult = right.compute();
            long leftResult = left.join(); // 等待左任务

            return leftResult + rightResult;
        }
    }

    public static void main(String[] args) {
        // 准备一个大数组
        int[] arr = new int[10_000_000];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
        }

        // 创建 ForkJoinPool，默认线程数 = CPU核心数
        ForkJoinPool pool = new ForkJoinPool();

        long start = System.currentTimeMillis();
        // 提交任务，获取结果（阻塞等待）
        Long result = pool.invoke(new SumTask(arr, 0, arr.length));
        long cost = System.currentTimeMillis() - start;

        System.out.println("并行求和结果：" + result);
        System.out.println("耗时：" + cost + " ms");

        // 对比普通单线程
        long single = 0;
        long s2 = System.currentTimeMillis();
        for (int v : arr) single += v;
        System.out.println("单线程结果：" + single + "，耗时：" + (System.currentTimeMillis()-s2) + " ms");

        pool.shutdown();
    }
}

