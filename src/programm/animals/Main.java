package programm.animals;

import programm.animals.factory.AnimalFactory;
import programm.animals.menu.Commands;
import programm.animals.utils.ValidationInput;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
   public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ValidationInput validationInput = new ValidationInput(scanner);

        List<AbAnimal> animals = new ArrayList<>();

        System.out.print("Введите команду add / list / quit : ");

        while (true) {

            String input = scanner.nextLine();
            Commands command = Commands.fromInput(input);

            if (command == null) {
                System.out.print("Неверная команда: ");
                continue;
            }

            switch (command) {
                case ADD:
                    String type = validationInput.getValidInput();
                    System.out.println("Как зовут животное?");
                    String name = scanner.nextLine().trim();

                    int age = validationInput.getValidInput("Сколько ему лет?", "Возраст должен быть", 0, 20);

                    int weight = validationInput.getValidInput("Сколько оно весит?", "Вес должен быть", 0, 10);

                    System.out.println("Какого цвета животное?");
                    String color = scanner.nextLine().trim().toUpperCase();

                    try {
                        AbAnimal newAnimal = AnimalFactory.create(type, name, age, color, weight);
                        animals.add(newAnimal);
                        newAnimal.say();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    System.out.print("Введите команду Add / List / Quit : ");
                    break;

                case LIST:
                    if (animals.isEmpty()) {
                        System.out.print("Список пуст, добавьте животное Add / Quit : ");
                    } else {
                        for (AbAnimal animal: animals) {
                            System.out.println(animal.toString());
                        }
                        System.out.print("Введите команду Add / List / Quit : ");
                    }
                    break;

                case QUIT:
                    System.out.println("Выход");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Неверная команда");
            }
        }
    }
}