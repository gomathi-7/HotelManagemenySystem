package hotel.models;

public enum RoomType {
    SINGLE,
    DOUBLE,
    TWO_SHARING,
    THREE_SHARING,
    STANDARD,
    DELUXE,
    SUITE,
    EXECUTIVE;

    public static RoomType fromString(String type) {
        if (type == null) return STANDARD;
        String t = type.trim().toUpperCase().replace(' ', '_').replace('-', '_');
        try {
            return valueOf(t);
        } catch (IllegalArgumentException e) {
            // fallback: try without underscores
            t = t.replace("_", "");
            for (RoomType rt : values()) {
                if (rt.name().equalsIgnoreCase(t) || rt.name().replace("_", "").equalsIgnoreCase(t)) return rt;
            }
            return STANDARD;
        }
    }

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}