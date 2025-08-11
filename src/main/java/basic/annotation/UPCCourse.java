package basic.annotation;
@CourseInfoAnnotation(courseName = "JAVA手撕Spring",courseID = "包会",
courseDescription = "非常全面的spring知识")
public class UPCCourse {
    @PersonInfoAnnotation(name = "szh", language = {"JAVA","C++"})
    private String author;
    @CourseInfoAnnotation(courseName = "智能医疗系统",courseID = "包会",
            courseDescription = "非常全面的诊断",courseIndex = 405)
    public void getCourseInfo() {

    }
}
