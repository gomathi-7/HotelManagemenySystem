package hotel.models;

/**
 * Room model. Provides both String-based and enum-based accessors for
 * backward compatibility with older UI/DAO code that used Strings.
 */
public class Room {
    // Use shared enums in hotel.models (RoomType, RoomStatus)

    private int roomNo;
    private String typeString;       // e.g. "standard", "deluxe"
    private RoomType typeEnum;
    private double price;
    private RoomStatus statusEnum;
    private boolean ac;
    private int capacity;

    // Primary constructor using enums
    public Room(int roomNo, RoomType typeEnum, double price, RoomStatus statusEnum) {
        this.roomNo = roomNo;
        this.typeEnum = typeEnum;
        this.typeString = typeEnum != null ? typeEnum.toString() : null;
        this.price = price;
        this.statusEnum = statusEnum;
    }

    // Compatibility constructor: accepts raw strings from old code/db
    public Room(int roomNo, String typeString, double price, String statusString) {
        this.roomNo = roomNo;
        this.typeString = typeString;
        try {
            this.typeEnum = RoomType.fromString(typeString);
        } catch (Exception e) {
            this.typeEnum = RoomType.STANDARD;
        }
        this.price = price;
        try {
            this.statusEnum = RoomStatus.valueOf(statusString.toUpperCase());
        } catch (Exception e) {
            this.statusEnum = RoomStatus.AVAILABLE;
        }
    }

    // Additional constructor used by some UI code (keeps both forms)
    public Room(int roomNo, String typeString, RoomType typeEnum, double price, RoomStatus statusEnum) {
        this.roomNo = roomNo;
        this.typeString = typeString;
        this.typeEnum = typeEnum != null ? typeEnum : RoomType.fromString(typeString);
        this.price = price;
        this.statusEnum = statusEnum;
    }

    // New constructor including AC flag and capacity
    public Room(int roomNo, String typeString, double price, String statusString, boolean ac, int capacity) {
        this.roomNo = roomNo;
        this.typeString = typeString;
        try { this.typeEnum = RoomType.fromString(typeString); } catch (Exception e) { this.typeEnum = RoomType.STANDARD; }
        this.price = price;
        try { this.statusEnum = RoomStatus.valueOf(statusString.toUpperCase()); } catch (Exception e) { this.statusEnum = RoomStatus.AVAILABLE; }
        this.ac = ac;
        this.capacity = capacity;
    }

    // Basic accessors
    public int getRoomNo() { return roomNo; }

    // Backwards-compatible aliases expected by older code
    public int getId() { return getRoomNo(); }

    public String getRoomNumber() { return String.valueOf(roomNo); }

    public void setRoomNumber(String roomNumber) {
        try { this.roomNo = Integer.parseInt(roomNumber); } catch (Exception e) { /* ignore */ }
    }

    // String-based getters for UI compatibility
    public String getType() { return typeString; }
    public String getStatus() { return statusEnum != null ? statusEnum.toString() : null; }

    public boolean isAc() { return ac; }
    public int getCapacity() { return capacity; }

    // Enum-based getters for DAO/business logic
    public RoomType getRoomType() { return typeEnum; }
    public RoomStatus getRoomStatus() { return statusEnum; }

    public double getPrice() { return price; }

    // Mutators
    public void setStatus(RoomStatus statusEnum) { this.statusEnum = statusEnum; }
    public void setStatus(String statusString) {
        try { this.statusEnum = RoomStatus.valueOf(statusString.toUpperCase()); }
        catch (Exception e) { this.statusEnum = RoomStatus.AVAILABLE; }
    }

    // Backwards-compatible setters
    public void setType(RoomType t) {
        if (t != null) this.typeString = t.toString();
        try { this.typeEnum = RoomType.fromString(typeString); } catch (Exception e) { /* ignore */ }
    }

    public void setPrice(double price) { this.price = price; }

    public void setAc(boolean ac) { this.ac = ac; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    @Override
    public String toString() {
        return String.format("%d: %s (%s)", roomNo, typeString, statusEnum);
    }
}
