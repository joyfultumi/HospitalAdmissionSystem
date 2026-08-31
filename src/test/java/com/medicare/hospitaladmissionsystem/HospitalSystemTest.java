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

public class HospitalSystemTest {
 
    @Test
    public void testRegisterPatient() {
 
        HospitalSystem hospital =
                new HospitalSystem();
 
        Patient patient =
                new Patient(
                        "P001",
                        "John",
                        "Smith",
                        30,
                        "Male",
                        "Flu",
                        PatientCategory.OUTPATIENT
                );
 
        boolean result =
                hospital.registerPatient(patient);
 
        assertTrue(result);
        assertEquals(
                1,
                hospital.getTotalPatients());
    }
 
 
    @Test
    public void testDuplicatePatientId() {
 
        HospitalSystem hospital =
                new HospitalSystem();
 
        Patient patient1 =
                new Patient(
                        "P001",
                        "John",
                        "Smith",
                        30,
                        "Male",
                        "Flu",
                        PatientCategory.OUTPATIENT
                );
 
        Patient patient2 =
                new Patient(
                        "P001",
                        "Mary",
                        "Jones",
                        25,
                        "Female",
                        "Headache",
                        PatientCategory.EMERGENCY
                );
 
        hospital.registerPatient(patient1);
 
        boolean result =
                hospital.registerPatient(patient2);
 
        assertFalse(result);
 
        assertEquals(
                1,
                hospital.getTotalPatients());
    }
 
 
    @Test
    public void testSearchPatient() {
 
        HospitalSystem hospital =
                new HospitalSystem();
 
        Patient patient =
                new Patient(
                        "P002",
                        "Susan",
                        "Brown",
                        40,
                        "Female",
                        "Back Pain",
                        PatientCategory.OUTPATIENT
                );
 
        hospital.registerPatient(patient);
 
        Patient result =
                hospital.searchPatient("P002");
 
        assertNotNull(result);
 
        assertEquals(
                "Susan",
                result.getFirstName());
    }
 
 
    @Test
    public void testSearchPatientNotFound() {
 
        HospitalSystem hospital =
                new HospitalSystem();
 
        Patient result =
                hospital.searchPatient("P999");
 
        assertNull(result);
    }
 
 
    @Test
    public void testDeletePatient() {
 
        HospitalSystem hospital =
                new HospitalSystem();
 
        Patient patient =
                new Patient(
                        "P003",
                        "David",
                        "Lee",
                        50,
                        "Male",
                        "Diabetes",
                        PatientCategory.INPATIENT
                );
 
        hospital.registerPatient(patient);
 
        boolean deleted =
                hospital.deletePatient("P003");
 
        assertTrue(deleted);
 
        assertEquals(
                0,
                hospital.getTotalPatients());
    }
 
 
    @Test
    public void testDeletePatientNotFound() {
 
        HospitalSystem hospital =
                new HospitalSystem();
 
        boolean deleted =
                hospital.deletePatient("P999");
 
        assertFalse(deleted);
    }
    
    /*

* Tests that an existing patient's

* details can be updated.

*/

    @Test
    public void testUpdatePatient() {

        HospitalSystem hospital =

                new HospitalSystem();


        Patient patient =

                new Patient(

                        "P001",

                        "John",

                        "Smith",

                        30,

                        "Male",

                        "Flu",

                        PatientCategory.OUTPATIENT

                );


        hospital.registerPatient(patient);


        boolean result =

                hospital.updatePatient(

                        "P001",

                        "John",

                        "Brown",

                        31,

                        "Male",

                        "Recovered"

                );


        assertTrue(result);


        Patient updatedPatient =

                hospital.searchPatient(

                        "P001");


        assertEquals(

                "John",

                updatedPatient.getFirstName());

        assertEquals(

                "Brown",

                updatedPatient.getLastName());

        assertEquals(

                31,

                updatedPatient.getAge());

        assertEquals(

                "Recovered",

                updatedPatient.getMedicalCondition());

    }

    /*

    * Tests that updating a patient

    * that does not exist fails.

    */

    @Test
    public void testUpdatePatientNotFound() {

        HospitalSystem hospital =

                new HospitalSystem();


        boolean result =

                hospital.updatePatient(

                        "P999",

                        "Test",

                        "Patient",

                        20,

                        "Male",

                        "None"

                );


        assertFalse(result);

    }

}
