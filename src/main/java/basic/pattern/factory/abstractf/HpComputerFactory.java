package basic.pattern.factory.abstractf;

import basic.pattern.factory.entity.HpKeyboard;
import basic.pattern.factory.entity.HpMouse;
import basic.pattern.factory.entity.Keyboard;
import basic.pattern.factory.entity.Mouse;

public class HpComputerFactory implements ComputerFactory {
    @Override
    public Mouse createMouse() {
        return new HpMouse();
    }

    @Override
    public Keyboard createKeyboard() {
        return new HpKeyboard();
    }
}
