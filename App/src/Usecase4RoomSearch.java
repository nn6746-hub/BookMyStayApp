import java.util.*;

enum RoomType {
    SLEEPER,
    AC,
    DELUXE
}

class Room {
    private RoomType type;
    private double price;
    private List<String> amenities;

    public Room(RoomType type, double price, List<String> amenities) {
        this.type = type;
        this.price = price;
        this.amenities = amenities;
    }

    public RoomType getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public List<String> getAmenities() {
        return amenities;
    }

    public void displayDetails() {
        System.out.println("Room Type: " + type);
        System.out.println("Price: ₹" + price);
        System.out.println("Amenities: " + amenities);
        System.out.println("----------------------------");
    }
}

class Inventory {
    private Map<RoomType, Integer> availabilityMap = new HashMap<>();

    public void setAvailability(RoomType type, int count) {
        availabilityMap.put(type, count);
    }

    public int getAvailability(RoomType type) {
        return availabilityMap.getOrDefault(type, 0);
    }

    public Map<RoomType, Integer> getAllAvailability() {
        return Collections.unmodifiableMap(availabilityMap);
    }
}

class SearchService {
    private Inventory inventory;
    private Map<RoomType, Room> roomCatalog;

    public SearchService(Inventory inventory, Map<RoomType, Room> roomCatalog) {
        this.inventory = inventory;
        this.roomCatalog = roomCatalog;
    }

    public void searchAvailableRooms() {
        System.out.println("\nAvailable Rooms:\n");

        for (Map.Entry<RoomType, Integer> entry : inventory.getAllAvailability().entrySet()) {
            RoomType type = entry.getKey();
            int availableCount = entry.getValue();

            if (availableCount > 0) {
                Room room = roomCatalog.get(type);

                if (room != null) {
                    room.displayDetails();
                    System.out.println("Available Count: " + availableCount);
                    System.out.println("============================");
                }
            }
        }
    }
}

public class Usecase4RoomSearch {

    public static void main(String[] args) {

        Inventory inventory = new Inventory();
        inventory.setAvailability(RoomType.SLEEPER, 3);
        inventory.setAvailability(RoomType.AC, 0);       // Should NOT display
        inventory.setAvailability(RoomType.DELUXE, 2);

        Map<RoomType, Room> roomCatalog = new HashMap<>();

        roomCatalog.put(RoomType.SLEEPER,
                new Room(RoomType.SLEEPER, 1000,
                        Arrays.asList("Fan", "Basic Bed")));

        roomCatalog.put(RoomType.AC,
                new Room(RoomType.AC, 2000,
                        Arrays.asList("AC", "TV")));

        roomCatalog.put(RoomType.DELUXE,
                new Room(RoomType.DELUXE, 3500,
                        Arrays.asList("AC", "TV", "WiFi", "Mini Bar")));

        SearchService searchService = new SearchService(inventory, roomCatalog);

        System.out.println("Guest searching for available rooms...");
        searchService.searchAvailableRooms();
    }
}