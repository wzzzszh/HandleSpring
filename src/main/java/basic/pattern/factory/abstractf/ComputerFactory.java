package basic.pattern.factory.abstractf;

import basic.pattern.factory.entity.Keyboard;
import basic.pattern.factory.entity.Mouse;

public interface ComputerFactory {
    public Mouse createMouse();
    public Keyboard createKeyboard();
}
