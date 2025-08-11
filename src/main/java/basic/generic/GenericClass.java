package basic.generic;

import lombok.Data;

@Data
public class GenericClass <T>{

    private T key;

    public GenericClass(T key) {
        this.key = key;
    }
    public T getKey(){
        return key;
    }
    public static <E> void printGeneric(E[] inputArgs){
        for(E element : inputArgs){
            System.out.println(element);
            System.out.println(" ");
        }
    }

}
