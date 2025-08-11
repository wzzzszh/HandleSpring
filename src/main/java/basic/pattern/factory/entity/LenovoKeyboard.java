package basic.pattern.factory.entity;

public class LenovoKeyboard implements Keyboard {
    @Override
    public void sayHi() {
        System.out.println("Lenovo keyboard创建了！");
    }
}
