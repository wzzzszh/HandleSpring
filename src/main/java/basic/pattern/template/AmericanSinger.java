package basic.pattern.template;

public class AmericanSinger extends KTVRoom {
    @Override
    protected void playMusic() {
        System.out.println("美国歌手正在唱歌");
    }
    @Override
    protected void orderExtra() {
        System.out.println("美国歌手买了炸鸡，手枪");
    }
}
