package threads;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class FutureTaskDemo {
    public static void main(String[] args) throws Exception {
        // 1. 定义Callable任务
        Callable<Integer> task = () -> {
            Thread.sleep(1000);
            return 100 + 200;
        };

        // 2. 包装成FutureTask
        FutureTask<Integer> futureTask = new FutureTask<>(task);

        // 3. 交给线程执行
        new Thread(futureTask).start();

        System.out.println("主线程等待结果...");
        Integer res = futureTask.get(); // 阻塞等待
        System.out.println("任务结果：" + res);
    }
}

