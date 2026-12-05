import java.util.Scanner;

public class CubeOfNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long number = scanner.nextLong();
        scanner.close();
        System.out.println("Cube: " + (number * number * number));
    }
}
