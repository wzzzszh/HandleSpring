package basic.pattern.singleton;

import java.awt.*;

public class EnumStarvingSingleton {
    private enum ContainerHolder {
        INSTANCE;
        private EnumStarvingSingleton enumStarvingSingleton;
        ContainerHolder() {
            enumStarvingSingleton = new EnumStarvingSingleton();
        }
    }
    private EnumStarvingSingleton() {}
    public static EnumStarvingSingleton getInstance() {
        return ContainerHolder.INSTANCE.enumStarvingSingleton;
    }
}
