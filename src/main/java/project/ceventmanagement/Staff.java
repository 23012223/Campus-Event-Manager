package project.ceventmanagement;

import java.util.Scanner;

//using Inheritance from User
public class Staff extends User {

    public Staff(String userID, String name) {
        super(userID, name);
    }

    @Override
    public void displayMenu(EventManager eventManager, Scanner scanner) {

        boolean loggedIn = true;

        while (loggedIn) {

            System.out.println("<----STAFF MENU---->");
            System.out.println("Welcome " + name);

            System.out.println("");
            System.out.println("1. Create Event");
            System.out.println("2. Update Event");
            System.out.println("3. Cancel Event");
            System.out.println("4. View All Events");
            System.out.println("5. View Participants and Waitlists");
            System.out.println("6. Search Events");
            System.out.println("7. Sort Events");
            System.out.println("0. Logout");
            System.out.println("");

            int choice = InputValid.readInt(scanner, "Enter choice: ");
            switch (choice) {
                case 1:

                    eventManager.createEvent(scanner);

                break;

                case 2:

                    eventManager.updateEvent(scanner);

                break;

                case 3:

                    eventManager.cancelEvent(scanner);

                break;

                case 4:

                    eventManager.displayAllEvents();

                break;

                case 5:

                    eventManager.displayParticipantsAndWaitlists();

                break;

                case 6:

                    eventManager.searchEvents(scanner);

                break;

                case 7:

                    eventManager.sortEvents(scanner);

                break;

                case 0:

                    loggedIn = false;
                    System.out.println("Staff logged out.");

                break;

                default:

                    System.out.println("Invalid choice.");
            }
        }
    }
}