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
public class BedManagerTest {
 
    @Test
    public void testInitialAvailableBeds() {
 
        BedManager bedManager =
                new BedManager();
 
        assertEquals(
                20,
                bedManager.getAvailableBedCount());
 
        assertEquals(
                0,
                bedManager.getOccupiedBedCount());
    }
 
 
    @Test
    public void testAllocateBed() {
 
        BedManager bedManager =
                new BedManager();
 
        boolean result =
                bedManager.allocateBed(
                        "B01",
                        "P001");
 
        assertTrue(result);
 
        assertEquals(
                19,
                bedManager.getAvailableBedCount());
 
        assertEquals(
                1,
                bedManager.getOccupiedBedCount());
    }
 
 
    @Test
    public void testAllocateOccupiedBed() {
 
        BedManager bedManager =
                new BedManager();
 
        bedManager.allocateBed(
                "B01",
                "P001");
 
        boolean result =
                bedManager.allocateBed(
                        "B01",
                        "P002");
 
        assertFalse(result);
 
        assertEquals(
                1,
                bedManager.getOccupiedBedCount());
    }
 
 
    @Test
    public void testReleaseBed() {
 
        BedManager bedManager =
                new BedManager();
 
        bedManager.allocateBed(
                "B01",
                "P001");
 
        boolean result =
                bedManager.releaseBed("B01");
 
        assertTrue(result);
 
        assertEquals(
                20,
                bedManager.getAvailableBedCount());
 
        assertEquals(
                0,
                bedManager.getOccupiedBedCount());
    }
 
 
    @Test
    public void testReleaseAvailableBed() {
 
        BedManager bedManager =
                new BedManager();
 
        boolean result =
                bedManager.releaseBed("B05");
 
        assertFalse(result);
    }
 
 
    @Test
    public void testInvalidBedNumber() {
 
        BedManager bedManager =
                new BedManager();
 
        boolean result =
                bedManager.allocateBed(
                        "B99",
                        "P001");
 
        assertFalse(result);
    }
 
 
    /*
     * Tests that a patient is detected
     * when they already have a bed.
     */
    @Test
    public void testPatientAlreadyHasBed() {
 
        BedManager bedManager =
                new BedManager();
 
        bedManager.allocateBed(
                "B01",
                "P001");
 
        boolean result =
                bedManager.patientHasBed(
                        "P001");
 
        assertTrue(result);
    }
 
 
    /*
     * Tests that a patient without
     * a bed is correctly identified.
     */
    @Test
    public void testPatientDoesNotHaveBed() {
 
        BedManager bedManager =
                new BedManager();
 
        boolean result =
                bedManager.patientHasBed(
                        "P001");
 
        assertFalse(result);
    }
 
 
    /*
     * Tests that releasing a bed means
     * the patient no longer has a bed.
     */
    @Test
    public void testPatientHasNoBedAfterRelease() {
 
        BedManager bedManager =
                new BedManager();
 
        bedManager.allocateBed(
                "B01",
                "P001");
 
        bedManager.releaseBed("B01");
 
        boolean result =
                bedManager.patientHasBed(
                        "P001");
 
        assertFalse(result);
    }
    
     @Test
     public void testReleaseBedByPatientId() {

            BedManager bedManager =

                    new BedManager();

            bedManager.allocateBed(

                    "B01",

                    "P001");

            boolean result =

                    bedManager.releaseBedByPatientId(

                            "P001");

            assertTrue(result);

            assertEquals(

                    20,

                    bedManager.getAvailableBedCount());

            assertFalse(

                    bedManager.patientHasBed("P001"));

        }
 
    @Test
    public void testReleaseBedForPatientWithoutBed() {

        BedManager bedManager =

                new BedManager();

        boolean result =

                bedManager.releaseBedByPatientId(

                        "P999");

        assertFalse(result);

    }
    
    
    @Test
    public void testBedIsOccupied() {

        BedManager bedManager =
                new BedManager();

        bedManager.allocateBed(
                "B01",
                "P001");

        boolean result =
                bedManager.isBedOccupied(
                        "B01");

        assertTrue(result);
    }


    @Test
    public void testBedIsAvailable() {

        BedManager bedManager =
                new BedManager();

        boolean result =
                bedManager.isBedOccupied(
                        "B01");

        assertFalse(result);
    }
    
    /*
    * Tests the boundary condition where
    * all 20 hospital beds are occupied.
    */
    @Test
    public void testFullWard() {

        BedManager bedManager =
                new BedManager();


        /*
         * Allocate all 20 beds.
         */
        for (int i = 1; i <= 20; i++) {

            String bedNumber =
                    String.format(
                            "B%02d",
                            i);

            String patientId =
                    "P" + i;


            boolean result =
                    bedManager.allocateBed(
                            bedNumber,
                            patientId);


            /*
             * Every allocation should
             * be successful.
             */
            assertTrue(result);
        }


        /*
         * No beds should remain available.
         */
        assertEquals(
                0,
                bedManager.getAvailableBedCount());


        /*
         * All 20 beds should be occupied.
         */
        assertEquals(
                20,
                bedManager.getOccupiedBedCount());
    }


    /*

    * Tests that another patient cannot

    * use a bed when the ward is full.

    */

    @Test

    public void testCannotAllocateWhenWardIsFull() {

        BedManager bedManager =

                new BedManager();


        /*

         * Fill all 20 beds.

         */

        for (int i = 1; i <= 20; i++) {

            String bedNumber =

                    String.format(

                            "B%02d",

                            i);

            String patientId =

                    "P" + i;


            bedManager.allocateBed(

                    bedNumber,

                    patientId);

        }


        /*

         * Try to allocate another patient

         * to an already occupied bed.

         */

        boolean result =

                bedManager.allocateBed(

                        "B01",

                        "P21");


        assertFalse(result);


        assertEquals(

                20,

                bedManager.getOccupiedBedCount());


        assertEquals(

                0,

                bedManager.getAvailableBedCount());

    }
    
    @Test
    public void testPatientCannotHaveTwoBeds() {

        BedManager bedManager =
                new BedManager();


        /*
         * First allocation should succeed.
         */
        boolean firstAllocation =
                bedManager.allocateBed(
                        "B01",
                        "P001");


        /*
         * The same patient attempts
         * to take another bed.
         */
        boolean secondAllocation =
                bedManager.allocateBed(
                        "B02",
                        "P001");


        assertTrue(
                firstAllocation);


        assertFalse(
                secondAllocation);


        /*
         * Only one bed should
         * be occupied.
         */
        assertEquals(
                1,
                bedManager.getOccupiedBedCount());
    }

 
}