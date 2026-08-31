/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.medicare.hospitaladmissionsystem;
 
import java.util.Scanner;
 
/*
* Main class for the MediCare Hospital Admission System.
*/
public class HospitalAdmissionSystem {
 
    // Scanner is used to read input from the keyboard.
    private static Scanner scanner = new Scanner(System.in);
 
    // HospitalSystem stores and manages the patients.
    private static HospitalSystem hospital = new HospitalSystem();
    
    private static BedManager bedManager = new BedManager();
    
    private static ReportManager reportManager = new ReportManager();
    
    private Patient patient;
    
    
 
    public static void main(String[] args) {
 
        boolean running = true;
 
        // Keep showing the menu until the user chooses Exit.
        while (running) {
 
            displayMainMenu();
 
            String choice = scanner.nextLine();
 
            switch (choice) {
 
                case "1":
                    registerPatient();
                    break;
 
                case "2":
                    searchPatient();
                    break;
 
                case "3":
                    updatePatient();
                    break;
 
                case "4":
                    deletePatient();
                    break;
 
                case "5":
                    hospital.displayAllPatients();
                    break;
                    
                 case "6":
                    bedManager.displayBeds();
                    break;
                 case "7":
                    allocateBed();
                    break;
                case "8":
                    releaseBed();
                    break;
 
                case "9":
                     bedManager.displayAvailableBeds();
                    break;
 
                case "10":
                     bedManager.displayOccupiedBeds();
                     break;
                     
                case "11":

                    reportManager.displayHospitalReport(
                            hospital,
                            bedManager);

                    break;


                case "12":

                    reportManager.displayPatientsByLastName(
                            hospital);

                    break;


                case "13":

                    reportManager.displayPatientsById(
                            hospital);

                    break;
                case "0":
                    running = false;
                    System.out.println("Exiting system...");
                    break;
 
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
 
        scanner.close();
    }
 
    /*
     * Displays the main menu.
     */
    private static void displayMainMenu() {
 
        System.out.println();
        System.out.println("======================================");
        System.out.println(" MEDICARE HOSPITAL ADMISSION SYSTEM");
        System.out.println("======================================");
        System.out.println("1. Register Patient");
        System.out.println("2. Search Patient");
        System.out.println("3. Update Patient");
        System.out.println("4. Delete Patient");
        System.out.println("5. Display All Patients");
        System.out.println("6. Display Beds");
        System.out.println("7. Allocate Bed");
        System.out.println("8. Release Bed");
        System.out.println("9. Display Available Beds");
        System.out.println("10. Display Occupied Beds");
        System.out.println("11. Hospital Report");
        System.out.println("12. Sort Patients by Last Name");
        System.out.println("13. Sort Patients by ID");
        System.out.println("0. Exit");
        System.out.println("======================================");
        System.out.print("Select an option: ");
    }
 
    /*
     * Registers a new patient.
     */
 private static void registerPatient() {
 
    System.out.println();

    System.out.println("===== REGISTER PATIENT =====");
 
 
    System.out.print("Enter Patient ID: ");

    String patientId = scanner.nextLine();
 
 
    System.out.print("Enter First Name: ");

    String firstName = scanner.nextLine();
 
 
    System.out.print("Enter Last Name: ");

    String lastName = scanner.nextLine();
 
 
    System.out.print("Enter Age: ");

    int age = Integer.parseInt(scanner.nextLine());
 
 
    System.out.print("Enter Gender: ");

    String gender = scanner.nextLine();
 
 
    System.out.print("Enter Medical Condition: ");

    String medicalCondition = scanner.nextLine();
 
 
    System.out.println();

    System.out.println("Patient Category");
 
    System.out.println("1. INPATIENT");

    System.out.println("2. OUTPATIENT");

    System.out.println("3. EMERGENCY");
 
    System.out.print("Select Category: ");
 
 
    int categoryChoice =

            Integer.parseInt(scanner.nextLine());
 
 
    PatientCategory category;
 
 
    if (categoryChoice == 1) {
 
        category = PatientCategory.INPATIENT;
 
 
    } else if (categoryChoice == 2) {
 
        category = PatientCategory.OUTPATIENT;
 
 
    } else {
 
        category = PatientCategory.EMERGENCY;

    }
 
 
    /*

     * A Patient variable can store

     * either a Patient object or

     * an Inpatient object.

     */

    Patient patient;
 
 
    /*

     * If the selected category is INPATIENT,

     * create an Inpatient object.

     */

    if (category == PatientCategory.INPATIENT) {
 
        System.out.print("Enter Ward Number: ");

        String wardNumber = scanner.nextLine();
 
 
        patient = new Inpatient(

                patientId,

                firstName,

                lastName,

                age,

                gender,

                medicalCondition,

                category,

                wardNumber

        );
 
 
    } else {
 
        /*

         * OUTPATIENT and EMERGENCY patients

         * use the normal Patient class.

         */

        patient = new Patient(

                patientId,

                firstName,

                lastName,

                age,

                gender,

                medicalCondition,

                category

        );

    }
 
 
    // Try to register the patient.

    boolean registered =

            hospital.registerPatient(patient);
 
 
    if (registered) {
 
        System.out.println();
 
        System.out.println(

                "Patient registered successfully.");
 
 
    } else {
 
        System.out.println();
 
        System.out.println(

                "Patient ID already exists.");

    }

}
 
    
    /*
* Searches for a patient using Patient ID.
*/
private static void searchPatient() {
 
    System.out.println();
    System.out.println("===== SEARCH PATIENT =====");
 
    System.out.print("Enter Patient ID: ");
    String patientId = scanner.nextLine();
 
    Patient patient = hospital.searchPatient(patientId);
 
    if (patient == null) {
 
        System.out.println("Patient not found.");
 
    } else {
 
        System.out.println();
        System.out.println("Patient found:");
 
        patient.displayDetails();
    }
}

/*
* Updates an existing patient's details.
*/


private static void updatePatient() {
 
    System.out.println();
    System.out.println("===== UPDATE PATIENT =====");
 
 
    System.out.print("Enter Patient ID: ");
    String patientId = scanner.nextLine();
 
 
    Patient patient =
            hospital.searchPatient(patientId);
 
 
    if (patient == null) {
 
        System.out.println("Patient not found.");
        return;
    }
 
 
    System.out.println();
    System.out.println("Current patient details:");
 
    patient.displayDetails();
 
 
    System.out.println();
    System.out.println("Enter new patient details.");
 
 
    System.out.print("Enter First Name: ");
    String firstName = scanner.nextLine();
 
 
    System.out.print("Enter Last Name: ");
    String lastName = scanner.nextLine();
 
 
    System.out.print("Enter Age: ");
    int age =
            Integer.parseInt(scanner.nextLine());
 
 
    System.out.print("Enter Gender: ");
    String gender = scanner.nextLine();
 
 
    System.out.print("Enter Medical Condition: ");
    String medicalCondition =
            scanner.nextLine();
 
 
    /*
     * Update the normal Patient fields.
     */
    patient.setFirstName(firstName);
    patient.setLastName(lastName);
    patient.setAge(age);
    patient.setGender(gender);
    patient.setMedicalCondition(
            medicalCondition);
 
 
    /*
     * If the patient is an Inpatient,
     * also allow the ward number to be updated.
     */
    if (patient instanceof Inpatient) {
 
        System.out.print(
                "Enter New Ward Number: ");
 
        String wardNumber =
                scanner.nextLine();
 
        Inpatient inpatient =
                (Inpatient) patient;
 
        inpatient.setWardNumber(
                wardNumber);
    }
 
 
    System.out.println();
    System.out.println(
            "Patient details updated successfully.");
}


/*
* Deletes a patient using Patient ID.
*/
private static void deletePatient() {
 
    System.out.println();
    System.out.println("===== DELETE PATIENT =====");
 
    System.out.print("Enter Patient ID: ");
    String patientId = scanner.nextLine();
 
    Patient patient =
            hospital.searchPatient(patientId);
 
    if (patient == null) {
 
        System.out.println("Patient not found.");
        return;
    }
 
    System.out.println();
    System.out.println("Patient to be deleted:");
 
    patient.displayDetails();
 
    System.out.print(
            "Are you sure you want to delete this patient? (Y/N): ");
 
    String answer = scanner.nextLine();
 
    if (answer.equalsIgnoreCase("Y")) {
 
        boolean deleted =
                hospital.deletePatient(patientId);
 
        if (deleted) {
 
            System.out.println(
                    "Patient deleted successfully.");
 
        } else {
 
            System.out.println(
                    "Patient could not be deleted.");
        }
 
    } else {
 
        System.out.println("Deletion cancelled.");
    }
}

/*

/*

* Allocates a hospital bed to an inpatient.

*/

private static void allocateBed() {
 
    System.out.println();

    System.out.println("===== ALLOCATE BED =====");
 
 
    System.out.print("Enter Patient ID: ");

    String patientId = scanner.nextLine();
 
 
    Patient patient =

            hospital.searchPatient(patientId);
 
 
    if (patient == null) {
 
        System.out.println(

                "Patient not found.");
 
        return;

    }
 
 
    /*

     * Only an Inpatient can be allocated

     * a hospital bed.

     */

    if (!(patient instanceof Inpatient)) {
 
        System.out.println(

                "Only inpatients can be allocated a bed.");
 
        return;

    }
 
 
    /*

     * Check whether the patient already

     * has a bed.

     */

    if (bedManager.patientHasBed(patientId)) {
 
        System.out.println(

                "This patient already has a bed.");
 
        return;

    }
 
 
    System.out.print(

            "Enter Bed Number (B01 - B20): ");
 
    String bedNumber =

            scanner.nextLine();
 
 
    boolean allocated =

            bedManager.allocateBed(

                    bedNumber,

                    patientId);
 
 
    if (allocated) {
 
        System.out.println(

                "Bed allocated successfully.");
 
    } else {
 
        System.out.println(

                "Bed could not be allocated.");

    }

}
 
 

/*
* Releases an occupied hospital bed.
*/
private static void releaseBed() {
 
    System.out.println();
    System.out.println("===== RELEASE BED =====");
 
    System.out.print(
            "Enter Bed Number (B01 - B20): ");
 
    String bedNumber =
            scanner.nextLine();
 
    boolean released =
            bedManager.releaseBed(bedNumber);
 
    if (released) {
 
        System.out.println(
                "Bed released successfully.");
 
    } else {
 
        System.out.println(
                "Bed could not be released.");
    }
}
}