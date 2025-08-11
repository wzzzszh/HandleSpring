package basic.pattern.factory.abstractf;

import basic.pattern.factory.entity.DellKeyboard;
import basic.pattern.factory.entity.DellMouse;
import basic.pattern.factory.entity.Keyboard;
import basic.pattern.factory.entity.Mouse;

public class DellComputerFactory implements ComputerFactory {
    @Override
    public Mouse createMouse() {
        return new DellMouse();
    }

    @Override
    public Keyboard createKeyboard() {
        return new DellKeyboard();
    }
}
