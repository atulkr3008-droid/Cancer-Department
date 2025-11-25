import java.util.ArrayList;
import java.util.Scanner;


class Patient {
    private String id;
    private String name;
    private int age;
    private String cancerType;

    public Patient(String id, String name, int age, String cancerType) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.cancerType = cancerType;
    }  

    public String getId() {
        return id;
        
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCancerType() {
        return cancerType;
    }

    @Override
    public String toString() {
        return "Patient ID: " + id + ", Name: " + name + ", Age: " + age + ", Cancer Type: " + cancerType;
    }
}

public class CancerDepartment {
    private static ArrayList<Patient> patients = new ArrayList<>();
    
    public static void addPatient(String id, String name, int age, String cancerType) {
        patients.add(new Patient(id, name, age, cancerType));
    }

    public static void displayPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients found.");
        } else {
            for (Patient p : patients) {
                System.out.println(p);
            }
        }
    }

    public static void searchPatient(String id) {
        for (Patient p : patients) {
            if (p.getId().equals(id)) {
                System.out.println("Patient found: " + p);
                return;
            }
        }
        System.out.println("Patient with ID " + id + " not found.");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nCancer Department Management System");
            System.out.println("1. Add Patient");
            System.out.println("2. Display Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    System.out.print("Enter Cancer Type: ");
                    String cancerType = scanner.nextLine();
                    addPatient(id, name, age, cancerType);
                    System.out.println("Patient added successfully!");
                    break;
                case 2:
                    displayPatients();
                    break;
                case 3:
                    System.out.print("Enter Patient ID to search: ");
                    String searchId = scanner.nextLine();
                    searchPatient(searchId);
                    break;
                case 4:
                    System.out.println("Exiting system...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}