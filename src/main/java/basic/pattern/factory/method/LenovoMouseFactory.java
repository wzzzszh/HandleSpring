package basic.pattern.factory.method;

import basic.pattern.factory.entity.LenovoMouse;
import basic.pattern.factory.entity.Mouse;

public class LenovoMouseFactory implements MouseFactory {
    @Override
    public Mouse createMouse() {
        return new LenovoMouse();
    }
}
