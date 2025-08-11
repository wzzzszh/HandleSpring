package basic.generic;

import java.awt.*;
import java.util.Random;

public class  RobotFactory implements GenericIFactory<String, Integer> {
    private String[] names = {"R2D2","C3PO","R2A6"};
    private Integer[] numbers = {1,2,3};

    @Override
    public String nextObject() {
        Random rand = new Random();
        return names[rand.nextInt(names.length)];
    }

    @Override
    public Integer nextNumber() {
        Random rand = new Random();
        return numbers[rand.nextInt(numbers.length)];
    }
    public static void main(String[] args) {
        GenericIFactory<String,Integer> factory = new RobotFactory();
        System.out.println("机器人型号为"+factory.nextObject());
        System.out.println("战斗力是"+factory.nextNumber());
    }
}
