/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.medicare.hospitaladmissionsystem;

/**
 *
 * @author tumithobejane
 */
public class BedManager {
 
    // Two-dimensional array used to store the beds.
    private String[][] beds;
    
    //Stores Patient ID occupying bed
    private String[][] occupiedBeds;
 
    /*
     * Constructor
     */
    public BedManager() {
 
        beds = new String[4][5];
        occupiedBeds = new String[4][5];
 
        initialiseBeds();
    }
 
    /*
     * Gives each bed a bed number from B01 to B20.
     */
    private void initialiseBeds() {
 
        int bedNumber = 1;
 
        // Outer loop controls the rows.
        for (int row = 0; row < beds.length; row++) {
 
            // Inner loop controls the columns.
            for (int column = 0;
                 column < beds[row].length;
                 column++) {
 
                beds[row][column] =
                        String.format("B%02d", bedNumber);
 
                bedNumber++;
            }
        }
    }
    
    /*
* Displays all hospital beds.
*/
/*
* Displays the hospital bed layout
* and shows whether each bed is
* available or occupied.
*/
public void displayBeds() {
 
    System.out.println();
    System.out.println("===== HOSPITAL BED LAYOUT =====");
 
    for (int row = 0; row < beds.length; row++) {
 
        for (int column = 0;
             column < beds[row].length;
             column++) {
 
            String bedNumber =
                    beds[row][column];
 
            String patientId =
                    occupiedBeds[row][column];
 
            if (patientId == null) {
 
                System.out.print(
                        bedNumber + "[Available]\t");
 
            } else {
 
                System.out.print(
                        bedNumber + "[" +
                        patientId + "]\t");
            }
        }
 
        System.out.println();
    }
}

/*
* Allocates a bed to a patient.
*
* Returns true if the bed was allocated.
* Returns false if the bed does not exist
* or is already occupied.
*/

public boolean allocateBed(
        String bedNumber,
        String patientId) {
 
    /*
     * A patient cannot have
     * more than one bed.
     */
    if (patientHasBed(patientId)) {
 
        return false;
    }
 
 
    /*
     * Search for the requested bed.
     */
    for (int row = 0;
            row < beds.length;
            row++) {
 
        for (int column = 0;
                column < beds[row].length;
                column++) {
 
 
            /*
             * Check if this is
             * the requested bed.
             */
            if (beds[row][column]
                    .equalsIgnoreCase(
                            bedNumber)) {
 
 
                /*
                 * The bed is already occupied.
                 */
                if (occupiedBeds[row][column]
                        != null) {
 
                    return false;
                }
 
 
                /*
                 * Allocate the bed
                 * to the patient.
                 */
                occupiedBeds[row][column] =
                        patientId;
 
 
                return true;
            }
        }
    }
 
 
    /*
     * Bed number was not found.
     */
    return false;
}

/*1

* Releases a bed.

*

* Returns true if the bed was occupied

* and has now been released.

*/

public boolean releaseBed(String bedNumber) {
 
    for (int row = 0; row < beds.length; row++) {
 
        for (int column = 0;

             column < beds[row].length;

             column++) {
 
            if (beds[row][column]

                    .equalsIgnoreCase(bedNumber)) {
 
                // Bed exists but is already empty.

                if (occupiedBeds[row][column] == null) {
 
                    return false;

                }
 
                // Remove the patient from the bed.

                occupiedBeds[row][column] = null;
 
                return true;

            }

        }

    }
 
    // Bed number was not found.

    return false;

}
 
/*

* Displays all beds that are currently available.

*/

public void displayAvailableBeds() {
 
    System.out.println();

    System.out.println("===== AVAILABLE BEDS =====");
 
    int availableCount = 0;
 
    for (int row = 0; row < beds.length; row++) {
 
        for (int column = 0;

             column < beds[row].length;

             column++) {
 
            if (occupiedBeds[row][column] == null) {
 
                System.out.print(

                        beds[row][column] + " ");
 
                availableCount++;

            }

        }

    }
 
    System.out.println();
 
    System.out.println(

            "Total Available Beds: " + availableCount);

}
 
/*

* Displays all occupied beds

* together with the Patient ID.

*/

public void displayOccupiedBeds() {
 
    System.out.println();

    System.out.println("===== OCCUPIED BEDS =====");
 
    int occupiedCount = 0;
 
    for (int row = 0; row < beds.length; row++) {
 
        for (int column = 0;

             column < beds[row].length;

             column++) {
 
            if (occupiedBeds[row][column] != null) {
 
                System.out.println(

                        beds[row][column]

                        + " - Patient: "

                        + occupiedBeds[row][column]);
 
                occupiedCount++;

            }

        }

    }
 
    if (occupiedCount == 0) {
 
        System.out.println(

                "There are no occupied beds.");

    }
 
    System.out.println(

            "Total Occupied Beds: " + occupiedCount);

}
 
/*

* Returns the number of occupied beds.

*/

public int getOccupiedBedCount() {
 
    int count = 0;
 
    for (int row = 0; row < beds.length; row++) {
 
        for (int column = 0;

             column < beds[row].length;

             column++) {
 
            if (occupiedBeds[row][column] != null) {
 
                count++;

            }

        }

    }
 
    return count;

}
 
/*

* Returns the number of available beds.

*/

public int getAvailableBedCount() {
 
    int count = 0;
 
    for (int row = 0; row < beds.length; row++) {
 
        for (int column = 0;

             column < beds[row].length;

             column++) {
 
            if (occupiedBeds[row][column] == null) {
 
                count++;

            }

        }

    }
 
    return count;

}

/*
* Checks whether a patient already
* has a hospital bed.
*/
public boolean patientHasBed(String patientId) {
 
    for (int row = 0; row < occupiedBeds.length; row++) {
 
        for (int column = 0;
             column < occupiedBeds[row].length;
             column++) {
 
            if (occupiedBeds[row][column] != null
                        && occupiedBeds[row][column]
                    .equalsIgnoreCase(patientId)) {
 
                return true;
            }
        }
    }
 
    return false;
}

/*
* Releases the bed occupied
* by a specific patient.
*/
    public boolean releaseBedByPatientId(String patientId) {
 
        for (int row = 0;
                row < occupiedBeds.length;
                row++) {

            for (int column = 0;
                    column < occupiedBeds[row].length;
                    column++) {

                    if (occupiedBeds[row][column] != null
                    && occupiedBeds[row][column]
                                        .equalsIgnoreCase(patientId)) {

                            occupiedBeds[row][column] = null;

                            return true;
                        }
                    }
                }

            return false;
    }
    
    /*
* Checks whether a specific bed
* is currently occupied.
*/
    public boolean isBedOccupied(String bedNumber) {

        for (int row = 0;
                row < beds.length;
                row++) {

            for (int column = 0;
                    column < beds[row].length;
                    column++) {

                if (beds[row][column]
                        .equalsIgnoreCase(bedNumber)) {

                    return occupiedBeds[row][column]
                            != null;
                }
            }
        }

        return false;
    }
 
}
