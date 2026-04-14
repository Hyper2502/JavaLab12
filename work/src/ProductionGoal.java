import java.util.Scanner;

public class ProductionGoal {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter production goal: ");
        double goal = input.nextDouble();

        double currentProduction = 1000;
        double growthRate = 0.06;

        if (goal <= currentProduction) {
            System.out.println("Goal has already been met.");
        } else {
            int months = calculateMonths(0, currentProduction, growthRate, goal);
            System.out.println("Goal will be met in " + months + " month(s).");
        }
    }

    public static int calculateMonths(int month, double currentProduction, double rate, double goal) {
        // Base case
        if (currentProduction >= goal) {
            return month;
        }

        // Recursive case
        double newProduction = currentProduction * (1 + rate);

        return calculateMonths(month + 1, newProduction, rate, goal);
    }
}