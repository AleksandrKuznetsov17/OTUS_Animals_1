package programm.animals.pets;

import programm.animals.AbAnimal;

public class Dog extends AbAnimal {

    public Dog(String name, String color, int age, int weight) {
        super(name, color, age, weight);
    }

    @Override
    public void say() {
        System.out.println("Woof!");
    }
}
