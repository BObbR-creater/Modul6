package Middle.KrestikiNoliki;

import java.util.Random;
import java.util.Scanner;

public class Game {
    Scanner scanner = new Scanner(System.in);
    Random random = new Random();

    public char[][] field = {
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
    };

public Game (){
    this.scanner = new Scanner(System.in);
    this.random = new Random();
}
    public void SizeOfField() {
        System.out.println("Вот поле с игрой:");
        System.out.println();
        for (int i = 0; i < field.length; i++) {
            for (int a = 0; a < field[i].length; a++) {
                System.out.print(" ");
                System.out.print(field[i][a]);
            }
            System.out.println();
        }
        System.out.println();
    }

    public int movePlayer(Scanner scanner) {
        System.out.println("Ведите номер ячейки: ");
        int playerNum = scanner.nextInt();

        int row = (playerNum - 1) / 3;
        int column = (playerNum - 1) % 3;
        if (field[row][column] == 'X' || field[row][column] == 'Y') {
            System.out.println("Эта ячейка уже занята! Попробуйте другую.");
            return movePlayer(scanner);
        }
        field[row][column] = 'X';
        System.out.println("(Примечание: X = ваша ячейка, Y = ячейка компьютера)");

        for (int i = 0; i < field.length; i++) {
            for (int a = 0; a < field[i].length; a++) {
                System.out.print(" ");
                System.out.print(field[i][a]);
            }
            System.out.println();
        }
        return playerNum;
    }


    public void movePc(int num) {
        Random random = new Random();
        int randomNum = random.nextInt(9) + 1;

        if (randomNum == num) {
            randomNum = random.nextInt(9) + 1;

        }
        int row = (randomNum - 1) / 3;
        int column = (randomNum - 1) % 3;
        field[row][column] = 'Y';

        for (int i = 0; i < field.length; i++) {
            for (int a = 0; a < field[i].length; a++) {
                System.out.print(" ");
                System.out.print(field[i][a]);
            }
            System.out.println();
        }
    }


    public boolean checkWinner(char symbol) {

        for (int i = 0; i < 3; i++) {
            if (field[i][0] == symbol && field[i][1] == symbol && field[i][2] == symbol) {
                return true;
            }
        }
        for (int a = 0; a < 3; a++) {
            if (field[0][a] == symbol && field[1][a] == symbol && field[2][a] == symbol) {
                return true;
            }
        }

        if (field[0][0] == symbol && field[1][1] == symbol && field[2][2] == symbol) {
            return true;
        }
        if (field[0][2] == symbol && field[1][1] == symbol && field[2][0] == symbol) {
            return true;

        }
        return false;
    }


    public void start() {
        Player people = new Player();
        people.name(scanner);


        while (true) {
            SizeOfField();

            int num = movePlayer(scanner);
            if (checkWinner('X')) {
                System.out.println("Игрок победил!");
                break;
            }

            movePc(num);
            if (checkWinner('Y')) {
                System.out.println("Компьютер победил!");
                break;
            }
        }
    }
}




