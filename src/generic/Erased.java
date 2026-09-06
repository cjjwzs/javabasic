package generic;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.Callable;

/**
 * @author: caojj08267
 * @Desc:
 * @create: 2026-05-24 09:54
 **/

public class Erased<T> {
    private final int SIZE = 100;

    public void f(Object arg) throws Exception {
        TreeSet<? super Integer> x = new TreeSet<Number>();
        TreeSet<? extends Number> y = new TreeSet<Byte>();
        // error: illegal generic type for instanceof
//        if (arg instanceof T) {
//        }
        // error: unexpected type
//        T var = new T();
        // error: generic array creation
//        T[] array = new T[SIZE];
        // warning: [unchecked] unchecked cast
        T[] array = (T[]) new Object[SIZE];

        Callable<Integer> integerCallable = () -> {
            return 42;
        };
        System.out.printf("" + integerCallable.call());
    }

    public static void main(String[] args) {
        //匿名子类，把泛型实参编码到父类签名
        List<String> list = new ArrayList<String>() {
        };
        //list.getClass() 是匿名子类，不是ArrayList.class
        Type superType = list.getClass().getGenericSuperclass();
        if (superType instanceof ParameterizedType) {
            ParameterizedType pt = (ParameterizedType) superType;
            Type[] actualTypeArguments = pt.getActualTypeArguments();
            //System.out.println(actualTypeArguments[0]); //class java.lang.String
            for (Type arg : actualTypeArguments) {
                System.out.println("actual type argument：" + arg); // class java.lang.String
            }

        }
    }
}