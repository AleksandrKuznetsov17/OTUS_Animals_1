package programm.animals.pets;

import programm.animals.AbAnimal;

public class Cat extends AbAnimal {

    public Cat(String name, String color, int age, int weight) {
        super(name, color, age, weight);
    }

    @Override
    public void say() {
        System.out.println("Меu!");;
    }
}
