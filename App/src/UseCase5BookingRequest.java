import java.util.*;

enum RoomType {
    SLEEPER,
    AC,
    DELUXE
}

class Reservation {
    private String guestName;
    private RoomType roomType;
    private int numberOfRooms;

    public Reservation(String guestName, RoomType roomType, int numberOfRooms) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.numberOfRooms = numberOfRooms;
    }

    public String getGuestName() {
        return guestName;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public void display() {
        System.out.println("Guest: " + guestName +
                " | Room Type: " + roomType +
                " | Rooms Requested: " + numberOfRooms);
    }
}

class BookingRequestQueue {
    private Queue<Reservation> queue;

    public BookingRequestQueue() {
        this.queue = new LinkedList<>();
    }

    public void addRequest(Reservation reservation) {
        queue.offer(reservation);
        System.out.println("Request added for " + reservation.getGuestName());
    }

    public Reservation viewNextRequest() {
        return queue.peek();
    }

    public void displayAllRequests() {
        if (queue.isEmpty()) {
            System.out.println("No booking requests in queue.");
            return;
        }

        System.out.println("\nBooking Requests in Queue (FIFO Order):\n");
        for (Reservation r : queue) {
            r.display();
        }
    }

    public int getSize() {
        return queue.size();
    }
}

public class UseCase5BookingRequest{

    public static void main(String[] args) {

        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        Reservation r1 = new Reservation("Alice", RoomType.SLEEPER, 1);
        Reservation r2 = new Reservation("Bob", RoomType.AC, 2);
        Reservation r3 = new Reservation("Charlie", RoomType.DELUXE, 1);
        Reservation r4 = new Reservation("Diana", RoomType.AC, 1);

        bookingQueue.addRequest(r1);
        bookingQueue.addRequest(r2);
        bookingQueue.addRequest(r3);
        bookingQueue.addRequest(r4);

        bookingQueue.displayAllRequests();

        System.out.println("\nNext request to process:");
        Reservation next = bookingQueue.viewNextRequest();
        if (next != null) {
            next.display();
        }

    }
}