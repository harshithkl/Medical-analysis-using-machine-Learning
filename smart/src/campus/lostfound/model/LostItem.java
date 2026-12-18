package campus.lostfound.model;

/**
 * Concrete Item subclass representing a lost item reported on campus.
 */
public class LostItem extends Item {
    private static final long serialVersionUID = 1L;

    private String lostDate;
    private String reporterName;
    private String contactInfo;

    public LostItem(String itemId, String itemName, String category, String description,
                    String location, String status, String reportedDate,
                    String lostDate, String reporterName, String contactInfo) {
        super(itemId, itemName, category, description, location, status, reportedDate);
        this.lostDate = lostDate;
        this.reporterName = reporterName;
        this.contactInfo = contactInfo;
    }

    public String getLostDate() {
        return lostDate;
    }

    public void setLostDate(String lostDate) {
        this.lostDate = lostDate;
    }

    public String getReporterName() {
        return reporterName;
    }

    public void setReporterName(String reporterName) {
        this.reporterName = reporterName;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    @Override
    public String getItemType() {
        return "LOST";
    }

    @Override
    public void displayDetails() {
        System.out.println("+--------------------------------------------------------------+");
        System.out.println("|                    LOST ITEM RECORD                          |");
        System.out.println("+--------------------------------------------------------------+");
        printCommonDetails();
        System.out.println("  Date Lost     : " + lostDate);
        System.out.println("  Reported By   : " + reporterName);
        System.out.println("  Campus Contact: " + contactInfo);
        System.out.println("+--------------------------------------------------------------+");
    }
}
