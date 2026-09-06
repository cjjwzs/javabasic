package threads;

public class Test {
    public static void main(String[] args) {
        // 设置全局默认未捕获异常处理器
        Thread.setDefaultUncaughtExceptionHandler((thread, ex) -> {
            System.out.printf("线程[%s]发生未捕获异常：%s%n", thread.getName(), ex.getMessage());
            ex.printStackTrace();
        });

        try {
            new Thread(() -> {
                int a = 1 / 0; // 抛出ArithmeticException，无try‑catch
            }).start();
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            System.out.println("finally");
        }

    }
}
