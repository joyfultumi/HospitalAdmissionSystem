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

                    reportManager.displayPatientReport(
                            hospital);

                    break;


                case "12":

                    reportManager.displayBedOccupancyReport(
                            hospital,
                            bedManager);

                    break;


                case "13":

                    reportManager.displayPatientsByLastName(
                            hospital);

                    break;


                case "14":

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
        System.out.println("11. Patient Report");
        System.out.println("12. Bed Occupancy Report");
        System.out.println("13. Sort Patients by Last Name");
        System.out.println("14. Sort Patients by ID");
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
 
 
    /*

     * Required text validation.

     */

    String patientId = Validation.getRequiredString(scanner, "Enter Patient ID: ");
 
 
    String firstName = Validation.getRequiredString( scanner, "Enter First Name: ");
 
 
    String lastName =

            Validation.getRequiredString(

                    scanner,

                    "Enter Last Name: ");
 
 
    /*

     * Age must be a number between

     * 0 and 120.

     */

    int age =

            Validation.getIntegerInRange(

                    scanner,

                    "Enter Age: ",

                    0,

                    120);
 
 
    String gender =

            Validation.getRequiredString(

                    scanner,

                    "Enter Gender: ");
 
 
    String medicalCondition =

            Validation.getRequiredString(

                    scanner,

                    "Enter Medical Condition: ");
 
 
    System.out.println();

    System.out.println("Patient Category");
 
    System.out.println("1. INPATIENT");

    System.out.println("2. OUTPATIENT");

    System.out.println("3. EMERGENCY");
 
 
    /*

     * Category must be between

     * 1 and 3.

     */

    int categoryChoice =

            Validation.getIntegerInRange(

                    scanner,

                    "Select Category: ", 1, 3);
 
 
    PatientCategory category;
 
 
    if (categoryChoice == 1) {
 
        category =

                PatientCategory.INPATIENT;
 
 
    } else if (categoryChoice == 2) {
 
        category =

                PatientCategory.OUTPATIENT;
 
 
    } else {
 
        category =

                PatientCategory.EMERGENCY;

    }
 
 
    /*

     * Patient reference can contain

     * either a Patient or Inpatient object.

     */

    Patient patient;
 
 
    /*

     * Create an Inpatient object when

     * INPATIENT is selected.

     */

    if (category == PatientCategory.INPATIENT) {
 
        String wardNumber =

                Validation.getRequiredString(

                        scanner,

                        "Enter Ward Number: ");
 
 
        patient =

                new Inpatient(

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
 
        patient =

                new Patient(

                        patientId,

                        firstName,

                        lastName,

                        age,

                        gender,

                        medicalCondition,

                        category

                );

    }
 
 
    /*

     * HospitalSystem checks whether

     * the Patient ID already exists.

     */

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

/*

* Updates the details of an existing patient.

*/

/*

* Updates the details of an existing patient.

*/

    private static void updatePatient() {

        System.out.println();

        System.out.println("===== UPDATE PATIENT =====");


        /*

         * Get and validate the Patient ID.

         */

        String patientId =

                Validation.getRequiredString(

                        scanner,

                        "Enter Patient ID: ");


        /*

         * Search for the patient.

         */

        Patient patient =

                hospital.searchPatient(patientId);


        /*

         * Stop if the patient does not exist.

         */

        if (patient == null) {

            System.out.println(

                    "Patient not found.");

            return;

        }


        /*

         * Display the patient's

         * current information.

         */

        System.out.println();

        System.out.println(

                "Current patient details:");

        patient.displayDetails();


        System.out.println();

        System.out.println(

                "Enter new patient details.");


        /*

         * Get and validate the new

         * patient information.

         */

        String firstName =

                Validation.getRequiredString(

                        scanner,

                        "Enter First Name: ");


        String lastName =

                Validation.getRequiredString(

                        scanner,

                        "Enter Last Name: ");


        int age =

                Validation.getIntegerInRange(

                        scanner,

                        "Enter Age: ",

                        0,

                        120);


        String gender =

                Validation.getRequiredString(

                        scanner,

                        "Enter Gender: ");


        String medicalCondition =

                Validation.getRequiredString(

                        scanner,

                        "Enter Medical Condition: ");


        /*

         * HospitalSystem performs

         * the actual patient update.

         */

        boolean updated =

                hospital.updatePatient(

                        patientId,

                        firstName,

                        lastName,

                        age,

                        gender,

                        medicalCondition);


        /*

         * Inpatients have an additional

         * ward number that can be updated.

         */

        if (patient instanceof Inpatient) {

            Inpatient inpatient =

                    (Inpatient) patient;


            String wardNumber =

                    Validation.getRequiredString(

                            scanner,

                            "Enter Ward Number: ");


            inpatient.setWardNumber(

                    wardNumber);

        }


        /*

         * Display the result.

         */

        if (updated) {

            System.out.println();

            System.out.println(

                    "Patient details updated successfully.");

        } else {

            System.out.println();

            System.out.println(

                    "Patient could not be updated.");

        }

    }



/*
* Deletes a patient using Patient ID.
*/

private static void deletePatient() {
 
    System.out.println();
    System.out.println("===== DELETE PATIENT =====");
 
 
    /*
     * Get and validate the Patient ID.
     */
    String patientId =
            Validation.getRequiredString(
                    scanner,
                    "Enter Patient ID: ");
 
 
    /*
     * Search for the patient.
     */
    Patient patient =
            hospital.searchPatient(patientId);
 
 
    /*
     * Stop if the patient does not exist.
     */
    if (patient == null) {
 
        System.out.println(
                "Patient not found.");
 
        return;
    }
 
 
    /*
     * Display the patient before deletion.
     */
    System.out.println();
    System.out.println(
            "Patient to be deleted:");
 
    patient.displayDetails();
 
 
    /*
     * Ask the user to confirm.
     * Only Y or N is accepted.
     */
    String answer =
            Validation.getYesNo(
                    scanner,
                    "Are you sure you want to delete "
                    + "this patient? (Y/N): ");
 
 
    if (answer.equalsIgnoreCase("Y")) {
 
        /*
         * Release the patient's bed
         * if they currently have one.
         */
        bedManager.releaseBedByPatientId(
                patientId);
 
 
        /*
         * Delete the patient.
         */
        boolean deleted =
                hospital.deletePatient(
                        patientId);
 
 
        if (deleted) {
 
            System.out.println(
                    "Patient deleted successfully.");
 
        } else {
 
            System.out.println(
                    "Patient could not be deleted.");
        }
 
    } else {
 
        System.out.println(
                "Deletion cancelled.");
    }
}
/*

/*

* Allocates a hospital bed to an inpatient.

*/
/*
* Allocates a hospital bed to an inpatient.
*/
private static void allocateBed() {
 
    System.out.println();
    System.out.println("===== ALLOCATE BED =====");
 
 
    /*
     * Get the Patient ID.
     * The ID cannot be empty.
     */
    String patientId =
            Validation.getRequiredString(
                    scanner,
                    "Enter Patient ID: ");
 
 
    /*
     * Search for the patient.
     */
    Patient patient =
            hospital.searchPatient(patientId);
 
 
    /*
     * Stop if the patient does not exist.
     */
    if (patient == null) {
 
        System.out.println(
                "Patient not found.");
 
        return;
    }
 
 
    /*
     * Only inpatients can be
     * allocated hospital beds.
     */
    if (!(patient instanceof Inpatient)) {
 
        System.out.println(
                "Only inpatients can be allocated a bed.");
 
        return;
    }
 
 
    /*
     * Check whether the patient
     * already has an allocated bed.
     */
    if (bedManager.patientHasBed(patientId)) {
 
        System.out.println(
                "Patient already has an allocated bed.");
 
        return;
    }
 
 
    /*
     * Get and validate the bed number.
     * Valid bed numbers are B01 to B20.
     */
    String bedNumber =
            Validation.getValidBedNumber(
                    scanner,
                    "Enter Bed Number (B01 - B20): ");
 
 
    /*
     * Try to allocate the selected bed.
     */
    boolean allocated =
            bedManager.allocateBed(
                    bedNumber,
                    patientId);
 
 
    /*
     * Display the result.
     */
    if (allocated) {
 
        System.out.println(
                "Bed allocated successfully.");
 
    } else {
 
        System.out.println(
                "Bed could not be allocated. "
                + "The bed may already be occupied.");
    }
}
 

/*
* Releases an occupied hospital bed.
*/

    private static void releaseBed() {

        System.out.println();
        System.out.println("===== RELEASE BED =====");


        /*
         * Get and validate the bed number.
         * Only B01 to B20 are accepted.
         */
        String bedNumber =
                Validation.getValidBedNumber(
                        scanner,
                        "Enter Bed Number (B01 - B20): ");


        /*
         * Try to release the bed.
         */
        boolean released =
                bedManager.releaseBed(
                        bedNumber);


        if (released) {

            System.out.println(
                    "Bed released successfully.");

        } else {

            System.out.println(
                    "Bed is already available.");
        }
    } 
}