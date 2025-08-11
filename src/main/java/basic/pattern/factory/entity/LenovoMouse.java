package basic.pattern.factory.entity;

public class LenovoMouse implements Mouse {
    @Override
    public void sayHello() {
        System.out.println("Hello LenovoMouse创建了！");
    }
}
