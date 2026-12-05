import java.util.Scanner;

public class SquareOfNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long number = scanner.nextLong();
        scanner.close();

        System.out.println("Square: " + (number * number));
    }
}
