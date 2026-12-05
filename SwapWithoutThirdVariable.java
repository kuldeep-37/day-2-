import java.util.Scanner;

public class SwapWithoutThirdVariable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int firstNumber = scanner.nextInt();
        int secondNumber = scanner.nextInt();
        scanner.close();

        firstNumber ^= secondNumber;
        secondNumber ^= firstNumber;
        firstNumber ^= secondNumber;

        System.out.println("First number: " + firstNumber);
        System.out.println("Second number: " + secondNumber);
    }
}
