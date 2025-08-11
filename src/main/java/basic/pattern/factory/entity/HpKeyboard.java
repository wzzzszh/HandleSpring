package basic.pattern.factory.entity;

public class HpKeyboard implements Keyboard {
    @Override
    public void sayHi() {
        System.out.println("Hello, I am a HpKeyboard我被创建了");
    }
}
