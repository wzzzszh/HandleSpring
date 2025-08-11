package basic.reflect;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class MethodCollector {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException, InstantiationException {
        //1.获取反射对象
        Class clazz = Class.forName(ReflectTarget.class.getName());
        //2.获取所有公有方法（包含父类）
        System.out.println("---------------------------");
        Method[] methods = clazz.getMethods();
        for(Method method : methods) {
            System.out.println(method);
        }
        //3.获取所有的方法（不包含父类）
        System.out.println("---------------------------");
        Method[] declaredMethods = clazz.getDeclaredMethods();
        for(Method method : declaredMethods) {
            System.out.println(method);
        }
        //4.获取指定的方法
        System.out.println("---------------------------");
        Method method1 = clazz.getMethod("show1", String.class);
        System.out.println(method1);
        ReflectTarget target = (ReflectTarget) clazz.getConstructor().newInstance();
        method1.invoke(target, "待反射1");
        //5.私有的
        System.out.println("---------------------------");
        Method method2 = clazz.getDeclaredMethod("show4", int.class);
        System.out.println(method2);
        ReflectTarget target2 = (ReflectTarget) clazz.getConstructor().newInstance();
        method2.setAccessible(true);
        String invoke = (String) method2.invoke(target2, 100);
        System.out.println(invoke);
    }
}
