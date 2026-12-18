package campus.lostfound.model;

/**
 * Concrete Item subclass representing a found item turned in on campus.
 */
public class FoundItem extends Item {
    private static final long serialVersionUID = 1L;

    private String foundDate;
    private String finderName;
    private String contactInfo;
    private String depositedAt;

    public FoundItem(String itemId, String itemName, String category, String description,
                     String location, String status, String reportedDate,
                     String foundDate, String finderName, String contactInfo, String depositedAt) {
        super(itemId, itemName, category, description, location, status, reportedDate);
        this.foundDate = foundDate;
        this.finderName = finderName;
        this.contactInfo = contactInfo;
        this.depositedAt = depositedAt;
    }

    public String getFoundDate() {
        return foundDate;
    }

    public void setFoundDate(String foundDate) {
        this.foundDate = foundDate;
    }

    public String getFinderName() {
        return finderName;
    }

    public void setFinderName(String finderName) {
        this.finderName = finderName;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public String getDepositedAt() {
        return depositedAt;
    }

    public void setDepositedAt(String depositedAt) {
        this.depositedAt = depositedAt;
    }

    @Override
    public String getItemType() {
        return "FOUND";
    }

    @Override
    public void displayDetails() {
        System.out.println("+--------------------------------------------------------------+");
        System.out.println("|                    FOUND ITEM RECORD                         |");
        System.out.println("+--------------------------------------------------------------+");
        printCommonDetails();
        System.out.println("  Date Found    : " + foundDate);
        System.out.println("  Found By      : " + finderName);
        System.out.println("  Campus Contact: " + contactInfo);
        System.out.println("  Deposited At  : " + depositedAt);
        System.out.println("+--------------------------------------------------------------+");
    }
}
