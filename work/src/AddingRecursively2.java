import java.util.Scanner;

public class AddingRecursively2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first integer: ");
        int num1 = input.nextInt();

        System.out.print("Enter the second integer: ");
        int num2 = input.nextInt();

        // Automatically determine low and high
        int low = Math.min(num1, num2);
        int high = Math.max(num1, num2);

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