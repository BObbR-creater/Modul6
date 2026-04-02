package Middle.Kameshki;

import java.util.Random;
import java.util.Scanner;

public class Game {
    public Scanner scanner;
    public Random random;
    public int max;
    public int min;
    public int randomNum;
    public Player player;
    public int countNum;
    public boolean tr;


    public Game() {
        this.scanner = new Scanner(System.in);
        this.random = new Random();
        this.max = 100;
        this.min = 1;
        this.player = new Player();
        this.countNum = 0;
        this.tr = true;

    }

    public void sout() {
        System.out.println("Правила следующие: играют 2 игрока, компьютер загадывает число от 1 до 100.");
        System.out.println("Каждый игрок вводит с клавиатуры число, а компьютер суммирует числа игроков.");
        System.out.println("Если игрок загадал число и оно в сумме дало больше, чем загадал компьютер, то этот игрок проиграл.");
        System.out.println(" ");
    }

    public void rNum() {
        randomNum = random.nextInt(max) + min;

    }

    public void movePlayers() {
        System.out.println(player.player1 + " твой ход: ");
        int numPlayers1 = scanner.nextInt();

        System.out.println(player.player2 + " твой ход: ");
        int numPlayers2 = scanner.nextInt();

        countNum += numPlayers1 + numPlayers2;


        if (numPlayers1 > randomNum) {
            System.out.println(player.player1 + " ты проиграл(а)");
            System.out.println(player.player2 + " ты выйграл(а)!");
            System.out.println("Было загадано число - " + randomNum);
            tr = false;
            return;
        } else if (randomNum < numPlayers2) {
            System.out.println(player.player1 + " ты выйграл(а)!");
            System.out.println(player.player2 + " ты проиграл(а)");
            System.out.println("Было загадано число - " + randomNum);
            tr = false;
            return;
        } else if (numPlayers1 == randomNum) {
            System.out.println(player.player1 + " ты угадал число!");
            tr = false;
            return;
        } else if (numPlayers2 == randomNum) {
            System.out.println(player.player2 + " ты угадал число!");
            tr = false;
        } else if (countNum > randomNum) {
            if (numPlayers1 > numPlayers2) {
                System.out.println(player.player1 + " ты проиграл(а)");
                System.out.println(player.player2 + " ты выйграл(а)!");
                System.out.println("Было загадано число - " + randomNum);
            } else if (numPlayers2 > numPlayers1) {
                System.out.println(player.player1 + " ты выйграл(а)!");
                System.out.println(player.player2 + " ты проиграл(а)");
                System.out.println("Было загадано число - " + randomNum);
            } else {
                System.out.println("Ничья!");
                System.out.println("Было загадано число - " + randomNum);
            }
            tr = false;
            return;
        }
        System.out.println("Пока никто не проиграл! Накопленная сумма - " + countNum + "/" + " 100" );
        tr = true;
    }

    public void checkWinner() {
        while (tr == true) {
            movePlayers();
        }

    }

    public void start() {
        player.start();
        countNum = 0;
        sout();
        rNum();
        checkWinner();
    }
}
