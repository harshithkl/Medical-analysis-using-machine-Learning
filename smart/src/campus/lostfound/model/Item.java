package campus.lostfound.model;

import java.io.Serializable;

/**
 * Abstract base class representing a campus lost or found item.
 * Demonstrates abstraction, encapsulation, and serialization support.
 */
public abstract class Item implements Serializable {
    private static final long serialVersionUID = 1L;

    private String itemId;
    private String itemName;
    private String category;
    private String description;
    private String location;
    private String status;
    private String reportedDate;

    public Item(String itemId, String itemName, String category,
                String description, String location, String status, String reportedDate) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.description = description;
        this.location = location;
        this.status = status;
        this.reportedDate = reportedDate;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReportedDate() {
        return reportedDate;
    }

    public void setReportedDate(String reportedDate) {
        this.reportedDate = reportedDate;
    }

    /**
     * Returns the specific record type ("LOST" or "FOUND").
     */
    public abstract String getItemType();

    /**
     * Displays full formatted details of the item in the console.
     */
    public abstract void displayDetails();

    /**
     * Prints common fields shared by all Item subclasses.
     */
    protected void printCommonDetails() {
        System.out.println("  Item ID       : " + itemId);
        System.out.println("  Record Type   : " + getItemType());
        System.out.println("  Item Name     : " + itemName);
        System.out.println("  Category      : " + category);
        System.out.println("  Description   : " + description);
        System.out.println("  Location      : " + location);
        System.out.println("  Status        : " + status);
        System.out.println("  Reported Date : " + reportedDate);
    }

    @Override
    public String toString() {
        return String.format("%-10s | %-6s | %-20s | %-16s | %-18s | %-10s",
                itemId,
                getItemType(),
                truncate(itemName, 20),
                truncate(category, 16),
                truncate(location, 18),
                status);
    }

    private String truncate(String value, int maxLen) {
        if (value == null) {
            return "";
        }
        if (value.length() <= maxLen) {
            return value;
        }
        return value.substring(0, maxLen - 3) + "...";
    }
}
