package basic.pattern.factory.entity;

public class DellKeyboard implements Keyboard {


    @Override
    public void sayHi() {
        System.out.println("Hello, I am a Dell Keyboard我被创建了");
    }
}
