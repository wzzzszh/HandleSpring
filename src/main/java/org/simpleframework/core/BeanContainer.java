package org.simpleframework.core;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.simpleframework.aop.annotation.Aspect;
import org.simpleframework.core.annotation.Component;
import org.simpleframework.core.annotation.Controller;
import org.simpleframework.core.annotation.Repository;
import org.simpleframework.core.annotation.Service;
import org.simpleframework.util.ClassUtil;
import org.simpleframework.util.ValidationUtil;

import java.lang.annotation.Annotation;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class BeanContainer {
    //并发性能更好 CAS 红黑树
    /**
     * 存放所有被标记的目标对象Map
     */
    private final static Map<Class<?>,Object> beanMap = new ConcurrentHashMap<>();
    /**
     * 获取BeanMap的大小
     * @return size
     */
    public int getBeanMapSize() {
        return beanMap.size();
    }
    /**
     * 加载Bean注解的列表
     */
    private static final List<Class<? extends Annotation>> BEAN_ANNOTATIONS = Arrays.asList(Component.class, Service.class, Controller.class, Repository.class, Aspect.class);
    /**
     *
     * 获取Bean容器的实例
     *
     * @return BeanContainer
     */
    public static BeanContainer getInstance() {
        return ContainerHolder.HOLDER.instance;
    }
    private enum ContainerHolder {
        HOLDER;
        private BeanContainer instance;
        ContainerHolder() {
            instance = new BeanContainer();
        }
    }
    /**
     * 容器是否已经被加载过
     */
    private boolean loaded = false;
    /**
     * 是否已经被加载过
     *
     * @return  是否已经被加载
     */
    public boolean isLoaded() {
        return loaded;
    }
    /**
     *
     * 扫描加载所有的Bean
     *
     * @param packageName 包名
     */
    //线程安全
    public synchronized void loadBeans(String packageName) {
        //判断是否被加载
        if(isLoaded()){
            log.warn("BeanContainer is already loaded");
            return;
        }
        Set<Class<?>> classSet = ClassUtil.extractPackageClass(packageName);
        if (ValidationUtil.isEmpty(classSet)) {
            log.warn("extract nothing from packageName: {}", packageName);
            return;
        }
        for (Class<?> clazz : classSet) {
            for(Class<? extends Annotation> annotation :BEAN_ANNOTATIONS){
                //定位：判断读取包的类是否具有注解标记
                if(clazz.isAnnotationPresent(annotation)){
                    //将目标类本身作为键，然后创建值，存到BeanMap里面
                    beanMap.put(clazz,ClassUtil.newInstance(clazz,true));
                }
            }
        }
        loaded = true;
    }
    /**
     * 添加一个class对象极其Bean实例
     *
     * @param clazz class对象
     * @param bean Bean实例
     * @return  原有的Bean实例，没有则返回null
     *
     */
    public synchronized Object addBean(Class<?> clazz ,Object bean) {
        return beanMap.put(clazz,bean);
    }
    /**
     * 删除一个class对象极其Bean实例
     *
     * @param clazz class对象
     * @return  原有的Bean实例，没有则返回null
     */
    public synchronized Object removeBean(Class<?> clazz) {
        return beanMap.remove(clazz);
    }
    /**
     *
     * 获取一个Bean实例的方法
     *
     * @param clazz class对象
     * @return  Bean实例，没有则返回null
     *
     */
    public synchronized Object getBean(Class<?> clazz) {
        return beanMap.get(clazz);
    }
    /**
     * 获取容器管理的所有Class对象集合
     *
     * @return 所有的Class集合
     */
    public Set<Class<?>> getClasses() {
        return beanMap.keySet();
    }
    /**
     * 获取容器管理的所有Bean集合
     *
     * @return 所有的Bean集合
     */
    public Set<Object> getBeans() {
        return new HashSet<>(beanMap.values());
    }
    /**
     *
     * 根据注解筛选出的Class集合
     *
     * @param annotation 注解
     * @return Class集合
     *
     */
    public Set<Class<?>> getClassesByAnnotation(Class<? extends Annotation> annotation) {
        //1.获取BeanMap里的所有Class
        Set<Class<?>> keySet = getClasses();

        if(ValidationUtil.isEmpty(keySet)){
            log.warn("Classes is empty");
            return null;
        }
        //2.把筛选出来的放到一个Set里面
        Set<Class<?>> classSet = new HashSet<>();

        for(Class<?> clazz : keySet){
            //类是否有注解标记
            if(clazz.isAnnotationPresent(annotation)){
                classSet.add(clazz);
            }
        }
        return !classSet.isEmpty() ?classSet:null;
    }
    /**
     *
     * 通过接口或者父类，获取实现类或者子类的class集合，不包括本身
     *
     * @param interfaceOrClass 接口Class或者父类Class
     * @return Class集合
     */
    public Set<Class<?>> getClassesBySuper(Class<?> interfaceOrClass) {
        //1.获取BeanMap里的所有Class
        Set<Class<?>> keySet = getClasses();

        if(ValidationUtil.isEmpty(keySet)){
            log.warn("Classes is empty");
            return null;
        }
        //2.把筛选出来的放到一个Set里面
        Set<Class<?>> classSet = new HashSet<>();

        for(Class<?> clazz : keySet){
            //判断interfaceOrClass是不是该类的父类或者接口，如果是本身也会返回True
            if(interfaceOrClass.isAssignableFrom(clazz)&&!clazz.equals(interfaceOrClass)){
                classSet.add(clazz);
            }
        }
        return !classSet.isEmpty() ?classSet:null;
    }

}
