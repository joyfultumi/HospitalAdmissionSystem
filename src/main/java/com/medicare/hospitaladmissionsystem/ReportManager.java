/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.medicare.hospitaladmissionsystem;
 
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
 
/*
* The ReportManager class is used
* to display hospital reports.
*/
public class ReportManager {
 
 
    /*
     * Displays a summary of the
     * hospital information.
     */
    public void displayBedOccupancyReport(
            HospitalSystem hospital,
            BedManager bedManager) {
 
        System.out.println();
        System.out.println("===== BED OCCUPANCY REPORT =====");
 
 
        System.out.println(
                "Total Patients: "
                + hospital.getTotalPatients());
 
 
        System.out.println(
                "Occupied Beds: "
                + bedManager.getOccupiedBedCount());
 
 
        System.out.println(
                "Available Beds: "
                + bedManager.getAvailableBedCount());
 
 
        int totalBeds =
                bedManager.getOccupiedBedCount()
                + bedManager.getAvailableBedCount();
 
 
        double occupancyPercentage = 0;
 
 
        if (totalBeds > 0) {
 
            occupancyPercentage =
                    ((double) bedManager.getOccupiedBedCount()
                    / totalBeds) * 100;
        }
 
 
        System.out.printf(
                "Bed Occupancy: %.2f%%%n",
                occupancyPercentage);
    }
 
 
    /*
     * Displays patients sorted
     * alphabetically by last name.
     */
    public void displayPatientsByLastName(
            HospitalSystem hospital) {
 
 
        /*
         * Get the ArrayList from
         * HospitalSystem.
         */
        ArrayList<Patient> patientList =
                hospital.getPatients();
 
 
        /*
         * Convert the ArrayList
         * into a Patient array.
         */
        Patient[] patients =
                patientList.toArray(
                        new Patient[0]);
 
 
        /*
         * Sort the array by last name.
         */
        sortByLastName(patients);
 
 
        System.out.println();
        System.out.println(
                "===== PATIENTS SORTED BY LAST NAME =====");
 
 
        if (patients.length == 0) {
 
            System.out.println(
                    "No patients are registered.");
 
            return;
        }
 
 
        /*
         * Display the sorted array.
         */
        for (Patient patient : patients) {
 
            patient.displayDetails();
        }
    }
 
 
    /*
     * Displays patients sorted
     * by Patient ID.
     */
    public void displayPatientsById(
            HospitalSystem hospital) {
 
 
        ArrayList<Patient> patientList =
                hospital.getPatients();
 
 
        /*
         * Convert ArrayList to array.
         */
        Patient[] patients =
                patientList.toArray(
                        new Patient[0]);
 
 
        /*
         * Sort the array.
         */
        sortByPatientId(patients);
 
 
        System.out.println();
        System.out.println(
                "===== PATIENTS SORTED BY ID =====");
 
 
        if (patients.length == 0) {
 
            System.out.println(
                    "No patients are registered.");
 
            return;
        }
 
 
        for (Patient patient : patients) {
 
            patient.displayDetails();
        }
    }
 
 
    /*
     * Sorts a Patient array by
     * last name using Bubble Sort.
     */
    public void sortByLastName(
            Patient[] patients) {
 
 
        for (int i = 0;
                i < patients.length - 1;
                i++) {
 
 
            for (int j = 0;
                    j < patients.length - 1 - i;
                    j++) {
 
 
                /*
                 * Compare two last names.
                 */
                if (patients[j]
                        .getLastName()
                        .compareToIgnoreCase(
                                patients[j + 1]
                                        .getLastName()) > 0) {
 
 
                    /*
                     * Swap the patients.
                     */
                    Patient temporary =
                            patients[j];
 
 
                    patients[j] =
                            patients[j + 1];
 
 
                    patients[j + 1] =
                            temporary;
                }
            }
        }
    }
 
 
    /*
     * Sorts a Patient array by
     * Patient ID using Bubble Sort.
     */
    public void sortByPatientId(
            Patient[] patients) {
 
 
        for (int i = 0;
                i < patients.length - 1;
                i++) {
 
 
            for (int j = 0;
                    j < patients.length - 1 - i;
                    j++) {
 
 
                /*
                 * Compare two Patient IDs.
                 */
                if (patients[j]
                        .getPatientId()
                        .compareToIgnoreCase(
                                patients[j + 1]
                                        .getPatientId()) > 0) {
 
 
                    /*
                     * Swap the patients.
                     */
                    Patient temporary =
                            patients[j];
 
 
                    patients[j] =
                            patients[j + 1];
 
 
                    patients[j + 1] =
                            temporary;
                }
            }
        }
    }
    
    /*
    * Displays a complete report
    * of all registered patients.
    */
    public void displayPatientReport(
            HospitalSystem hospital) {

        System.out.println();
        System.out.println(
                "===== PATIENT REPORT =====");


        ArrayList<Patient> patients =
                hospital.getPatients();


        /*
         * Check if there are
         * any registered patients.
         */
        if (patients.isEmpty()) {

            System.out.println(
                    "No patients are registered.");

            return;
        }


        /*
         * Display every patient's details.
         */
        for (Patient patient : patients) {

            patient.displayDetails();
        }


        /*
         * Display the total number
         * of registered patients.
         */
        System.out.println(
                "Total Registered Patients: "
                + patients.size());
    }
}