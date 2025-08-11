package 门面模式;

public class FacadePatternDemo {
    public static void main(String[] args) {
        System.out.println("我想建个房子");
        Contractor contractor = new Contractor();
        contractor.buildHouse();
    }
}
