package hotel.models;

public enum RoomStatus {
    AVAILABLE,
    BOOKED,
    OCCUPIED,
    MAINTENANCE;

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}