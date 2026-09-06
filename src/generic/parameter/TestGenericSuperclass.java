package generic.parameter;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

class Base<T> {
}

// 子类，明确指定父类泛型实参为String
class Sub extends Base<String> {
}

public class TestGenericSuperclass {
    public static void main(String[] args) {
        Class<Sub> clazz = Sub.class;
        List<String> list = new ArrayList<String>() {

        };
        System.out.println(list.getClass() == ArrayList.class);
        getGenericActualParam(clazz);
        System.out.println("-----------------------------");
        getGenericActualParam(list.getClass());
    }
    // 把src的每个元素复制到dest中:
    public static <T> void copy(List<? super T> dest, List<? extends T> src)
    {
//        T t = dest.get(0); // compile error!
//        src.add(t); // compile error!

        for (int i=0; i<src.size(); i++) {
            T t = src.get(i); // src是producer
            dest.add(t); // dest是consumer
        }

    }
    private static void getGenericActualParam(Class<?> clazz) {
        //1 getSuperclass：拿到原始 Base.class，泛型丢失
        Class<?> superCls = clazz.getSuperclass();
        System.out.println(superCls); //class Base

        //2 getGenericSuperclass：拿到带泛型信息的Type
        Type genericSuper = clazz.getGenericSuperclass();
        System.out.println(genericSuper); //Base<java.lang.String>

        //向下转型为ParameterizedType，取出实际类型参数
        if (genericSuper instanceof ParameterizedType) {
            ParameterizedType pt = (ParameterizedType) genericSuper;
            Type[] actualArgs = pt.getActualTypeArguments();
            System.out.println(actualArgs[0]); //class java.lang.String
        }
    }
}
