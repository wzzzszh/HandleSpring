package basic.pattern.singleton;

public class StarvingSingleton {
    private static final StarvingSingleton instance = new StarvingSingleton();
    private StarvingSingleton() {
    }
    public static StarvingSingleton getInstance() {
        return instance;
    }

    public static void main(String[] args) {
        System.out.println(StarvingSingleton.getInstance());
        System.out.println(StarvingSingleton.getInstance());
        //只有当前类可以获取，外部类不能通过new的方式来获取
        StarvingSingleton starvingSingleton = new StarvingSingleton();
        System.out.println(starvingSingleton);

    }
}
