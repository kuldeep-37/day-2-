import java.util.Scanner;

public class MiddleDigitOfThreeDigitNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = Math.abs(scanner.nextInt());
        scanner.close();

        int middleDigit = (number / 10) % 10;
        System.out.println("Middle digit: " + middleDigit);
    }
}
