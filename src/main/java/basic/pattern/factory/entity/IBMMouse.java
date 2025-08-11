package basic.pattern.factory.entity;

public class IBMMouse implements Mouse{
    @Override
    public void sayHello() {
        System.out.println("联想旗下的IBMMouse创建了！");
    }
}
