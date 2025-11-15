package hotel.models;

import java.math.BigDecimal;

public class FoodMenu {
    private int id;
    private String mealTime;
    private String dishName;
    private BigDecimal price;
    private boolean available;
    private String description;
    private String imagePath;

    public FoodMenu(int id, String mealTime, String dishName, BigDecimal price, boolean available, String description, String imagePath) {
        this.id = id;
        this.mealTime = mealTime;
        this.dishName = dishName;
        this.price = price;
        this.available = available;
        this.description = description;
        this.imagePath = imagePath;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getMealTime() { return mealTime; }
    public void setMealTime(String mealTime) { this.mealTime = mealTime; }
    
    public String getDishName() { return dishName; }
    public void setDishName(String dishName) { this.dishName = dishName; }
    
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    @Override
    public String toString() {
        return dishName + " (" + mealTime + ") - $" + price;
    }
}
