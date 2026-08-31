/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.medicare.hospitaladmissionsystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author tumithobejane
 */
public class ReportManagerTest {
 
 
    /*
     * Tests sorting patients
     * by last name.
     */
    @Test
    public void testSortByLastName() {
 
        ReportManager reportManager =
                new ReportManager();
 
 
        Patient patient1 =
                new Patient(
                        "P003",
                        "John",
                        "Smith",
                        30,
                        "Male",
                        "Flu",
                        PatientCategory.OUTPATIENT);
 
 
        Patient patient2 =
                new Patient(
                        "P001",
                        "Mary",
                        "Brown",
                        25,
                        "Female",
                        "Headache",
                        PatientCategory.OUTPATIENT);
 
 
        Patient patient3 =
                new Patient(
                        "P002",
                        "David",
                        "Adams",
                        40,
                        "Male",
                        "Back Pain",
                        PatientCategory.EMERGENCY);
 
 
        Patient[] patients = {
            patient1,
            patient2,
            patient3
        };
 
 
        reportManager.sortByLastName(
                patients);
 
 
        assertEquals(
                "Adams",
                patients[0].getLastName());
 
 
        assertEquals(
                "Brown",
                patients[1].getLastName());
 
 
        assertEquals(
                "Smith",
                patients[2].getLastName());
    }
 
 
    /*
     * Tests sorting patients
     * by Patient ID.
     */
    @Test
    public void testSortByPatientId() {
 
        ReportManager reportManager =
                new ReportManager();
 
 
        Patient patient1 =
                new Patient(
                        "P003",
                        "John",
                        "Smith",
                        30,
                        "Male",
                        "Flu",
                        PatientCategory.OUTPATIENT);
 
 
        Patient patient2 =
                new Patient(
                        "P001",
                        "Mary",
                        "Brown",
                        25,
                        "Female",
                        "Headache",
                        PatientCategory.OUTPATIENT);
 
 
        Patient patient3 =
                new Patient(
                        "P002",
                        "David",
                        "Adams",
                        40,
                        "Male",
                        "Back Pain",
                        PatientCategory.EMERGENCY);
 
 
        Patient[] patients = {
            patient1,
            patient2,
            patient3
        };
 
 
        reportManager.sortByPatientId(
                patients);
 
 
        assertEquals(
                "P001",
                patients[0].getPatientId());
 
 
        assertEquals(
                "P002",
                patients[1].getPatientId());
 
 
        assertEquals(
                "P003",
                patients[2].getPatientId());
    }
    
    
}
