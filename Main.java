import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Patient> patients = new ArrayList<>();

        while (true) {
            System.out.println("\n==== Patient Triage Classification System ====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Triage Results");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Patient ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();

                System.out.print("Heart Rate: ");
                int hr = sc.nextInt();

                System.out.print("Systolic BP: ");
                int sbp = sc.nextInt();

                System.out.print("Diastolic BP: ");
                int dbp = sc.nextInt();

                System.out.print("Oxygen Saturation (SpO2): ");
                int spo2 = sc.nextInt();

                System.out.print("Temperature (°C): ");
                double temp = sc.nextDouble();
                sc.nextLine();

                System.out.print("Symptoms (comma separated): ");
                String symptoms = sc.nextLine();

                patients.add(new Patient(id, name, age, hr, sbp, dbp, spo2, temp, symptoms));
                System.out.println("Patient added successfully!");

            } else if (choice == 2) {
                for (Patient p : patients) {
                    TriageResult result = TriageEngine.classify(p);
                    System.out.println("\nPatient: " + p.name);
                    System.out.println("Priority: " + result.priority);
                    System.out.println("Explanation: " + result.explanation);
                }

            } else if (choice == 3) {
                System.out.println("Exiting system...");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}
