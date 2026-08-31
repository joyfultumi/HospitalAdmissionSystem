/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.medicare.hospitaladmissionsystem;
import java.util.Scanner;
/**
 *
 * @author tumithobejane
 */
public class Validation {
 
    /*
     * The try-catch prevents the program
     * from crashing when letters or other
     * invalid values are entered.
     */
    public static int getInteger(
            Scanner scanner,
            String message) {
 
        while (true) {
 
            try {
 
                System.out.print(message);
 
                int number =
                        Integer.parseInt(
                                scanner.nextLine());
 
                return number;
 
            } catch (NumberFormatException e) {
 
                System.out.println(
                        "Invalid input. Please enter a number.");
            }
        }
    }
 
 
    /*
     * Reads an integer that must be
     * between a minimum and maximum value.
     */
    public static int getIntegerInRange(
            Scanner scanner,
            String message,
            int minimum,
            int maximum) {
 
        while (true) {
 
            int number =
                    getInteger(
                            scanner,
                            message);
 
            if (number >= minimum
&& number <= maximum) {
 
                return number;
            }
 
            System.out.println(
                    "Please enter a number between "
                    + minimum
                    + " and "
                    + maximum
                    + ".");
        }
    }
 
 
    /*
     * Reads text that cannot be empty.
     */
    public static String getRequiredString(
            Scanner scanner,
            String message) {
 
        while (true) {
 
            System.out.print(message);
 
            String value =
                    scanner.nextLine();
 
            if (!value.trim().isEmpty()) {
 
                return value.trim();
            }
 
            System.out.println(
                    "This field cannot be empty.");
        }
    }
 
 
    /*
     * Reads and validates a hospital
     * bed number.
     *
     * Valid bed numbers are B01 to B20.
     */
    public static String getValidBedNumber(
            Scanner scanner,
            String message) {
 
        while (true) {
 
            System.out.print(message);
 
            String bedNumber =
                    scanner.nextLine()
                            .trim()
                            .toUpperCase();
 
            if (bedNumber.matches(
                    "B(0[1-9]|1[0-9]|20)")) {
 
                return bedNumber;
            }
 
            System.out.println(
                    "Invalid bed number. Enter B01 to B20.");
        }
    }
    
    /*
* Only Y or N will be accepted.
*/
        public static String getYesNo(
                Scanner scanner,
                String message) {

            while (true) {

                System.out.print(message);

                String answer =
                        scanner.nextLine()
                                .trim()
                                .toUpperCase();

                if (answer.equals("Y")
                        || answer.equals("N")) {

                    return answer;
                }

                System.out.println(
                        "Invalid input. Please enter Y or N.");
            }
        }
}
