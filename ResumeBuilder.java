import java.util.Scanner;

public class ResumeBuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter Skills (comma-separated): ");
        String skills = sc.nextLine();
        System.out.print("Enter Experience (years): ");
        String exp = sc.nextLine();

        System.out.println("\n----- Resume -----");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Skills: " + skills);
        System.out.println("Experience: " + exp + " years");

        sc.close();
    }
}
