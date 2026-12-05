import java.util.Scanner;

public class SumOfFirstAndLastDigit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = Math.abs(scanner.nextInt());
        scanner.close();

        int firstDigit = number / 100;
        int lastDigit = number % 10;

        System.out.println("Sum of first and last digit: " + (firstDigit + lastDigit));
    }
}
