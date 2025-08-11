package basic.generic;

import java.util.ArrayList;
import java.util.List;

public class GenericDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList();
        list.add(new Integer(1));
//        list.add(new String("hello"));
        for(Object o : list){
            Integer i = (Integer)o;
            System.out.println(i);
        }
    }
}
