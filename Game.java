import java.util.*;

public class Game {

    private static final int MAX_ATTEMPTS = 10;
    private static final int CODE_LENGTH = 4;

    private String secretCode;
    private int currentAttempt;
    private boolean gameWon;
    private Scanner scanner;

    public Game() {
        scanner = new Scanner(System.in);
        currentAttempt = 0;
        gameWon = false;
        secretCode = generateSecretCode();
    }

    // Generates a random 4-digit code with unique digits
    private String generateSecretCode() {
        List<Integer> digits = new ArrayList<>();
        for (int i = 0; i <= 9; i++) {
            digits.add(i);
        }
        Collections.shuffle(digits);
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < CODE_LENGTH; i++) {
            code.append(digits.get(i));
        }
        return code.toString();
    }

    // Validates the player's guess
    private boolean validateGuess(String guess) {
        if (guess == null || !guess.matches("\\d{4}")) {
            return false;
        }
        Set<Character> uniqueDigits = new HashSet<>();
        for (char digit : guess.toCharArray()) {
            uniqueDigits.add(digit);
        }
        return uniqueDigits.size() == CODE_LENGTH;
    }

    // Displays digits in their exact correct positions
    private int countCorrectPositions(String guess) {
        int count = 0;
        for (int i = 0; i < CODE_LENGTH; i++) {
            if (secretCode.charAt(i) == guess.charAt(i)) {
                System.out.println("Number " + guess.charAt(i)
                        + " is in the correct position.");
                count++;
            }
        }
        if (count == 0) {
            System.out.println("No digits are in the correct position.");
        }
        return count;
    }

    // Checks whether the player has won
    private boolean isGameWon(int correctPositions) {
        return correctPositions == CODE_LENGTH;
    }

    // Checks whether all attempts are completed
    private boolean isGameOver() {
        return currentAttempt >= MAX_ATTEMPTS || gameWon;
    }

    // Reads and validates player input
    private String getPlayerGuess() {
        System.out.print("Enter your 4-digit guess: ");
        String guess = scanner.nextLine();
        try {
            Integer.parseInt(guess);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Enter numbers only.");
            return "";
        }
        return validateGuess(guess) ? guess : "";
    }

    // Controls the complete game
    public void startGame() {
        System.out.println("===== CODE BREAKER =====");
        System.out.println("Guess the secret 4-digit number.");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts.");

        while (!isGameOver()) {
            System.out.println("\nAttempt " + (currentAttempt + 1)
                    + "/" + MAX_ATTEMPTS);

            String guess = getPlayerGuess();

            if (guess.isEmpty()) {
                System.out.println("Enter 4 unique digits. Try again!");
                continue;
            }

            currentAttempt++;
            int correct = countCorrectPositions(guess);
            gameWon = isGameWon(correct);

            if (gameWon) {
                System.out.println("Congratulations! You cracked the code!");
            }
        }

        if (!gameWon) {
            System.out.println("Game Over! You couldn't crack the code.");
        }

        System.out.println("Secret code: " + secretCode);
        System.out.println("Attempts used: " + currentAttempt);
    }
}