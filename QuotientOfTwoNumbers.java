import java.util.Scanner;

public class QuotientOfTwoNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double dividend = scanner.nextDouble();
        double divisor = scanner.nextDouble();
        scanner.close();

        if (divisor == 0) {
            System.out.println("Cannot divide by zero.");
        } else {
            System.out.println("Quotient: " + (dividend / divisor));
        }
    }
}
