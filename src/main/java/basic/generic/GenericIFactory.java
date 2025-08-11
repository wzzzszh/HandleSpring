package basic.generic;

public interface GenericIFactory <T,N>{
    T nextObject();
    N nextNumber();
}
