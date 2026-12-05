import java.util.Scanner;

public class GreatestOfThreeNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int firstNumber = scanner.nextInt();
        int secondNumber = scanner.nextInt();
        int thirdNumber = scanner.nextInt();
        scanner.close();

        int greatestNumber = Math.max(firstNumber, Math.max(secondNumber, thirdNumber));
        System.out.println("Greatest number: " + greatestNumber);
    }
}
