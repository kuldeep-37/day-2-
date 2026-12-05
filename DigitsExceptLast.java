import java.util.Scanner;

public class DigitsExceptLast {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        scanner.close();

        System.out.println("Digits except the last: " + (number / 10));
    }
}
