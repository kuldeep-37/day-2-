import java.util.Scanner;

public class SwapUsingThirdVariable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int firstNumber = scanner.nextInt();
        int secondNumber = scanner.nextInt();
        scanner.close();

        int temporaryNumber = firstNumber;
        firstNumber = secondNumber;
        secondNumber = temporaryNumber;

        System.out.println("First number: " + firstNumber);
        System.out.println("Second number: " + secondNumber);
    }
}
