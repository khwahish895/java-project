import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class SeatingArrangement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<String> students = new ArrayList<>();

        for(int i=0;i<n;i++){
            System.out.print("Enter student " + (i+1) + " name: ");
            students.add(sc.nextLine());
        }

        Collections.shuffle(students); // Randomly shuffle students

        System.out.println("\n--- Seating Arrangement ---");
        for(int i=0;i<students.size();i++){
            System.out.println("Seat " + (i+1) + ": " + students.get(i));
        }

        sc.close();
    }
}
