package project.ceventmanagement;

public abstract class User {
//Only accesible within the same package
protected String userID;
protected String name;

    public User(String userID, String name) {
        this.userID = userID;
        this.name = name;
    }

    //getter method
    public String getUserID() {
        return userID;
    }

    public String getName() {
        return name;
    }
//abstract method
    public abstract void displayMenu(EventManager eventManager, java.util.Scanner scanner);
}
