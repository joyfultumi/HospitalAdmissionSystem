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
     * Displays a general hospital report.
     */
    public void displayHospitalReport(
            HospitalSystem hospital,
            BedManager bedManager) {
 
        System.out.println();
        System.out.println("===== HOSPITAL REPORT =====");
 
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
 
        System.out.println(
                "Bed Occupancy: "
                + occupancyPercentage
                + "%");
    }
    
    
    /*
* Displays patients sorted by last name.
*/
public void displayPatientsByLastName(
        HospitalSystem hospital) {
 
    ArrayList<Patient> patients =
            new ArrayList<>(hospital.getPatients());
 
    Collections.sort(
            patients,
            new Comparator<Patient>() {
 
                @Override
                public int compare(
                        Patient patient1,
                        Patient patient2) {
 
                    return patient1
                            .getLastName()
                            .compareToIgnoreCase(
                                    patient2.getLastName());
                }
            }
    );
 
    System.out.println();
    System.out.println(
            "===== PATIENTS SORTED BY LAST NAME =====");
 
    if (patients.isEmpty()) {
 
        System.out.println(
                "No patients are registered.");
 
        return;
    }
 
    for (Patient patient : patients) {
 
        patient.displayDetails();
    }
}

/*
* Displays patients sorted by Patient ID.
*/
public void displayPatientsById(
        HospitalSystem hospital) {
 
    ArrayList<Patient> patients =
            new ArrayList<>(hospital.getPatients());
 
    Collections.sort(
            patients,
            new Comparator<Patient>() {
 
                @Override
                public int compare(
                        Patient patient1,
                        Patient patient2) {
 
                    return patient1
                            .getPatientId()
                            .compareToIgnoreCase(
                                    patient2.getPatientId());
                }
            }
    );
 
    System.out.println();
    System.out.println(
            "===== PATIENTS SORTED BY ID =====");
 
    if (patients.isEmpty()) {
 
        System.out.println(
                "No patients are registered.");
 
        return;
    }
 
    for (Patient patient : patients) {
 
        patient.displayDetails();
    }
}
}
