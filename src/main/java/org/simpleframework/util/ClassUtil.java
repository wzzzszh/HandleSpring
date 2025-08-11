package org.simpleframework.util;

import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.io.FileFilter;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

import java.net.URL;
import java.util.HashSet;

import java.util.Set;

@Slf4j
public class ClassUtil {

    public static final String FILE_NAME = "file";

    /**
     * 获取指定包名下面的所有类
     *
     * @param packageName 包名
     * @return 类集合
     */
    public static Set<Class<?>> extractPackageClass(String packageName) {
        //1.获取到类加载器。
        ClassLoader classLoader = getClassLoader();
        //2.通过类加载器获取到加载的资源信息URL(协议加路径)。
        packageName = packageName.replace('.', '/');
        URL url = classLoader.getResource(packageName);
        if (url == null) {
            log.warn("当前包名：" + packageName + " 不存在！");
            return null;
        }
        //3.依据不同的资源类型，采用不同的方式获取资源的集合。
        Set<Class<?>> classes = null;
        //过滤出文件类型的资源
        if (url.getProtocol().equalsIgnoreCase(FILE_NAME)) {
            classes = new HashSet<Class<?>>();
            File packageDirectory = new File(url.getPath());
            //获取包下的所有class文件
            extractClassByFile(classes, packageDirectory, packageName);

        }
        //TODO 此处可以处理jar
        return classes;
    }
    /**
     * 实例化class
     *
     * @param clazz Class
     * @param <T> class类型
     * @param accessible 是否支持创建出私有class对象的实例
     * @return 类的实例化
     */
    public static <T> T newInstance(Class<T> clazz,boolean accessible) {
        try {
            Constructor<T> constructor = clazz.getConstructor();
            constructor.setAccessible(accessible);
            return (T)constructor.newInstance();
        } catch (Exception e) {
            log.warn("new instance of " + clazz.getName() + " failed", e);
            throw new RuntimeException(e);
        }
    }
    /**
     * 递归获取目标Package里面的所有class文件（包括子package里面的class文件）
     *
     * @param EmptyClassSet 装载目标类的集合
     * @param fileSource    文件源
     * @param packageName   包名
     * @return 类集合
     */
    private static void extractClassByFile(Set<Class<?>> EmptyClassSet, File fileSource, String packageName) {
        if (!fileSource.isDirectory()) {
            return;
        }
        //如果是文件，则直接加载得到class文件
        File[] files = fileSource.listFiles(new FileFilter() {
            @Override
            public boolean accept(File file) {
                if (file.isDirectory()) {
                    return true;
                } else {
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath.endsWith(".class")) {
                        //如果是class文件，则直接加载
                        addToClassSet(absolutePath);
                    }
                }

                return false;
            }
            //根据class文件的绝对值路径，获取并生成class对象，并放入classSet中
            private void addToClassSet(String absolutePath) {
                //1.从class文件的绝对值路径里提取出包含了package的类名
                //如：/D:/project/devworkspace/MySpringMVC/MySpringMVC/target/classes/com/szh/controller/frontend/MainPageController.class
                //需要弄成：com.szh.controller.frontend.MainPageController
                absolutePath = absolutePath.replace(File.separator, ".");
                String newpackageName = packageName.replace("/",".");
                String className = absolutePath.substring(absolutePath.indexOf(newpackageName));
                className = className.substring(0, className.lastIndexOf("."));
                //2.通过反射机制,并且加入到Set
                Class<?> targetClass = loadClass(className);
                if (targetClass != null) {
                    EmptyClassSet.add(targetClass);
                }
            }

        });

        if (files != null) {
            for (File f : files) {
                //递归调用
                extractClassByFile(EmptyClassSet, f, packageName);
            }
        }
    }
    public static Class<?> loadClass(String className) {
        Class<?> classObject = null;
        try {
            classObject = Class.forName(className);
        } catch (ClassNotFoundException e) {
            log.error("load class error", e);
            throw new RuntimeException(e);
        }
        return classObject;

    }
    /**
     * 获取classloader
     *
     * @return 当前类加载器
     */
    public static ClassLoader getClassLoader() {
        return Thread.currentThread().getContextClassLoader();
    }

    public static void main(String[] args) {
        Set<Class<?>> classes = extractPackageClass("com.szh.entity");
        for (Class<?> clazz : classes) {
            System.out.println(clazz);
        }
    }
    public  static void setField(Field field,Object target,Object value,boolean accessible){
        field.setAccessible(accessible);
        try {
            field.set(target,value);
        } catch (IllegalAccessException e) {
            log.error("set field error", e);
            throw new RuntimeException(e);
        }

    }
}