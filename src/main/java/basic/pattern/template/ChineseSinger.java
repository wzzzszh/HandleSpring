package basic.pattern.template;

public class ChineseSinger extends KTVRoom {
    @Override
    protected void playMusic() {
        System.out.println("中文歌手正在唱歌");
    }
    @Override
    protected void orderExtra() {
        System.out.println("中文歌手买了北京烤鸭，青岛啤酒");
    }
}
