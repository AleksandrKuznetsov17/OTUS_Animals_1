package programm.animals.birds;

import programm.animals.AbAnimal;

public class Duck extends AbAnimal implements Fly{

    public Duck(String name, int age, String color, int weight) {
        super(name, color, age, weight);
    }


    @Override
    public void say(){
        System.out.println("Quack, quack!");
    }

    @Override
    public void fly() {
        System.out.println("Я летаю!");
    }
}
