/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.medicare.hospitaladmissionsystem;
import java.util.ArrayList;

/**
 *
 * @author tumithobejane
 */
public class HospitalSystem {
    
        // ArrayList used to store registered patients.
    private ArrayList<Patient> patients;
 
    /*
     * Constructor.
     * Creates an empty patient list.
     */
    public HospitalSystem() {
 
        patients = new ArrayList<>();
    }
 
    /*
     * Registers a new patient.
     *
     * Returns true if the patient is added.
     * Returns false if the Patient ID already exists.
     */
    public boolean registerPatient(Patient patient) {
 
        Patient existingPatient =
                searchPatient(patient.getPatientId());
 
        if (existingPatient != null) {
 
            return false;
        }
 
        patients.add(patient);
 
        return true;
    }
 
    /*
     * Searches for a patient using Patient ID.
     *
     * Returns the patient if found.
     * Returns null if no patient is found.
     */
    public Patient searchPatient(String patientId) {
 
        for (Patient patient : patients) {
 
            if (patient.getPatientId()
                    .equalsIgnoreCase(patientId)) {
 
                return patient;
            }
        }
 
        return null;
    }
 
    /*
     * Deletes a patient using Patient ID.
     */
    public boolean deletePatient(String patientId) {
 
        Patient patient =
                searchPatient(patientId);
 
        if (patient == null) {
 
            return false;
        }
 
        patients.remove(patient);
 
        return true;
    }
 
    /*
     * Displays all registered patients.
     */
    public void displayAllPatients() {
 
        if (patients.isEmpty()) {
 
            System.out.println("No patients are currently registered.");
 
            return;
        }
 
        System.out.println();
        System.out.println("===== REGISTERED PATIENTS =====");
 
        for (Patient patient : patients) {
 
            patient.displayDetails();
        }
    }
 
    /*
     * Returns the total number
     * of registered patients.
     */
    public int getTotalPatients() {
 
        return patients.size();
    }
 
    /*
     * Returns the patient list.
     *
     * This will be used later
     * for sorting and reports.
     */
    public ArrayList<Patient> getPatients() {
 
        return patients;
    }
    
    /*

    * Updates the details of an existing patient.

    */

    public boolean updatePatient(

            String patientId,

            String firstName,

            String lastName,

            int age,

            String gender,

            String medicalCondition) {

        /*

         * Search for the patient first.

         */

        Patient patient =

                searchPatient(patientId);


        /*

         * Stop if the patient does not exist.

         */

        if (patient == null) {

            return false;

        }


        /*

         * Update the patient details.

         */

        patient.setFirstName(firstName);

        patient.setLastName(lastName);

        patient.setAge(age);

        patient.setGender(gender);

        patient.setMedicalCondition(

                medicalCondition);


        return true;

    }
 
}
