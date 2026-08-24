/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hospitalpatientadmissionsystem;

/**
 *
 * @author Ntebaleng
 */

import java.util.Scanner;

public class HospitalPatientAdmissionSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create Hospital object
        Hospital hospital = new Hospital();

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("   HOSPITAL PATIENT ADMISSION");
            System.out.println("=================================");
            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Display All Patients");
            System.out.println("6. Display Available Beds");
            System.out.println("7. Display Occupied Beds");
            System.out.println("8. Display Reports");
            System.out.println("9. Allocate Bed");
            System.out.println("10. Release Bed");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    registerPatient(input, hospital);
                    break;

                case 2:
                    searchPatient(input, hospital);
                    break;

                case 3:
                    updatePatient(input, hospital);
                    break;

                case 4:
                    deletePatient(input, hospital);
                    break;

                case 5:
                    hospital.displayAllPatients();
                    break;

                case 6:
                    hospital.displayAvailableBeds();
                    break;

                case 7:
                    hospital.displayOccupiedBeds();
                    break;

                case 8:
                    displayReports(hospital);
                    break;

                case 9:
                    allocateBed(input, hospital);
                    break;

                case 10:
                    releaseBed(input, hospital);
                    break;

                case 0:
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);

        input.close();
    }

    // Register Patient
    public static void registerPatient(Scanner input, Hospital hospital) {

        System.out.println("\n===== REGISTER PATIENT =====");

        System.out.print("Patient ID: ");
        String id = input.nextLine();

        System.out.print("First Name: ");
        String firstName = input.nextLine();

        System.out.print("Last Name: ");
        String lastName = input.nextLine();

        System.out.print("Age: ");
        int age = input.nextInt();
        input.nextLine();

        System.out.print("Gender: ");
        String gender = input.nextLine();

        System.out.print("Medical Condition: ");
        String condition = input.nextLine();

        System.out.println("\nPatient Category");
        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");
        System.out.print("Choose category: ");

        int categoryChoice = input.nextInt();
        input.nextLine();

        PatientCategory category;

        switch (categoryChoice) {

            case 1:
                category = PatientCategory.INPATIENT;
                break;

            case 2:
                category = PatientCategory.OUTPATIENT;
                break;

            case 3:
                category = PatientCategory.EMERGENCY;
                break;

            default:
                System.out.println("Invalid category.");
                return;
        }

        Patient patient = new Patient(
                id,
                firstName,
                lastName,
                age,
                gender,
                condition,
                category
        );

        if (hospital.registerPatient(patient)) {
            System.out.println("Patient registered successfully.");
        } else {
            System.out.println("Patient ID already exists.");
        }
    }

    // Search Patient
    public static void searchPatient(Scanner input, Hospital hospital) {

        System.out.println("\n===== SEARCH PATIENT =====");

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        Patient patient = hospital.searchPatient(id);

        if (patient != null) {
            patient.displayPatientDetails();
        } else {
            System.out.println("Patient not found.");
        }
    }

    // Update Patient
    public static void updatePatient(Scanner input, Hospital hospital) {

        System.out.println("\n===== UPDATE PATIENT =====");

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        Patient patient = hospital.searchPatient(id);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.print("New First Name: ");
        String firstName = input.nextLine();

        System.out.print("New Last Name: ");
        String lastName = input.nextLine();

        System.out.print("New Age: ");
        int age = input.nextInt();
        input.nextLine();

        System.out.print("New Gender: ");
        String gender = input.nextLine();

        System.out.print("New Medical Condition: ");
        String condition = input.nextLine();

        System.out.println("\nNew Patient Category");
        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");
        System.out.print("Choose category: ");

        int categoryChoice = input.nextInt();
        input.nextLine();

        PatientCategory category;

        switch (categoryChoice) {

            case 1:
                category = PatientCategory.INPATIENT;
                break;

            case 2:
                category = PatientCategory.OUTPATIENT;
                break;

            case 3:
                category = PatientCategory.EMERGENCY;
                break;

            default:
                System.out.println("Invalid category.");
                return;
        }

        if (hospital.updatePatient(
                id,
                firstName,
                lastName,
                age,
                gender,
                condition,
                category)) {

            System.out.println("Patient updated successfully.");

        } else {

            System.out.println("Patient could not be updated.");
        }
    }

    // Delete Patient
    public static void deletePatient(Scanner input, Hospital hospital) {

        System.out.println("\n===== DELETE PATIENT =====");

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        if (hospital.deletePatient(id)) {
            System.out.println("Patient deleted successfully.");
        } else {
            System.out.println("Patient not found.");
        }
    }

    // Allocate Bed
    public static void allocateBed(Scanner input, Hospital hospital) {

        System.out.println("\n===== ALLOCATE BED =====");

        System.out.print("Enter Patient ID: ");
        String patientID = input.nextLine();

        if (hospital.searchPatient(patientID) == null) {
            System.out.println("Patient does not exist.");
            return;
        }

        if (hospital.allocateBed(patientID)) {
            System.out.println("Bed allocated successfully.");
        } else {
            System.out.println("No beds are available.");
        }
    }

    // Release Bed
    public static void releaseBed(Scanner input, Hospital hospital) {

        System.out.println("\n===== RELEASE BED =====");

        System.out.print("Enter Patient ID: ");
        String patientID = input.nextLine();

        if (hospital.releaseBed(patientID)) {
            System.out.println("Bed released successfully.");
        } else {
            System.out.println("Patient does not have an occupied bed.");
        }
    }

    // Reports
    public static void displayReports(Hospital hospital) {

        System.out.println("\n===== HOSPITAL REPORTS =====");

        System.out.println(
                "Total Registered Patients: "
                + hospital.getTotalPatients()
        );

        System.out.println(
                "Total Beds: "
                + hospital.getTotalBeds()
        );

        System.out.println(
                "Available Beds: "
                + hospital.getAvailableBeds()
        );

        System.out.println(
                "Occupied Beds: "
                + hospital.getOccupiedBeds()
        );

        System.out.printf(
                "Ward Occupancy: %.2f%%%n",
                hospital.getOccupancyPercentage()
        );
    }
}