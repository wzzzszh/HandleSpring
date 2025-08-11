package org.simpleframework.inject;

import lombok.extern.slf4j.Slf4j;
import org.simpleframework.core.BeanContainer;
import org.simpleframework.inject.annotation.Autowired;
import org.simpleframework.util.ClassUtil;
import org.simpleframework.util.ValidationUtil;

import java.lang.reflect.Field;
import java.util.Set;
@Slf4j
public class DependencyInjector {
    /**
     * Bean容器
     */
    private BeanContainer beanContainer;
    public DependencyInjector() {
        this.beanContainer = BeanContainer.getInstance();
    }
    /**
     * 执行IOC
     */
    public void doIoc(){

        //1.遍历Bean容器中所有的Class对象
        Set<Class<?>> classSet = beanContainer.getClasses();
        if(ValidationUtil.isEmpty(classSet)){
            log.warn("Bean容器为空");
            return;
        }
        for (Class<?> clazz : classSet) {
            //2.遍历Class对象的所有成员变量
            Field[] declaredFields = clazz.getDeclaredFields();
            if(ValidationUtil.isEmpty(declaredFields)){
                continue;
            }
            //3.找出被Autowired标记的成员变量
            for (Field field : declaredFields) {
                if(field.isAnnotationPresent(Autowired.class)){
                    String autowiredValue = field.getAnnotation(Autowired.class).value();
                    //4.获取这些成员变量的类型
                    Class<?> fieldClass = field.getType();
                    //5.获取这些成员变量的类型在容器里对应的实例
                    Object fieldValue = getFieldInstance(fieldClass,autowiredValue);
                    if(fieldValue == null){
                        throw new RuntimeException("无法从容器中获取该类型的实例"+fieldClass.getName());
                    }else {
                        //6.通过反射将对应的成员变量实例注入到成员变量所在类的实例里
                        Object targetBean = beanContainer.getBean(clazz);
                        ClassUtil.setField(field,targetBean,fieldValue,true);
                    }
                }
            }
        }


    }

    /**
     * 根据Class对象在beanContainer里获取实例或者实现类
     * @param fieldClass
     * @return
     */
    private Object getFieldInstance(Class<?> fieldClass,String autowiredValue) {
        Object fieldBean = beanContainer.getBean(fieldClass);
        //如果有那么就直接注入，不然就进else去获取实现类
        if(fieldBean != null){
            return fieldBean;
        }else{
           Class<?> implementedClass = getImplementedClass(fieldClass,autowiredValue);
           if(implementedClass != null){
               return beanContainer.getBean(implementedClass);
           }else {
               return null;
           }
        }

    }

    /**
     * 获取接口对应实现类
     * @param fieldClass
     * @param autowiredValue
     * @return
     */
    private Class<?> getImplementedClass(Class<?> fieldClass,String autowiredValue) {
        Set<Class<?>> classSetBySuper = beanContainer.getClassesBySuper(fieldClass);
        if(!ValidationUtil.isEmpty(classSetBySuper)){
            if(ValidationUtil.isEmpty(autowiredValue)){
                if (classSetBySuper.size() == 1){
                    return classSetBySuper.iterator().next();
                }
                else{
                    //如果多于两个实现类，那么就找不到，就抛异常
                    throw new RuntimeException("由于未知具体实现类名字"+autowiredValue+"并且容器中"+
                            fieldClass.getName()+"不仅仅只有一个实现类,请在Autowired里面明确指定实现类名");

                }
            }else{
                for (Class<?> clazz : classSetBySuper) {
                    if(autowiredValue.equals(clazz.getSimpleName())){
                        return clazz;
                    }
                }
            }
        }
        return null;

    }
}
