package basic.pattern.factory.method;

import basic.pattern.factory.entity.DellMouse;
import basic.pattern.factory.entity.Mouse;

public class DellMouseFactory implements MouseFactory {
    @Override
    public Mouse createMouse() {
        return new DellMouse();
    }
}
