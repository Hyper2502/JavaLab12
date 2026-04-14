import java.util.Scanner;

public class PascalTriangle {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(pascal(i, j) + " ");
            }
            System.out.println();
        }
    }

    public static int pascal(int row, int col) {
        // Base case: edges are always 1
        if (col == 0 || col == row) {
            return 1;
        }

        // Recursive case
        return pascal(row - 1, col - 1) + pascal(row - 1, col);
    }
}