package basic.pattern.factory.abstractf;

import basic.pattern.factory.entity.Keyboard;
import basic.pattern.factory.entity.LenovoKeyboard;
import basic.pattern.factory.entity.LenovoMouse;
import basic.pattern.factory.entity.Mouse;

public class LenovoComputerFactory implements ComputerFactory {
    @Override
    public Mouse createMouse() {
        return new LenovoMouse();
    }

    @Override
    public Keyboard createKeyboard() {
        return new LenovoKeyboard();
    }
}
