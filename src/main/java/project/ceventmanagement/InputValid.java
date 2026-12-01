
package project.ceventmanagement;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputValid {

    //Read an integer safely
    public static int readInt(Scanner scanner, String message) {

        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
                
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. " + "Please enter a valid number.");
            }
        }
    }

    //Read a positive integer
    public static int readPositiveInt(Scanner scanner, String message) {

        while (true) {
            int value = readInt(scanner, message);

            if (value > 0) {
                return value;
            }
            
            System.out.println("Value must be greater than zero.");
        }
    }


    //Read non-empty text
    public static String readNonEmptyString(Scanner scanner, String message) {

        while (true) {
            System.out.print(message);

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty.");
        }
    }


    //Read a date using dd/MM/yyyy
    public static LocalDate readDate(Scanner scanner) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        while (true) {
            System.out.print("Enter Event Date (dd/MM/yyyy): ");
            String input = scanner.nextLine().trim();

            try {
                return LocalDate.parse(input, formatter);

            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. " + "Please use dd/MM/yyyy.");
            }
        }
    }


    //Read a time using HH:mm
    public static LocalTime readTime(Scanner scanner) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        while (true) {
            System.out.print("Enter Event Time (HH:mm): ");
            String input = scanner.nextLine().trim();

            try {
                return LocalTime.parse(input, formatter);

            } catch (DateTimeParseException e) {
                System.out.println("Invalid time. " + "Please use HH:mm.");
            }
        }
    }
}