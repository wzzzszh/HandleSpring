package basic.pattern.factory.method;

import basic.pattern.factory.entity.HpMouse;
import basic.pattern.factory.entity.Mouse;

public class HpMouseFactory implements MouseFactory {
    @Override
    public Mouse createMouse() {
        return new HpMouse();
    }
}
