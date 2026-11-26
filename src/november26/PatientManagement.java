package november26;

import java.util.LinkedList;
import java.util.Scanner;

/*

1. A hospital maintains a list of patients waiting for medical consultation. Develop a patient
management program using a LinkedList. Create a class Patient containing patientId,
patientName, and age.
Implement the following functionalities:
● Add a new patient to the waiting list.
● Add an emergency patient at the beginning of the list.
● Display all patients in the waiting list.
● Remove the first patient after consultation.
● Search for a patient using their ID.

*/
class Patient {
    int patientId;
    String patientName;
    int age;

    private Patient() {
        this.patientId = 0;
        this.patientName = " ";
        this.age = 0;
    }

    public Patient(int patientId, String patientName, int age) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
    }

    void display() {
        System.out.println("--------------------------------");
        System.out.println("ID: " + this.patientId);
        System.out.println("Name: " + this.patientName);
        System.out.println("Age: " + this.age);
        System.out.println("--------------------------------");
    }

}

public class PatientManagement {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        LinkedList<Patient> patients = new LinkedList<>();

        while (true) {
            System.out.println("\n--------------------------------------------------\n");
            System.out.println("1. Add New Patient");
            System.out.println("2. Add Emergency Patient");
            System.out.println("3. Display All Patients");
            System.out.println("4. Remove First Patient");
            System.out.println("5. Search Patient by ID");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            // pick
            int choice = in.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = in.nextInt();

                    in.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = in.nextLine();

                    System.out.print("Enter Age: ");
                    int age = in.nextInt();

                    patients.add(new Patient(id, name, age));

                    System.out.println("Patient added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    id = in.nextInt();

                    in.nextLine();

                    System.out.print("Enter Patient Name: ");
                    name = in.nextLine();

                    System.out.print("Enter Age: ");
                    age = in.nextInt();

                    patients.add(new Patient(id, name, age));

                    System.out.println("Patient added successfully!");
                    break;
                case 3:
                    if (patients.isEmpty()) {
                        System.out.println("No patients are in the waiting list.");
                    } else {
                        System.out.println("\n ---------- Waiting List------------");
                        for (Patient p : patients) {
                            p.display();
                        }
                    }
                    break;
                case 4:
                    if (patients.isEmpty()) {
                        System.out.println("No patients are in the waiting list.");
                    } else {
                        Patient removed = patients.removeFirst();
                        System.out.println("Patient removed after consultation:");
                        removed.display();
                    }
                    break;

                case 5:
                    System.out.print("Enter Patient ID to search: ");
                    id = in.nextInt();

                    boolean found = false;

                    for (Patient p : patients) {
                        if (p.patientId == id) {
                            System.out.println("Patient found.");
                            p.display();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Patient not found!");
                    }

                    break;

                case 6:
                    System.out.println("Program Terminated.");
                    in.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }

    }

}