package basic.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE,ElementType.METHOD})
public @interface CourseInfoAnnotation {
    //课程名称
    public String courseName() default "";
    //课程介绍
    public String courseDescription() default "";
    //课程标签
    public String courseID() default "";
    //课程序号
    public int courseIndex() default 404;
}
