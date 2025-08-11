package 门面模式;

class Contractor {

    private Bricklayer bricklayer;
    private TileWorker tileWorker;
    private WallWorker wallWorker;

    public Contractor() {
        this.bricklayer = new Bricklayer();
        this.tileWorker = new TileWorker();
        this.wallWorker = new WallWorker();
    }

    public void buildHouse() {
        System.out.println("我是包工头，安排建房：");
        bricklayer.mixCement();
        tileWorker.layBricks();
        wallWorker.buildWall();
        System.out.println("房子建好了！");
    }
}
