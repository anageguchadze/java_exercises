import java.util.Scanner;

public class ExceptionsTest {
    public static void main(String[] args) {
        int position = 4;
        try {
            int[] numbers = {2, 54, 6};
            System.out.println(numbers[position]);
        } catch (Exception e) {
            System.out.println("There is no position " + position);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int a = scanner.nextInt();

        System.out.println("Enter second number: ");
        int b = scanner.nextInt();

        try {
            System.out.println(a / b);
        } catch (Exception e) {
            System.out.println("Division by zero is not allowed.");
        } finally {
            System.out.println("This part of the code will always be executed.");
        }
    }
}