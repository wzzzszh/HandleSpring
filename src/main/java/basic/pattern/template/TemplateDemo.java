package basic.pattern.template;

public class TemplateDemo {
    public static void main(String[] args) {
        KTVRoom chineseSinger = new ChineseSinger();
        chineseSinger.procedure();
        System.out.println("----------------");
        KTVRoom americanSinger = new AmericanSinger();
        americanSinger.procedure();
    }
}
