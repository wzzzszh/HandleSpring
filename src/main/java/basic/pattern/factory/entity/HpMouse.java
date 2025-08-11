package basic.pattern.factory.entity;

public class HpMouse implements Mouse {
    @Override
    public void sayHello() {
        System.out.println("Hp mouse创建了！");
    }
}
