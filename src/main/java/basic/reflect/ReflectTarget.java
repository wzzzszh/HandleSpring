package basic.reflect;

public class ReflectTarget extends ReflectOrigin {
    public String name;
    protected int age;
    char type;
    private double score;
    @Override
    public String toString() {
        return "ReflectTarget2 [name=" + name + ", age=" + age
                + ", type=" + type + ", score=" + score + "]";

    }
    public void show1(String name) {
        System.out.println("共有的，String参数的方法show1()，参数str=" + name);
    }
    protected void show2() {
        System.out.println("受保护的，无参的方法show2()");
    }
    void show3() {
        System.out.println("默认的，无参的方法show3()");
    }
    private String show4(int age) {
        System.out.println("私有的，有返回值的，int参数的方法show4()，参数age=" + age);
        return age + "岁";
    }
}
