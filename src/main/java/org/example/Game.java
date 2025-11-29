package org.example;

import java.util.Random;
import java.util.Scanner;

public class Game {

    private Scanner scanner = new Scanner(System.in);
    private Random random = new Random();

    private int bestScore = Integer.MAX_VALUE;

    public void start() {

        System.out.println("=== Игра: Угадай число ===");

        while (true) {
            int maxRange = chooseDifficulty();
            playRound(maxRange);

            System.out.print("Сыграть ещё раз? (y/n): ");
            String again = scanner.nextLine().trim().toLowerCase();

            while (!again.equals("y") && !again.equals("n")) {
                System.out.print("Введите y или n: ");
                again = scanner.nextLine().trim().toLowerCase();
            }

            if (again.equals("n")) {
                System.out.println("Спасибо за игру!");
                break;
            }
        }
    }

    private int chooseDifficulty() {
        System.out.println("\nВыберите уровень:");
        System.out.println("1 - Легко (1–50)");
        System.out.println("2 - Средне (1–100)");
        System.out.println("3 - Сложно (1–500)");

        while (true) {
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) return 50;
            if (choice.equals("2")) return 100;
            if (choice.equals("3")) return 500;

            System.out.println("Введите 1, 2 или 3!");
        }
    }

    private void playRound(int maxRange) {
        int answer = random.nextInt(maxRange) + 1;
        int attempts = 0;

        System.out.println("\nЯ загадал число от 1 до " + maxRange);

        while (true) {
            int guess = Input.readInt(scanner, "Ваш вариант: ");
            attempts++;

            if (guess > answer) {
                System.out.println("Слишком большое!");
            } else if (guess < answer) {
                System.out.println("Слишком маленькое!");
            } else {
                System.out.println("🎉 Угадали! Число было: " + answer);
                System.out.println("Попыток: " + attempts);

                if (attempts < bestScore) {
                    bestScore = attempts;
                    System.out.println("Новый рекорд!");
                } else if (bestScore != Integer.MAX_VALUE) {
                    System.out.println("Лучший результат: " + bestScore);
                }
                break;
            }
        }
    }
}
