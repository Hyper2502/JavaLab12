import java.util.Scanner;

public class AddingRecursively {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int low, high;

        System.out.print("Enter the first integer: ");
        low = input.nextInt();

        System.out.print("Enter the second integer: ");
        high = input.nextInt();

        // Ensure second number is larger
        while (high <= low) {
            System.out.println("Second integer must be greater than the first.");
            System.out.print("Enter the second integer again: ");
            high = input.nextInt();
        }

        int result = sum(low, high);

        System.out.println("The sum is: " + result);
    }

    public static int sum(int low, int high) {
        // Base case
        if (high == low) {
            return low;
        }

        // Recursive case
        return high + sum(low, high - 1);
    }
}