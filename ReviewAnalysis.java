import java.util.Scanner;

public class ReviewAnalysis {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer review: ");
        String review = sc.nextLine();

        // Character count
        int charCount = review.length();

        // Word count
        String words[] = review.split(" ");
        int wordCount = words.length;

        // Uppercase and lowercase
        String upper = review.toUpperCase();
        String lower = review.toLowerCase();

        // Reverse text
        String reverse = new StringBuilder(review).reverse().toString();

        // Palindrome check
        String clean = review.replaceAll("\\s+", "").toLowerCase();
        String revClean = new StringBuilder(clean).reverse().toString();

        boolean isPalindrome = clean.equals(revClean);

        System.out.println("\nCharacter Count: " + charCount);
        System.out.println("Word Count: " + wordCount);
        System.out.println("Uppercase: " + upper);
        System.out.println("Lowercase: " + lower);
        System.out.println("Reversed Text: " + reverse);
        System.out.println("Palindrome: " + isPalindrome);

        sc.close();
    }
}
