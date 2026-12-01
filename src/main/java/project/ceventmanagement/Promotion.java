
package project.ceventmanagement;

public class Promotion implements Runnable {
    private Event event;
    private EventManager eventManager;

    
    public Promotion(Event event, EventManager eventManager) {
        this.event = event;
        this.eventManager = eventManager;
    }

    @Override
    public void run() {
        
        try {
            // Simulate background processing
            Thread.sleep(1000);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            
            System.out.println("Promotion process interrupted.");

            return;
        }

        synchronized (event) {

            if (!event.getWaitlist().isEmpty() && event.getRegisteredStudents().size() < event.getMaxParticipants()) {
                String studentId = event.getWaitlist().poll();

                if (studentId != null) {
                    event.getRegisteredStudents().add(studentId);

                    System.out.println("");
                    System.out.println("AUTOMATIC PROMOTION");
                    System.out.println("Registration cancelled. Student " + studentId + " has been promoted" + "from the waitlist to the event.");         
                }
            }
        }
        // Save the complete system after promotion
        eventManager.saveData();
    }
}
