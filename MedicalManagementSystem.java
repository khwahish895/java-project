import java.util.ArrayList;
import java.util.Scanner;

class Patient {
    String name; int age;
    public Patient(String name, int age) { this.name = name; this.age = age; }
}

class Doctor {
    String name; String specialty;
    public Doctor(String name, String specialty) { this.name = name; this.specialty = specialty; }
}

public class MedicalManagementSystem {
    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Medical Management System ---");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Show Patients");
            System.out.println("4. Show Doctors");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch(choice){
                case 1 -> {
                    System.out.print("Enter Patient Name: "); String pname = sc.nextLine();
                    System.out.print("Enter Age: "); int page = sc.nextInt();
                    patients.add(new Patient(pname, page));
                    System.out.println("Patient Added!");
                }
                case 2 -> {
                    System.out.print("Enter Doctor Name: "); String dname = sc.nextLine();
                    System.out.print("Enter Specialty: "); String spec = sc.nextLine();
                    doctors.add(new Doctor(dname, spec));
                    System.out.println("Doctor Added!");
                }
                case 3 -> {
                    System.out.println("--- Patients List ---");
                    for(Patient p : patients) System.out.println(p.name + ", Age: " + p.age);
                }
                case 4 -> {
                    System.out.println("--- Doctors List ---");
                    for(Doctor d : doctors) System.out.println(d.name + ", Specialty: " + d.specialty);
                }
                case 5 -> System.out.println("Exiting System...");
                default -> System.out.println("Invalid Choice!");
            }

        } while(choice != 5);
        sc.close();
    }
}
