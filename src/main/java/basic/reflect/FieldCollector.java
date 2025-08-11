package basic.reflect;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

public class FieldCollector {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        //熟悉反射中获取成员变量的方式
        //1.获取所有公有变量(获取所有公有字段，甚至父类)
        Class clazz2 = Class.forName("basic.reflect.ReflectTarget");
        Class clazz = ReflectTarget.class;
        Field[] fields = clazz.getFields();
        for (Field field : fields) {
            System.out.println(field);
        }
        //2.获取所有变量（获取所有本类的字段，不包括父类）
        System.out.println("---------------------------");
        Field[] fields2 = clazz.getDeclaredFields();
        for (Field field : fields2) {
            System.out.println(field);
        }
        //3.获取共有变量
        System.out.println("---------------------------");
        try {
            Field field = clazz.getField("name");
            System.out.println(field);
            //3.1.通过set设置变量的值
            System.out.println("---------------------------");
            ReflectTarget reflectTarget = (ReflectTarget) clazz.getConstructor().newInstance();
            field.set(reflectTarget, "待反射一号");

            System.out.println(reflectTarget);
        }
        catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
        //4.获取指定变量
        System.out.println("---------------------------");
        try {
            Field field = clazz.getDeclaredField("score");
            System.out.println(field);
            //4.1.通过set设置变量的值
            System.out.println("---------------------------");
            ReflectTarget reflectTarget = (ReflectTarget) clazz.getConstructor().newInstance();
            field.setAccessible(true);
            field.set(reflectTarget, 100000);

            System.out.println(reflectTarget);
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e);
        }

    }
}
