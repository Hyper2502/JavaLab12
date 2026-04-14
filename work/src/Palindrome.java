import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the phrase to check: ");
        String phrase = input.nextLine().toLowerCase();

        phrase = phrase.replaceAll("[^a-z]", "");

        System.out.print(phrase);

        if (isPalindrome(phrase)) {
            System.out.println("This phrase is Palindrome");
        } else {
            System.out.println("This phrase is not Palindrome");
        }

    }
    public static boolean isPalindrome(String phrase) {
        if (phrase.length() <= 1) {
            return true;
        }
        if (phrase.charAt(0) != phrase.charAt(phrase.length() - 1)) {
            return false;
        }
        return isPalindrome(phrase.substring(1, phrase.length() - 1));
    }
}