import java.util.Scanner;

public class PerfectNumber {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter a positive integer: ");
            int number = scanner.nextInt();

            if (number <= 0) {
                throw new IllegalArgumentException("Number must be positive.");
            }

            int sum = 0;

            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    sum += i;
                }
            }

            if (sum == number) {
                System.out.println(number + " is a Perfect Number.");
            } else {
                System.out.println(number + " is NOT a Perfect Number.");
            }

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter a positive integer.");
        }

        scanner.close();
    }
}