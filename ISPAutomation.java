import java.util.ArrayList;
import java.util.Scanner;

class Customer {
    String name;
    String plan;
    int bill;

    public Customer(String name, String plan, int bill) {
        this.name = name;
        this.plan = plan;
        this.bill = bill;
    }
}

public class ISPAutomation {
    static ArrayList<Customer> customers = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- ISP Automation System ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Show Customers");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch(choice) {
                case 1 -> {
                    System.out.print("Enter Customer Name: "); String name = sc.nextLine();
                    System.out.print("Enter Plan (Basic/Premium): "); String plan = sc.nextLine();
                    int bill = plan.equalsIgnoreCase("Premium") ? 1000 : 500;
                    customers.add(new Customer(name, plan, bill));
                    System.out.println("Customer Added! Monthly Bill: ₹" + bill);
                }
                case 2 -> {
                    System.out.println("--- Customers List ---");
                    for(Customer c : customers) {
                        System.out.println("Name: " + c.name + ", Plan: " + c.plan + ", Bill: ₹" + c.bill);
                    }
                }
                case 3 -> System.out.println("Exiting System...");
                default -> System.out.println("Invalid Choice!");
            }

        } while(choice != 3);

        sc.close();
    }
}
