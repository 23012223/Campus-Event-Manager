
package project.ceventmanagement;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Event {
//Encapsulation
    private int EID;
    private String EName;
    private LocalDate EDate;
    private LocalTime ETime;
    private String Location;
    private int MaxParticipants;

    private ArrayList<String> registeredStudents;
    private Queue<String> waitlist;

    //Using getters and setters methods
    public Event(int EID, String EName, LocalDate EDate, LocalTime ETime, String Location, int MaxParticipants) {

        this.EID = EID;
        this.EName = EName;
        this.EDate = EDate;
        this.ETime = ETime;
        this.Location = Location;
        this.MaxParticipants = MaxParticipants;

        registeredStudents = new ArrayList<>();
        waitlist = new LinkedList<>();
    }

    public int getEventId() {
        return EID;
    }

    public String getEventName() {
        return EName;
    }

    public LocalDate getEventDate() {
        return EDate;
    }

    public LocalTime getEventTime() {
        return ETime;
    }

    public String getLocation() {
        return Location;
    }

    public int getMaxParticipants() {
        return MaxParticipants;
    }

    public ArrayList<String> getRegisteredStudents() {
        return registeredStudents;
    }

    public Queue<String> getWaitlist() {
        return waitlist;
    }

    public void setEventName(String eventName) {
        this.EName = eventName;
    }

    public void setEventTime(LocalTime eventTime) {
        this.ETime = eventTime;
    }

    public void setLocation(String location) {
        this.Location = location;
    }

    public void displayDetails() {

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        System.out.println("");

        System.out.println("Event ID: " + EID);
        System.out.println("Event Name: " + EName);
        System.out.println("Date: " + EDate.format(dateFormatter));
        System.out.println("Time: " + ETime.format(timeFormatter));
        System.out.println("Location: " + Location);
        System.out.println("Maximum Participants: " + MaxParticipants);
        System.out.println("Registered Participants: " + registeredStudents.size());
        System.out.println("Waitlisted Students: " + waitlist.size());
        
    }
}