import java.util.Scanner;

public class WordCountTool {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your text:");
        String text = sc.nextLine();

        // Count words
        String[] words = text.trim().split("\\s+"); // split by space
        int wordCount = words.length;

        // Count characters (excluding spaces)
        int charCount = text.replaceAll("\\s", "").length();

        System.out.println("\n--- Word Count Result ---");
        System.out.println("Total Words: " + wordCount);
        System.out.println("Total Characters (excluding spaces): " + charCount);

        sc.close();
    }
}
