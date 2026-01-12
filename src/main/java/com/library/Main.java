package com.library;

import java.util.Random;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        guessingNumberGame();
    }


    public static void guessingNumberGame() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        final int MAX_ATTEMPTS = 10;
        final int MIN_RANGE = 1;
        final int MAX_RANGE = 100;

        int randomNum = random.nextInt(MIN_RANGE, MAX_RANGE + 1);
        int attempts = 0;
        boolean hasWon = false;

        System.out.println("Welcome! Guess the number between " + MIN_RANGE + " and " + MAX_RANGE);

        while (attempts < MAX_ATTEMPTS) {

            System.out.println("Attempt " + (attempts + 1) + " of " + MAX_ATTEMPTS + ". Enter your guess: ");

            try {
                int numGuess = scanner.nextInt();
                attempts++;

                if (numGuess == randomNum) {
                    System.out.println("Correct! The random number was: " + randomNum);
                    hasWon = true;
                    break;
                } else if (numGuess > randomNum) {
                    System.out.println("Too High! Try again");
                } else if (numGuess < randomNum) {
                    System.out.println("Too Low! Try again");
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next();
            }
        }

        if (!hasWon) {
            System.out.println("--------------------------------");
            System.out.println("Game Over! You ran out of attempts.");
            System.out.println("The number was: " + randomNum);
        }


        scanner.close();
    }
}
