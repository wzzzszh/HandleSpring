package basic.pattern.factory.entity;

public class DellMouse implements Mouse {
    @Override
    public void sayHello() {
        System.out.println("Hello DellMouse创建了！");
    }
}
