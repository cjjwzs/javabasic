package threads;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class FutureTaskFullDemo {
    public static void main(String[] args) {
        // 场景1：Callable 正常返回结果
        Callable<Integer> calcTask = () -> {
            TimeUnit.SECONDS.sleep(1);
            return 100 * 2;
        };
        FutureTask<Integer> future1 = new FutureTask<>(calcTask);
        new Thread(future1).start();

        try {
            Integer res = future1.get();
            System.out.println("【正常任务结果】" + res);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        // 场景2：任务内部抛出异常
        Callable<String> expTask = () -> {
            TimeUnit.SECONDS.sleep(1);
            throw new RuntimeException("任务内部出错");
        };
        FutureTask<String> future2 = new FutureTask<>(expTask);
        new Thread(future2).start();
        new Thread(() -> {
            try {
                String val = future2.get();
                System.out.println(val);
            } catch (ExecutionException e) {
                // 获取原始异常
                System.out.println("【捕获业务异常】" + e.getCause().getMessage());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();

        // 场景3：取消任务
        Callable<String> cancelTask = () -> {
            TimeUnit.SECONDS.sleep(3);
            return "不会执行到";
        };
        FutureTask<String> future3 = new FutureTask<>(cancelTask);
        Thread t3 = new Thread(future3);
        t3.start();
        boolean cancelResult = future3.cancel(true); // mayInterruptIfRunning=true
        System.out.println("【取消任务返回】" + cancelResult);
        try {
            future3.get();
        } catch (CancellationException e) {
            System.out.println("【任务被取消，get抛出CancellationException】");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 场景4：Runnable + result 构造方式
        Runnable runTask = () -> System.out.println("Runnable任务执行");
        FutureTask<String> future4 = new FutureTask<>(runTask, "预设返回值");
        new Thread(future4).start();
        try {
            System.out.println("【Runnable包装结果】" + future4.get());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 带超时时间的get
        Callable<String> sleepTask = () -> {
            TimeUnit.SECONDS.sleep(2);
            return "ok";
        };
        FutureTask<String> future5 = new FutureTask<>(sleepTask);
        new Thread(future5).start();
        try {
            String s = future5.get(1, TimeUnit.SECONDS);
            System.out.println(s);
        } catch (TimeoutException e) {
            System.out.println("【get超时】");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
