import java.util.*;

/**
 * UseCase6RoomAllocationService
 *
 * This class demonstrates booking confirmation and room allocation
 * with inventory synchronization and prevention of double booking.
 *
 * @author Soham
 * @version 6.0
 */

// ---------------- Reservation ----------------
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
}

// ---------------- Inventory ----------------
class RoomInventory {
    private Map<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public void decrement(String roomType) {
        inventory.put(roomType, inventory.get(roomType) - 1);
    }

    public void displayInventory() {
        System.out.println("\n--- Current Inventory ---");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}

// ---------------- Booking Queue ----------------
class BookingRequestQueue {
    private Queue<Reservation> queue = new LinkedList<>();

    public void addRequest(Reservation r) {
        queue.offer(r);
    }

    public Reservation getNextRequest() {
        return queue.poll();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

// ---------------- Booking Service ----------------
class BookingService {

    private RoomInventory inventory;

    // Map: RoomType -> Set of allocated room IDs
    private Map<String, Set<String>> allocatedRooms = new HashMap<>();

    // Global set to ensure uniqueness
    private Set<String> allRoomIds = new HashSet<>();

    public BookingService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    // Generate unique room ID
    private String generateRoomId(String roomType) {
        String id;
        do {
            id = roomType.substring(0, 2).toUpperCase() + "_" + (int)(Math.random() * 1000);
        } while (allRoomIds.contains(id));

        allRoomIds.add(id);
        return id;
    }

    // Process booking
    public void processBooking(Reservation r) {
        String type = r.getRoomType();

        System.out.println("\nProcessing booking for " + r.getGuestName());

        int available = inventory.getAvailability(type);

        if (available <= 0) {
            System.out.println("❌ No rooms available for " + type);
            return;
        }

        // Generate unique room ID
        String roomId = generateRoomId(type);

        // Store allocation
        allocatedRooms.putIfAbsent(type, new HashSet<>());
        allocatedRooms.get(type).add(roomId);

        // Update inventory immediately
        inventory.decrement(type);

        // Confirm booking
        System.out.println("✅ Booking Confirmed!");
        System.out.println("Guest: " + r.getGuestName());
        System.out.println("Room Type: " + type);
        System.out.println("Allocated Room ID: " + roomId);
    }

    public void displayAllocations() {
        System.out.println("\n--- Allocated Rooms ---");
        for (String type : allocatedRooms.keySet()) {
            System.out.println(type + " -> " + allocatedRooms.get(type));
        }
    }
}

// ---------------- Main Class ----------------
public class ApplicationEntryWelcomeMessage {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("   Welcome to Book My Stay App");
        System.out.println("   Hotel Booking System v6.0");
        System.out.println("====================================");

        // Initialize components
        RoomInventory inventory = new RoomInventory();
        BookingRequestQueue queue = new BookingRequestQueue();
        BookingService bookingService = new BookingService(inventory);

        // Add requests (FIFO)
        queue.addRequest(new Reservation("Soham", "Single Room"));
        queue.addRequest(new Reservation("Nandana", "Suite Room"));
        queue.addRequest(new Reservation("Guest3", "Single Room"));
        queue.addRequest(new Reservation("Guest4", "Single Room")); // should fail

        // Process queue
        while (!queue.isEmpty()) {
            Reservation r = queue.getNextRequest();
            bookingService.processBooking(r);
        }

        // Show results
        bookingService.displayAllocations();
        inventory.displayInventory();

        System.out.println("\nAll bookings processed successfully.");
    }
}