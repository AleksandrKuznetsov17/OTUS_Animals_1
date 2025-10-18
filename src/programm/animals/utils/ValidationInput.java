package programm.animals.utils;

import programm.animals.menu.Commands;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ValidationInput {
    private final Scanner scanner;

    public ValidationInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getValidInput(){
        String type;
        boolean rightType = false;
        do {
            System.out.print("Какое животное вы хотите добавить cat / dog / duck : ");
            type = scanner.nextLine().trim().toUpperCase();
            if ("CAT".equals(type) || "DOG".equals(type) || "DUCK".equals(type)) {
                rightType = true;
            } else {
                System.out.println("Неизвестное животное, попробуйте еще раз");
            }
        } while (!rightType);
        return type;
    }

    public int getValidInput(String how, String must, int min, int max) {
        int value = 0;
        boolean isValid = false;
        do {
            System.out.println(how + " (число от " + min + " до " + max + ")" );
            try {
                value = scanner.nextInt();
                if (value >= min && value <= max) {
                    isValid = true;
                }  else {
                    System.out.println(must + " быть в диапазоне от " + min + " до " + max );
                }
            }catch (InputMismatchException e) {
                System.out.println("Вводите только цифры!");
                scanner.nextLine();
            }
        }while (!isValid);
        scanner.nextLine();
        return value;
    }

}
