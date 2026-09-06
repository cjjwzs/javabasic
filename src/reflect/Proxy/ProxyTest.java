package reflect.Proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;


public class ProxyTest {
    public static void main(String[] args) {
//        InvocationHandler handler = new InvocationHandler() {
//            @Override
//            public Object invoke(Object proxy, Method method, Object[] args)
//                    throws Throwable {
//                System.out.println(method);
//                if (method.getName().equals("morning")) {
//                    System.out.println("Good morning, " + args[0]);
//                }
//
//                Object result = method.invoke(proxy, args);
//
//                return result;
//            }
//        };
//        /**
//         * public static Object newProxyInstance(ClassLoader loader,
//         *                                           Class<?>[] interfaces,
//         *                                           InvocationHandler h)
//         */
//        Hello hello = (Hello) Proxy.newProxyInstance(
//                Hello.class.getClassLoader(), // 传入ClassLoader
//                new Class[]{Hello.class}, // 传入要实现的接口
//                handler); // 传入处理调用方法的InvocationHandler
//        hello.morning("Bob");

        Hello lambdaHelloImpl = name -> System.out.println("morning: hahaha" + name);
        Hello hello = (Hello) Proxy.newProxyInstance(Hello.class.getClassLoader(),
                new Class[]{Hello.class},
                new MyInvocationHandler(
                        //lambdaHelloImpl.
                        (Hello) name -> System.out.println("morning: hahaha" + name)
                )
        );
        hello.morning("cjjwzs");
    }
}


class MyInvocationHandler implements InvocationHandler {
    Object target;

    public MyInvocationHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        Object result = method.invoke(target, args);
        return result;
    }
}

interface Hello {
    void morning(String name);
}
