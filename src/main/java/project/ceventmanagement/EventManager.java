
package project.ceventmanagement;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventManager {

    private Map<Integer, Event> events;
    private static final String EVENTS_FILE = "events.txt";
    private static final String REGISTRATIONS_FILE = "registrations.txt";
    private static final String WAITLIST_FILE = "waitlists.txt";
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

    public EventManager() {
        events = new HashMap<>();
    }

    //Create Event
    public void createEvent(java.util.Scanner scanner) {
        
        System.out.println("");
        System.out.println("******** CREATE EVENT ********");
        
        int EID;
        
        while (true) {
            EID = InputValid.readPositiveInt(scanner, "Enter Event ID: ");

            if (events.containsKey(EID)) {

                System.out.println("Error: Event ID already exists.");

            } else{
            break;
            }
        }

        String EName = InputValid.readNonEmptyString(scanner, "Enter Event Name: ");
        LocalDate EDate = InputValid.readDate(scanner);
        LocalTime ETime = InputValid.readTime(scanner);
        String Location = InputValid.readNonEmptyString(scanner, "Enter Location: ");
        int MaxParticipants = InputValid.readPositiveInt(scanner, "Enter Maximum Participants: ");

        Event event = new Event(EID, EName, EDate, ETime, Location, MaxParticipants);

        events.put(EID, event);

        saveData();

        System.out.println("Event created successfully.");
    }


    //Update Event
    public void updateEvent(java.util.Scanner scanner) {
        
        System.out.println("");
        System.out.println("******** UPDATE EVENT ********");

        int eventId = InputValid.readPositiveInt(scanner, "Enter Event ID: ");

        Event event = events.get(eventId);

        if (event == null) {
            System.out.println("Error: Event does not exist.");

            return;
        }

        boolean updating = true;
        while (updating) {

            System.out.println("What would you like to update?");
            System.out.println("1. Event Name");
            System.out.println("2. Event Time");
            System.out.println("3. Location");
            System.out.println("0. Finish");


            int choice = InputValid.readInt(scanner, "Enter choice: ");
            switch (choice) {
                case 1:

                    String newName = InputValid.readNonEmptyString(scanner, "Enter new Event Name: ");
                    event.setEventName(newName);
                    System.out.println("Event name updated.");

                break;

                case 2:

                    LocalTime newTime = InputValid.readTime(scanner);
                    event.setEventTime(newTime);
                    System.out.println("Event time updated.");

                break;

                case 3:

                    String newLocation = InputValid.readNonEmptyString(scanner, "Enter new Location: ");
                    event.setLocation(newLocation);
                    System.out.println("Event location updated.");

                break;

                case 0:

                    updating = false;

                break;

                default:

                    System.out.println("Invalid choice.");
            }
        }

        saveData();

        System.out.println("Event update completed.");
    }


    //Cancel Event
    public void cancelEvent(java.util.Scanner scanner) {

        System.out.println("******** CANCEL EVENT ********");
        
        int eventId = InputValid.readPositiveInt(scanner, "Enter Event ID: ");
        
        Event event = events.get(eventId);

        if (event == null) {
            System.out.println("Error: Event does not exist.");
            
            return;
        }

        System.out.println("You are cancelling: " + event.getEventName());

        System.out.print("Are you sure? (Y/N): ");

        String confirmation = scanner.nextLine().trim();

        if(confirmation.equalsIgnoreCase("Y")){
            events.remove(eventId);
            saveData();
            System.out.println("Event cancelled successfully.");

        } else{
            System.out.println("Event cancellation aborted.");
        }
    }


    //Display all events
    public void displayAllEvents() {

        if (events.isEmpty()) {
            System.out.println("No events are currently available.");

            return;
        }

        System.out.println("******** ALL EVENTS ********");

        List<Event> eventList = new ArrayList<>(events.values());
        
        eventList.sort(Comparator.comparing(Event::getEventDate).thenComparing(Event::getEventName));
        
        for (Event event : eventList) {
            event.displayDetails();
        }
    }


    //Display participants and waitlists
    public void displayParticipantsAndWaitlists() {
        
        if (events.isEmpty()) {
            System.out.println("No events available.");

            return;
        }

        System.out.println("**** PARTICIPANTS & WAITLISTS ****");

        for (Event event : events.values()) {
            System.out.println("Event: "+ event.getEventName()+ " (ID: " + event.getEventId());

            System.out.println("Registered Students:");

            if (event.getRegisteredStudents().isEmpty()) {
                System.out.println("None");
            } else{
                for (String student : event.getRegisteredStudents()) {
                    System.out.println(" - " + student);
                }
            }

            System.out.println("Waitlist:");

            if (event.getWaitlist().isEmpty()) {
                System.out.println("None");
            } else{
                for (String student : event.getWaitlist()) {
                    System.out.println(" - " + student);
                }
            }
        }
    }


    //Register Student
    public void registerStudent(String studentId, java.util.Scanner scanner) {
        System.out.println("********* REGISTER FOR EVENT *********");

        int eventId = InputValid.readPositiveInt(scanner, "Enter Event ID: ");

        Event event = events.get(eventId);

        if (event == null) {
            System.out.println("Error: Event does not exist.");

            return;
        }
        //Display whichever condition has been made true
        if (event.getRegisteredStudents().contains(studentId) || event.getWaitlist().contains(studentId)) {
            System.out.println("Error: You are already registered " + "or waitlisted for this event.");

            return;
        }

        if (event.getRegisteredStudents().size() < event.getMaxParticipants()) {
            event.getRegisteredStudents().add(studentId);
            System.out.println("Registration successful!");
            
        } else{
            event.getWaitlist().offer(studentId);
            System.out.println("Event is full.");
            System.out.println("You have been added to the waitlist.");
        }

        saveData();
    }


    //Cancel Registration
    public void cancelRegistration(String studentId, java.util.Scanner scanner) {
        System.out.println("********* CANCEL REGISTRATION *********");

        int eventId = InputValid.readPositiveInt(scanner, "Enter Event ID: ");
        
        Event event = events.get(eventId);
        if (event == null) {
            System.out.println("Error: Event does not exist.");

            return;
        }

        //Student is registered
        
        if (event.getRegisteredStudents()
                .contains(studentId)) {

            event.getRegisteredStudents()
                    .remove(studentId);

            System.out.println(
                    "Registration cancelled."
            );

            //Start promotion in a separate thread
            if (!event.getWaitlist().isEmpty()) {

                Thread promotionThread = new Thread(new Promotion(event, this));
                promotionThread.start();

            } else{
                saveData();
            }

            return;
        }


        //Student is waitlisted
        if (event.getWaitlist().contains(studentId)) {
            event.getWaitlist().remove(studentId);
            System.out.println("Your waitlist entry has been cancelled.");
            saveData();

            return;
        }


        System.out.println("You do not have a registration " + "or waitlist entry for this event.");
    }


    //View Student Registration status
    public void viewStudentRegistrationStatus(String studentId) {

        System.out.println("********* REGISTRATION STATUS *********");

        boolean found = false;
        for (Event event : events.values()) {

            if (event.getRegisteredStudents().contains(studentId)) {
                System.out.println(event.getEventName() + " - REGISTERED");
                found = true;

            } else 
                if (event.getWaitlist().contains(studentId)) {
                System.out.println(event.getEventName() + " - WAITLISTED");
                found = true;
            }
        }

        if (!found) {
            System.out.println("You have no event registrations.");
        }
    }


    //Search Events
    public void searchEvents(java.util.Scanner scanner) {
        System.out.println("********* SEARCH EVENTS *********");
        System.out.println("1. Search by Event Name");
        System.out.println("2. Search by Event Date");
        
        int choice = InputValid.readInt(scanner, "Enter choice: ");
        boolean found = false;

        switch (choice) {
            case 1:

                String searchName = InputValid.readNonEmptyString(scanner, "Enter event name: ");
                for (Event event : events.values()) {
                    if (event.getEventName().toLowerCase().contains(searchName.toLowerCase())) {
                        event.displayDetails();
                        
                        found = true;
                    }
                }

            break;

            case 2:

                LocalDate searchDate = InputValid.readDate(scanner);

                for (Event event : events.values()) {
                    if (event.getEventDate().equals(searchDate)) {
                        event.displayDetails();

                        found = true;
                    }
                }

            break;

            default:

                System.out.println("Invalid search option.");

                return;
        }

        if (!found) {System.out.println("No matching events found.");
        }
    }


    //Sort Events
    public void sortEvents(java.util.Scanner scanner) {
        System.out.println("********* SORT EVENTS *********");
        System.out.println("1. Sort by Event Name");
        System.out.println("2. Sort by Event Date");

        int choice = InputValid.readInt(scanner, "Enter choice: ");
        List<Event> eventList = new ArrayList<>(events.values());

        switch (choice) {

            case 1:
                eventList.sort(Comparator.comparing(Event::getEventName));

            break;

            case 2:
                eventList.sort(Comparator.comparing(Event::getEventDate));

            break;

            default:
                System.out.println("Invalid sorting option.");

                return;
        }

        System.out.println("Sorted Events:");

        for (Event event : eventList) {
            event.displayDetails();
        }
    }


    //Save all data
    public synchronized void saveData() {
        saveEvents();
        saveRegistrations();
        saveWaitlists();
    }


    //Save Events
    private void saveEvents() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(EVENTS_FILE))) {

            for (Event event : events.values()) {
                writer.println(event.getEventId() + "|" + event.getEventName() + "|" + event.getEventDate().format(DATE_FORMAT) 
                        + "|" + event.getEventTime().format(TIME_FORMAT) + "|" + event.getLocation() + "|" + event.getMaxParticipants());
            }
        } catch (IOException e) {
            System.out.println("Error saving events: " + e.getMessage());
        }
    }


    //Save Registration
    private void saveRegistrations() {

        try (PrintWriter writer = new PrintWriter(new FileWriter(REGISTRATIONS_FILE))) {
           
            for (Event event : events.values()) {
                for (String studentId : event.getRegisteredStudents()) {

                    writer.println(event.getEventId() + "|" + studentId);
                }
            }

        } catch (IOException e) {
            System.out.println("Error saving registrations: " + e.getMessage());
        }
    }


    //Save Waitlist 
    private void saveWaitlists() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(WAITLIST_FILE))) {

            for (Event event : events.values()) {
                for (String studentId : event.getWaitlist()) {

                    writer.println(event.getEventId() + "|" + studentId);
                }
            }

        } catch (IOException e) {
            System.out.println("Error saving waitlists: " + e.getMessage());
        }
    }


    //Load all data
    public void loadData() {
        loadEvents();
        loadRegistrations();
        loadWaitlists();
    }


    //Load Events
    private void loadEvents() {
        File file = new File(EVENTS_FILE);
        
        if (!file.exists()) {     
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 6) {
                        continue;
                    }

                    int EID = Integer.parseInt(data[0]);
                    String EName = data[1];
                    LocalDate EDate = LocalDate.parse(data[2], DATE_FORMAT);
                    LocalTime ETime = LocalTime.parse(data[3], TIME_FORMAT);
                    String Location = data[4];
                    int MaxParticipants = Integer.parseInt(data[5]);

                    Event event = new Event(EID, EName, EDate, ETime, Location, MaxParticipants);

                    events.put(EID, event);

                } catch (NumberFormatException e) {
                    System.out.println("Skipped invalid event record.");
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading events: " + e.getMessage());
        }
    }


    //Load Registration
    private void loadRegistrations() {
        File file = new File(REGISTRATIONS_FILE);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|");

                if (data.length != 2) {
                    continue;
                }

                try {
                    int EID = Integer.parseInt(data[0]);
                    String studentID = data[1];
                    Event event = events.get(EID);

                    if (event != null && !event.getRegisteredStudents().contains(studentID)) {
                        event.getRegisteredStudents().add(studentID);
                    }

                } catch (NumberFormatException e) {

                    System.out.println("Invalid registration record.");
                }
            }

        } catch (IOException e) {

            System.out.println("Error loading registrations: " + e.getMessage());
        }
    }


    //Load waitlist
    private void loadWaitlists() {

        File file = new File(WAITLIST_FILE);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|");

                if (data.length != 2) {
                    continue;
                }

                try {
                    int EID = Integer.parseInt(data[0]);
                    String studentID = data[1];

                    Event event = events.get(EID);

                    if (event != null && !event.getWaitlist().contains(studentID)) {
                        event.getWaitlist().offer(studentID);
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Invalid waitlist record.");
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading waitlists: " + e.getMessage());
        }
    }
}