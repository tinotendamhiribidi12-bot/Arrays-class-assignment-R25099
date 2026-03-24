import java.util.Random;
import java.util.Scanner;
class LotteryApplication {

    private int[] lotteryNumbers;

    // Generation of random numbers by the constructor
    public LotteryApplication() {
        lotteryNumbers = new int[5];
        Random randomGen = new Random();

        for (int i = 0; i < lotteryNumbers.length; i++) {
            lotteryNumbers[i] = randomGen.nextInt(10); // values 0–9
        }
    }

    // Returning a copy of the lottery numbers
    public int[] getLotteryNumbers() {
        int[] copy = new int[lotteryNumbers.length];
        for (int i = 0; i < lotteryNumbers.length; i++) {
            copy[i] = lotteryNumbers[i];
        }
        return copy;
    }

    // Comparison of user input with lottery numbers
    public int countMatches(int[] userNumbers) {
        int matches = 0;

        for (int i = 0; i < lotteryNumbers.length; i++) {
            if (lotteryNumbers[i] == userNumbers[i]) {
                matches++;
            }
        }
        return matches;
    }
}

public class LotteryAppRunner {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        LotteryApplication lottery = new LotteryApplication();

        int[] userInput = new int[5];

        System.out.println("Lottery Application");
        System.out.println("Please enter 5 numbers between 0 and 9:");

        for (int i = 0; i < userInput.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            userInput[i] = scanner.nextInt();
        }

        int matchCount = lottery.countMatches(userInput);
        int[] generatedNumbers = lottery.getLotteryNumbers();

        System.out.println("\nLottery Numbers:");
        for (int num : generatedNumbers) {
            System.out.print(num + " ");
        }

        System.out.println("\nMatched Digits: " + matchCount);

        if (matchCount == 5) {
            System.out.println("Congratulations! You won the GRAND PRIZE!");
        } else {
            System.out.println("Not a full match, better luck next time!");
        }
    }
}