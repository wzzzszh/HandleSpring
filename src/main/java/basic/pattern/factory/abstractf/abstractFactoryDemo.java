package basic.pattern.factory.abstractf;

import basic.pattern.factory.entity.Keyboard;
import basic.pattern.factory.entity.Mouse;

public class abstractFactoryDemo {
    public static void main(String[] args) {
        ComputerFactory dellFactory = new DellComputerFactory();
        Mouse mouse = dellFactory.createMouse();
        Keyboard keyboard = dellFactory.createKeyboard();
        mouse.sayHello();
        keyboard.sayHi();
        ComputerFactory HpFactory = new HpComputerFactory();
        Mouse mouse2 = HpFactory.createMouse();
        Keyboard keyboard2 = HpFactory.createKeyboard();
        mouse2.sayHello();
        keyboard2.sayHi();
        ComputerFactory LenovoFactory = new LenovoComputerFactory();
        Mouse mouse3 = LenovoFactory.createMouse();
        Keyboard keyboard3 = LenovoFactory.createKeyboard();
        mouse3.sayHello();
        keyboard3.sayHi();

    }
}
