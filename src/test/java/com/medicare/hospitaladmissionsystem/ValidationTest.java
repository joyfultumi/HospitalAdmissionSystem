/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.medicare.hospitaladmissionsystem;

import java.util.Scanner;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author tumithobejane
 */

public class ValidationTest {
 
 
    /*

     * Tests valid integer input.

     */

    @Test

    public void testGetInteger() {
 
        Scanner scanner =

                new Scanner("25\n");
 
 
        int result =

                Validation.getInteger(

                        scanner,

                        "Enter number: ");
 
 
        assertEquals(

                25,

                result);

    }
 
 
    /*

     * Tests that invalid numeric input

     * is rejected and the next valid

     * number is accepted.

     */

    @Test

    public void testInvalidIntegerThenValidInteger() {
 
        Scanner scanner =

                new Scanner(

                        "abc\n30\n");
 
 
        int result =

                Validation.getInteger(

                        scanner,

                        "Enter number: ");
 
 
        assertEquals(

                30,

                result);

    }
 
 
    /*

     * Tests a value below the

     * allowed range.

     */

    @Test

    public void testIntegerBelowRange() {
 
        Scanner scanner =

                new Scanner(

                        "0\n1\n");
 
 
        int result =

                Validation.getIntegerInRange(

                        scanner,

                        "Select option: ",

                        1,

                        3);
 
 
        assertEquals(

                1,

                result);

    }
 
 
    /*

     * Tests a value above the

     * allowed range.

     */

    @Test

    public void testIntegerAboveRange() {
 
        Scanner scanner =

                new Scanner(

                        "5\n3\n");
 
 
        int result =

                Validation.getIntegerInRange(

                        scanner,

                        "Select option: ",

                        1,

                        3);
 
 
        assertEquals(

                3,

                result);

    }
 
 
    /*

     * Tests that blank input

     * is rejected.

     */

    @Test

    public void testRequiredString() {
 
        Scanner scanner =

                new Scanner(

                        "\nJohn\n");
 
 
        String result =

                Validation.getRequiredString(

                        scanner,

                        "Enter name: ");
 
 
        assertEquals(

                "John",

                result);

    }
 
 
    /*

     * Tests a valid bed number.

     */

    @Test

    public void testValidBedNumber() {
 
        Scanner scanner =

                new Scanner(

                        "B05\n");
 
 
        String result =

                Validation.getValidBedNumber(

                        scanner,

                        "Enter bed: ");
 
 
        assertEquals(

                "B05",

                result);

    }
 
 
    /*

     * Tests that lowercase

     * bed numbers are accepted.

     */

    @Test

    public void testLowercaseBedNumber() {
 
        Scanner scanner =

                new Scanner(

                        "b10\n");
 
 
        String result =

                Validation.getValidBedNumber(

                        scanner,

                        "Enter bed: ");
 
 
        assertEquals(

                "B10",

                result);

    }
 
 
    /*

     * Tests that an invalid bed

     * number is rejected.

     */

    @Test

    public void testInvalidBedThenValidBed() {
 
        Scanner scanner =

                new Scanner(

                        "B25\nB20\n");
 
 
        String result =

                Validation.getValidBedNumber(

                        scanner,

                        "Enter bed: ");
 
 
        assertEquals(

                "B20",

                result);

    }
 
 
    /*

     * Tests Yes/No validation.

     */

    @Test

    public void testYesNoValidation() {
 
        Scanner scanner =

                new Scanner(

                        "maybe\ny\n");
 
 
        String result =

                Validation.getYesNo(

                        scanner,

                        "Enter Y or N: ");
 
 
        assertEquals(

                "Y",

                result);

    }

}
 