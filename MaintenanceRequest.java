package hotel.models;

import java.sql.Timestamp;

public class MaintenanceRequest {
    private int id;
    private int roomNo;
    private String requestType;
    private String description;
    private String assignedStaff;
    private String status;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public MaintenanceRequest(int id, int roomNo, String requestType, String description, String assignedStaff, String status, Timestamp createdAt, Timestamp updatedAt) {
        this.id = id;
        this.roomNo = roomNo;
        this.requestType = requestType;
        this.description = description;
        this.assignedStaff = assignedStaff;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() { return id; }
    public int getRoomNo() { return roomNo; }
    public String getRequestType() { return requestType; }
    public String getDescription() { return description; }
    public String getAssignedStaff() { return assignedStaff; }
    public String getStatus() { return status; }
    public Timestamp getCreatedAt() { return createdAt; }
    public Timestamp getUpdatedAt() { return updatedAt; }
}
