package basic.generic;

public class GenericDemo2 {
    public static void jisuane(GenericClass<? super Integer> genericClass) {
        Integer target = 11+(Integer) genericClass.getKey();
        System.out.println("向下通配符"+target);
    }
    public static void jisuan(GenericClass<? extends Number> genericClass) {
        Integer target = 111+(Integer) genericClass.getKey();
        System.out.println("向上通配符"+target);
    }
    public static void main(String[] args) {
        GenericClass<String> gc = new GenericClass<String>("123456");

        GenericClass<Number> gc2 = new GenericClass<Number>(789);

        System.out.println(gc.getClass());
        System.out.println(gc2.getClass());
        jisuan(gc2);
        jisuane(gc2);
        gc.printGeneric(new String[]{"123","456"});
    }
}
