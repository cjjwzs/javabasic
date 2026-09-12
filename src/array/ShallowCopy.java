package array;

import java.util.ArrayList;
import java.util.Arrays;

public class ShallowCopy {
    public static void test5() {
        People[] lNumbers1 = new People[5];
        lNumbers1[0] = new People();
        People[] rNumbers1 = lNumbers1;
        boolean first = lNumbers1[0].equals(rNumbers1[0]);
        System.out.println("小杨逗比 lNumbers1[0]=" + lNumbers1[0] + ",rNumbers1[0]=" + rNumbers1[0] + "--" + first);

        People[] lNumbers2 = new People[5];
        lNumbers2[0] = new People();
        People[] rNumbers2 = Arrays.copyOf(lNumbers2, lNumbers2.length);
        boolean second = lNumbers2[0].equals(rNumbers2[0]);
        System.out.println("小杨逗比 lNumbers2[0]=" + lNumbers2[0] + ",rNumbers2[0]=" + rNumbers2[0] + "--" + second);

        People[] lNumbers3 = new People[5];
        lNumbers3[0] = new People();
        People[] rNumbers3 = lNumbers3.clone();
        boolean third = lNumbers3[0].equals(rNumbers3[0]);
        System.out.println("小杨逗比 lNumbers3[0]=" + lNumbers3[0] + ",rNumbers3[0]=" + rNumbers3[0] + "--" + third);
    }

    static void test1(){
        ArrayList<People> lPeoples = new ArrayList<>();
        People people1 = new People();
        lPeoples.add(people1);
        Log.d("小杨逗比", "lPeoples[0]=" + lPeoples.get(0));
        ArrayList<People> rPeoples = (ArrayList<People>) lPeoples.clone();
        Log.d("小杨逗比", "rPeoples[0]=" + rPeoples.get(0));
        boolean b = lPeoples.get(0).equals(rPeoples.get(0));
        Log.d("小杨逗比", "比较两个对象" + b);
    }

    public static void main(String[] args) {
        test5();
        test1();
    }
}

class Log {
    public static void d(String sourceInfo,String targetInfo) {
        System.out.println(sourceInfo + "--" + targetInfo);
    }
}

class People implements Cloneable {

    int age;
    Holder holder;

    @Override
    protected Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static class Holder {
        int holderValue;
    }
}
