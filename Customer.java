package hotel.models;

import java.sql.Date;

/** Customer model with email support */
public class Customer {
    private int id;
    private String name;
    private String contact;
    private String email;
    private String address;
    private int roomNo;
    private Date checkin;
    private Date checkout;
    private boolean checkedIn;
    private String bookingStatus;

    public Customer(int id, String name, String contact, String email, String address, int roomNo, Date checkin, Date checkout) {
        this.id = id;
        this.name = name;
        this.contact = contact;
        this.email = email;
        this.address = address;
        this.roomNo = roomNo;
        this.checkin = checkin;
        this.checkout = checkout;
        this.checkedIn = false;
        this.bookingStatus = "ACTIVE";
    }

    public boolean isCheckedIn() { return checkedIn; }
    public void setCheckedIn(boolean checkedIn) { this.checkedIn = checkedIn; }

    public String getBookingStatus() { return bookingStatus; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public int getRoomNo() { return roomNo; }
    public void setRoomNo(int roomNo) { this.roomNo = roomNo; }
    
    public Date getCheckin() { return checkin; }
    public void setCheckin(Date checkin) { this.checkin = checkin; }
    
    public Date getCheckout() { return checkout; }
    public void setCheckout(Date checkout) { this.checkout = checkout; }

    @Override
    public String toString() {
        return name + " (Room " + roomNo + ")";
    }
}
