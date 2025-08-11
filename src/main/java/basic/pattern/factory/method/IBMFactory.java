package basic.pattern.factory.method;


import basic.pattern.factory.entity.DellMouse;
import basic.pattern.factory.entity.IBMMouse;
import basic.pattern.factory.entity.Mouse;

public class IBMFactory extends LenovoMouseFactory{
    @Override
    public Mouse createMouse() {
        return new IBMMouse();
    }
}
