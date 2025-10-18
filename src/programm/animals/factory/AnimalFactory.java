package programm.animals.factory;

import programm.animals.AbAnimal;
import programm.animals.birds.Duck;
import programm.animals.pets.Cat;
import programm.animals.pets.Dog;

public class AnimalFactory extends AbAnimal{

    public AnimalFactory(String name, String color, int age, int weight) {
        super(name, color, age, weight);
    }

    public static AbAnimal create(String type, String name, int age, String color, int weight) {

        return switch (type) {
            case "CAT" -> new Cat(name, color, age, weight);
            case "DOG" -> new Dog(name, color, age, weight);
            case "DUCK" -> new Duck(name, age, color, weight);
            default -> throw new IllegalArgumentException("Нету такого животного: " + type);
        };
    }
}
