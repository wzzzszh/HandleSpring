package basic.annotation;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class AnnotationParser {
    public static void annotationParser() throws ClassNotFoundException {
        Class clazz = Class.forName("basic.annotation.UPCCourse");
        //这里获取的是Class对象的注解，而不是其方法，变量的注解
        Annotation[] annotations = clazz.getAnnotations();
        for (Annotation annotation : annotations) {
            CourseInfoAnnotation courseInfoAnnotation = (CourseInfoAnnotation) annotation;
            System.out.println("课程名称："+courseInfoAnnotation.courseName()+"\n"+
                    "课程标签："+courseInfoAnnotation.courseID()+"\n"+
                    "课程介绍："+courseInfoAnnotation.courseDescription()+"\n"+
                    "课程编号："+courseInfoAnnotation.courseIndex());
        }
    }
    public static void FieldParser() throws ClassNotFoundException {
        Class clazz = Class.forName("basic.annotation.UPCCourse");
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            boolean accessible = field.isAnnotationPresent(PersonInfoAnnotation.class);
//            field.setAccessible(true);
            if (accessible) {
                Annotation[] annotations = field.getAnnotations();
                for (Annotation annotation : annotations) {
                    PersonInfoAnnotation personInfoAnnotation = (PersonInfoAnnotation) annotation;
                    System.out.println("姓名："+personInfoAnnotation.name()+"\n"+
                            "性别："+personInfoAnnotation.gender()+"\n"+
                            "年龄："+personInfoAnnotation.age());
                    for(String language: personInfoAnnotation.language()){
                        System.out.println("编程语言"+language);
                    }

                }
            }

        }
    }
    public static void MethodParser() throws ClassNotFoundException {
        Class clazz = Class.forName("basic.annotation.UPCCourse");
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            method.setAccessible(true);
            Annotation[] annotations = method.getAnnotations();
            for (Annotation annotation : annotations) {
                CourseInfoAnnotation courseInfoAnnotation = (CourseInfoAnnotation) annotation;
                System.out.println("课程名称："+courseInfoAnnotation.courseName()+"\n"+
                        "课程标签"+courseInfoAnnotation.courseID()+"\n"+
                        "课程介绍"+courseInfoAnnotation.courseDescription()+"\n"+
                        "课程编号"+courseInfoAnnotation.courseIndex());
            }
        }
    }
    public static void main(String[] args) throws ClassNotFoundException {
        //AnnotationParser.annotationParser();
        AnnotationParser.FieldParser();
        // AnnotationParser.MethodParser();
    }
}
