import java.util.Scanner;

public class RemainderOfTwoNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int dividend = scanner.nextInt();
        int divisor = scanner.nextInt();
        scanner.close();

        if (divisor == 0) {
            System.out.println("Cannot divide by zero.");
        } else {
            System.out.println("Remainder: " + (dividend % divisor));
        }
    }
}
