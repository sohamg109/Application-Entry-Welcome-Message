
import java.util.*;

/**
 * UseCase5BookingRequestQueue
 *
 * This class demonstrates handling booking requests using a Queue
 * to ensure First-Come-First-Served (FIFO) ordering.
 * No inventory updates are performed at this stage.
 *
 * @author Soham
 * @version 5.0
 */

// Reservation class (represents a booking request)
class Reservation {
    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void displayReservation() {
        System.out.println("Guest: " + guestName + " | Requested Room: " + roomType);
    }
}

// Booking Queue Manager
class BookingRequestQueue {
    private Queue<Reservation> queue;

    public BookingRequestQueue() {
        queue = new LinkedList<>();
    }

    // Add booking request
    public void addRequest(Reservation reservation) {
        queue.offer(reservation);
        System.out.println("Request added for " + reservation.getGuestName());
    }

    // Display all requests in order
    public void displayQueue() {
        System.out.println("\n--- Booking Request Queue (FIFO Order) ---\n");

        if (queue.isEmpty()) {
            System.out.println("No booking requests in queue.");
            return;
        }

        for (Reservation r : queue) {
            r.displayReservation();
        }
    }
}

// Main Class
public class ApplicationEntryWelcomeMessage {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("   Welcome to Book My Stay App");
        System.out.println("   Hotel Booking System v5.0");
        System.out.println("====================================");

        // Initialize booking queue
        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        // Simulating guest booking requests
        Reservation r1 = new Reservation("Soham", "Single Room");
        Reservation r2 = new Reservation("Nandana", "Suite Room");
        Reservation r3 = new Reservation("Rahul", "Double Room");

        // Add requests to queue (FIFO)
        bookingQueue.addRequest(r1);
        bookingQueue.addRequest(r2);
        bookingQueue.addRequest(r3);

        // Display queue (order preserved)
        bookingQueue.displayQueue();

        System.out.println("\nAll requests are queued and waiting for processing.");
        System.out.println("No rooms have been allocated yet.");

        System.out.println("\nApplication terminated successfully.");
    }
}