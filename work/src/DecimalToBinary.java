
import java.util.Scanner;

public class DecimalToBinary {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number;

        while (true) {
            System.out.print("Enter a decimal number (0 to exit): ");
            number = input.nextInt();

            if (number == 0) break;

            String binary = Integer.toBinaryString(number);
            System.out.println("Binary: " + binary);
        }
        input.close();
        System.out.println("Program exited.");
    }
}

/*

What is the Output?
/usr/java/default/bin/java -javaagent:/home/jsalazar/Desktop/idea-IU-253.29346.240/lib/idea_rt.jar=34695 -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath /home/jsalazar/IdeaProjects/JavaLab12/out/production/work DecimalToBinary
Enter a decimal number (0 to exit): 1000000
Binary: 11110100001001000000
Enter a decimal number (0 to exit): 10000000
Binary: 100110001001011010000000
Enter a decimal number (0 to exit): 100000000
Binary: 101111101011110000100000000
Enter a decimal number (0 to exit): 1000000000
Binary: 111011100110101100101000000000
Enter a decimal number (0 to exit): 10000000000
Exception in thread "main" java.util.InputMismatchException: For input string: "10000000000"
	at java.base/java.util.Scanner.nextInt(Scanner.java:2303)
	at java.base/java.util.Scanner.nextInt(Scanner.java:2251)
	at DecimalToBinary.main(DecimalToBinary.java:12)

Process finished with exit code 1

What is the maximum integer value you can convert to binary with this code?
Like around 10000000
How can you extend the program to handle larger values using the same recursive approach?
What can i do is if i find that user is approaching to the binary what could i do is to split
the number to two parts.. with the remaining of both.. and then use like a variable to count if the
binary is related with number he has previously put before.

What are the advantages and disadvantages of using recursion?
One of the advantages that i wouldnt be necessary to create other methods or even using loops for certain tasks
and the main disadvantages is that if you dont put a condition to break the loop then the loop will continue and continue
without stoping until it consumes all the ram.

 */