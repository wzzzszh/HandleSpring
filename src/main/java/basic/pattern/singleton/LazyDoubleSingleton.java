package basic.pattern.singleton;

public class LazyDoubleSingleton {
   private volatile static LazyDoubleSingleton instance;
   //私有构造器
   private LazyDoubleSingleton() {}
    public static LazyDoubleSingleton getInstance(){
       if(instance == null){
           synchronized (LazyDoubleSingleton.class){
               if(instance == null){
                   instance = new LazyDoubleSingleton();
               }
           }
       }
       return instance;
    }
}
