package org.example;
import java.util.Random;
import java.util.Scanner;

public class prac4 {
    private static final int MIN = 1;
    private static final int MAX = 100;
    private static final int MAX_ATTEMPTS = 10;

    enum Outcome { LOW, HIGH, CORRECT, OUT_OF_BOUNDS, NO_ATTEMPTS_LEFT }

    public static boolean isInRange(int guess) {
        return guess >= MIN && guess <= MAX;
    }

    public static Outcome evaluateGuess(int target, int guess) {
        if (!isInRange(guess)) return Outcome.OUT_OF_BOUNDS;
        if (guess < target) return Outcome.LOW;
        if (guess > target) return Outcome.HIGH;
        return Outcome.CORRECT;
    }

    static class GameSession {
        private final int target;
        private int attemptsUsed = 0;
        private boolean over = false;

        GameSession(int target) {
            this.target = target;
        }

        public int getRemainingAttempts() {
            return MAX_ATTEMPTS - attemptsUsed;
        }

        public boolean isOver() {
            return over;
        }

        public int getTarget() {
            return target;
        }

        public Outcome guess(int userGuess) {
            if (over) return Outcome.NO_ATTEMPTS_LEFT;
            if (attemptsUsed >= MAX_ATTEMPTS) {
                over = true;
                return Outcome.NO_ATTEMPTS_LEFT;
            }
            Outcome outcome = evaluateGuess(target, userGuess);
            attemptsUsed++;
            if (outcome == Outcome.CORRECT || attemptsUsed >= MAX_ATTEMPTS) {
                over = true;
            }
            return outcome;
        }
    }

    public static void main(String[] args) {
        runSelfTests();
        Scanner scanner = new Scanner(System.in);
        int target = new Random().nextInt(MAX - MIN + 1) + MIN;
        GameSession session = new GameSession(target);

        System.out.println("\n=== Simple Guessing Game ===");
        System.out.println("Guess the number between " + MIN + " and " + MAX + ".");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts. Type 'quit' to exit.");

        while (!session.isOver()) {
            System.out.print("Enter your guess: ");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("quit")) {
                System.out.println("You quit. The number was: " + session.getTarget());
                return;
            }

            int guess;
            try {
                guess = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input (not a number). Try again.");
                continue;
            }

            Outcome outcome = session.guess(guess);
            switch (outcome) {
                case OUT_OF_BOUNDS:
                    System.out.println("Out of bounds! Must be between " + MIN + " and " + MAX + ".");
                    break;
                case LOW:
                    System.out.println("Too LOW. Attempts left: " + session.getRemainingAttempts());
                    break;
                case HIGH:
                    System.out.println("Too HIGH. Attempts left: " + session.getRemainingAttempts());
                    break;
                case CORRECT:
                    System.out.println("🎉 Correct! You guessed it in " +
                            (MAX_ATTEMPTS - session.getRemainingAttempts()) + " attempt(s).");
                    break;
                case NO_ATTEMPTS_LEFT:
                    System.out.println("No attempts left. The number was: " + session.getTarget());
                    break;
            }
        }
    }

    private static void runSelfTests() {
        System.out.println("Running quick self-tests...");
        assert evaluateGuess(50, 25) == Outcome.LOW : "EC1 failed";
        assert evaluateGuess(50, 75) == Outcome.HIGH : "EC2 failed";
        assert evaluateGuess(42, 42) == Outcome.CORRECT : "EC3 failed";
        assert evaluateGuess(50, 0) == Outcome.OUT_OF_BOUNDS : "EC4 failed";
        assert evaluateGuess(50, 101) == Outcome.OUT_OF_BOUNDS : "EC5 failed";
        assert evaluateGuess(2, 1) == Outcome.LOW : "BVA min failed";
        assert evaluateGuess(2, 0) == Outcome.OUT_OF_BOUNDS : "BVA below min failed";
        assert evaluateGuess(99, 100) == Outcome.HIGH : "BVA max failed";
        assert evaluateGuess(99, 101) == Outcome.OUT_OF_BOUNDS : "BVA above max failed";
        System.out.println("All self-tests passed!");
    }
}
