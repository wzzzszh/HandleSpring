package basic.pattern.template;

public abstract class KTVRoom {
    public void procedure() {
        openService();
        playMusic();
        orderExtra();
        closeService();

    }
    //钩子方法，可以实现也可以不实现
    protected void orderExtra() {
    }

    public  void closeService() {
        System.out.println("关闭KTV服务");
    }
    //必须子类实现的方法
    protected abstract void playMusic();

    public  void openService(){
        System.out.println("打开KTV服务");
    }
}
