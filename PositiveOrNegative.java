import java.util.Scanner;

public class PositiveOrNegative {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        scanner.close();

        if (number == 0) {
            System.out.println("ZERO");
    }
    else {
            String result = (number > 0) ? "Positive" : "Negative";
            System.out.println(result);
        }

}
}
