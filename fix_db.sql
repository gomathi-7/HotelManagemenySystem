-- Re-create missing bookings table
CREATE TABLE IF NOT EXISTS bookings (
    id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT,
    room_no INT,
    checkin DATE NOT NULL,
    checkout DATE NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    status ENUM('ACTIVE', 'COMPLETED', 'CANCELLED') DEFAULT 'ACTIVE',
    FOREIGN KEY (customer_id) REFERENCES customers(id),
    FOREIGN KEY (room_no) REFERENCES rooms(room_no)
);