package Middle.Kameshki;

import java.util.Random;
import java.util.Scanner;

public class Player {
    public String player1;
    public String name1;

    public String player2;
    public String name2;

    public Scanner scanner;
    public Random random;

    public  Player() {
        this.player1 = name1;
        this.player2 = name2;
        this.random = new Random();
        this.scanner = new Scanner(System.in);
    }
    public void name (Scanner scanner) {
        System.out.println("Первый игрок введи своё имя: ");
        player1 = scanner.nextLine();

        System.out.println("Второй игрок введи своё имя: ");
        player2 = scanner.nextLine();

        System.out.println("Итак, " + player1 + " твой соперник - " + player2 + ", удачи вам обоим! ");
    }

public void victoryCountry () {

}


    public void start () {
        name(scanner);
    }
}
