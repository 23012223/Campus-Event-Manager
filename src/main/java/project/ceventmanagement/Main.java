
package project.ceventmanagement;

import java.util.Scanner;

public class Main {
//scanner obeject is only accessible within the class
private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        EventManager eventManager = new EventManager();

        // Load saved data when the program starts
        eventManager.loadData();

        
        boolean running = true;
        while (running) {
            System.out.println("Select your role:");
            System.out.println("1. Student");
            System.out.println("2. Staff");
            System.out.println("0. Exit");

            
            int choice = InputValid.readInt(scanner, "Enter choice: ");
            
            switch (choice) {
                case 1:
                    
                    String studentId = InputValid.readNonEmptyString(scanner, "Enter Student ID: ");
                    String studentName = InputValid.readNonEmptyString(scanner, "Enter Student Name: ");
                    Student student = new Student(studentId, studentName);
                    student.displayMenu(eventManager, scanner);
                    
                break;

                case 2:
                    
                    String staffId = InputValid.readNonEmptyString(scanner, "Enter Staff ID: ");
                    String staffName =InputValid.readNonEmptyString(scanner, "Enter Staff Name: ");
                    Staff staff = new Staff(staffId, staffName);
                    staff.displayMenu(eventManager,scanner);

                break;

                case 0:

                    eventManager.saveData();
                    System.out.println("Data saved successfully.");
                    System.out.println("Thank you for using the system.");
                    running = false;
                    
                break;

                default:

                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}