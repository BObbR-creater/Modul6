package Middle.Palochki;

import java.util.Scanner;
import java.util.Random;

public class Game {
    public static final int initialSticks = 20;
    public static final int min = 1;
    public static final int max = 3;

    public char[] sticks;
    public int sticksCount;
    public Scanner scanner;
    public Random random;
    public int remove;

    public Game() {
        this.random = new Random();
        this.scanner = new Scanner(System.in);
        this.sticks = new char[initialSticks];
        this.sticksCount = initialSticks;

    }

    public void field() {
        for (int i = 0; i < initialSticks; i++) {
            sticks[i] = '|';
        }
    }

    public void name(Scanner scanner) {
        System.out.println("Как тебя зовут? ");
        String name = scanner.nextLine();
        System.out.println("Привет " + name);
        System.out.println(" ");
    }

    public void sout() {
        System.out.println("Игра палочки! ");
        System.out.println(" ");
    }

    public void conclusion() {
        System.out.println("Вот палочки для игры: ");

        for (int i = 0; i < sticks.length; i++) {
            System.out.print(sticks[i]);
        }
        System.out.println(" ");
        System.out.println("Всего " + sticks.length + " палочек");
        System.out.println("По очереди ты и компьютер должны снимать 1, 2 или 3 палочки.");
        System.out.println("Победителем считается тот, кто оставил своему оппоненту одну палочку. ");
    }

    public void movePlayer(Scanner scanner) {
        int remove = 0;
        System.out.println("Твой ход первый! ");
        System.out.println("Выбери кол-во палочек, от 1 до 3: ");
        remove = scanner.nextInt();

        if (remove > max) {
            System.out.println("Слишком много! Введи заново: ");
            System.out.println("Выбери кол-во палочек, от 1 до 3: ");
            remove = scanner.nextInt();
        } else if (remove < min) {
            System.out.println("Слишком мало! Введи заново: ");
            System.out.println("Выбери кол-во палочек, от 1 до 3: ");
            remove = scanner.nextInt();

        }

        sticksCount -= remove;
        System.out.println("Осталось всего - " + sticksCount + " палочек");


        for (int i = 0; i < sticksCount; i++) {
            System.out.print(sticks[i] = '|');
        }
        System.out.println(" ");

    }

    public void movePc(Random random) {
        int num = random.nextInt(max) + min;
        System.out.println("Компьютер убрал " + num + " знак(а)");
        sticksCount -= num;


        for (int i = 0; i < sticksCount; i++) {
            System.out.print(sticks[i] = '|');
        }
        System.out.println(" ");
        System.out.println("Осталось всего - " + sticksCount + " палочек");
        System.out.println(" ");
    }


    public void checkWinner() {
        boolean playerTurn = true;

        while (sticksCount > 1) {
            if (playerTurn) {
                movePlayer(scanner);
            } else {
                movePc(random);
            }
            playerTurn = !playerTurn;

        }

        if (sticksCount == 1){
            if (playerTurn){
                System.out.println("Ты проиграл! ");
            }else {
                System.out.println("Ты выйграл! ");
            }
        }
    }


    public void start() {
        field();
        name(scanner);
        sout();
        conclusion();
        checkWinner();
    }

}
