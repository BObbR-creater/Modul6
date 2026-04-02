package Middle.KrestikiNoliki;

import java.util.Scanner;

public class Player {
    public void name(Scanner scanner) {
        System.out.println("Введите своё имя: ");
        String name = scanner.nextLine();
        System.out.println("Привет " + name + "!");
    }
}

