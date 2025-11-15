package hotel.models;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Payment {
    private int id;
    private int customerId;
    private int bookingId;
    private BigDecimal amount;
    private BigDecimal tax;
    private BigDecimal total;
    private Timestamp createdAt;

    public Payment(int id, int customerId, int bookingId, BigDecimal amount, BigDecimal tax, BigDecimal total, Timestamp createdAt) {
        this.id = id;
        this.customerId = customerId;
        this.bookingId = bookingId;
        this.amount = amount;
        this.tax = tax;
        this.total = total;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public int getCustomerId() { return customerId; }
    public int getBookingId() { return bookingId; }
    public BigDecimal getAmount() { return amount; }
    public BigDecimal getTax() { return tax; }
    public BigDecimal getTotal() { return total; }
    public Timestamp getCreatedAt() { return createdAt; }
}
