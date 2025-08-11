package basic.pattern.factory.simple;

import basic.pattern.factory.entity.DellMouse;
import basic.pattern.factory.entity.HpMouse;
import basic.pattern.factory.entity.LenovoMouse;
import basic.pattern.factory.entity.Mouse;

public class MouseFactory {
    public static Mouse createMouse(int type) {

        switch (type){
            case 0:
                return new LenovoMouse();
            case 1:
                return new DellMouse();
            case 2:
                return new HpMouse();
                default:
                    return null;
        }
    }
    public static void main(String[] args) {
        Mouse dellmouse = MouseFactory.createMouse(1);
        dellmouse.sayHello();
        Mouse hpmouse = MouseFactory.createMouse(2);
        hpmouse.sayHello();

    }
}
