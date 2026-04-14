import java.util.Scanner;

public class IndirectPalindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the phrase to check: ");
        String phrase = input.nextLine().toLowerCase();


        System.out.print(phrase);

        if (isPalindrome(phrase)) {
            System.out.println("This phrase is Palindrome");
        } else {
            System.out.println("This phrase is not Palindrome");
        }

    }
    public static boolean isPalindrome(String phrase) {
        return checkCharacters(phrase);
    }

    public static boolean checkCharacters(String phrase){
        if (phrase.length() <= 1) {

            return true;
        }
        if (phrase.charAt(0) != phrase.charAt(phrase.length() - 1)) {
            return false;
        }else{
            return isPalindrome(phrase.substring(1,phrase.length()-1));
        }
    }
}

/*
What is the difference between direct and indirect recursion?
Direct recursion -> calls himself
indirect recursion -> calls other methods in between.


 */