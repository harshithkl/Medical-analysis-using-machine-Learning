package campus.lostfound.main;

import campus.lostfound.exception.InvalidInputException;
import campus.lostfound.exception.ItemNotFoundException;
import campus.lostfound.interfaces.Searchable;
import campus.lostfound.model.FoundItem;
import campus.lostfound.model.Item;
import campus.lostfound.model.LostItem;
import campus.lostfound.service.LostFoundService;
import campus.lostfound.service.MatchingService;
import campus.lostfound.service.MatchingService.MatchResult;
import campus.lostfound.util.InputValidator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Console entry point for the Smart Campus Lost & Found Management System.
 */
public class CampusLostFoundApp {

    private final LostFoundService service;
    private final Searchable searchable;
    private final Scanner scanner;

    public CampusLostFoundApp() {
        this.service = new LostFoundService();
        this.searchable = this.service; // Interface-based polymorphism
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        CampusLostFoundApp app = new CampusLostFoundApp();
        app.run();
    }

    public void run() {
        printBanner();
        boolean running = true;

        while (running) {
            printMainMenu();
            System.out.print("Enter your choice (1-11): ");
            System.out.flush();

            if (!scanner.hasNextLine()) {
                System.out.println("\n[INFO] Input stream closed. Saving records and exiting...");
                service.saveToFile();
                break;
            }

            String rawChoice = scanner.nextLine();
            try {
                Integer choice = InputValidator.parseMenuChoice(rawChoice, 1, 11);
                System.out.println();

                switch (choice.intValue()) {
                    case 1:
                        handleReportLostItem();
                        break;
                    case 2:
                        handleReportFoundItem();
                        break;
                    case 3:
                        handleViewAllLostItems();
                        break;
                    case 4:
                        handleViewAllFoundItems();
                        break;
                    case 5:
                        handleSearchByName();
                        break;
                    case 6:
                        handleSearchByCategory();
                        break;
                    case 7:
                        handleFindMatchingItems();
                        break;
                    case 8:
                        handleUpdateItemStatus();
                        break;
                    case 9:
                        handleViewItemById();
                        break;
                    case 10:
                        service.displayStatistics();
                        break;
                    case 11:
                        service.saveToFile();
                        System.out.println("----------------------------------------------------------------");
                        System.out.println("  All records saved safely. Thank you for using the system!");
                        System.out.println("----------------------------------------------------------------");
                        running = false;
                        break;
                    default:
                        System.out.println("[ERROR] Unexpected menu option.");
                }
            } catch (InvalidInputException ex) {
                System.out.println("\n[ERROR] " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("\n[ERROR] An unexpected error occurred: " + ex.getMessage());
            }
        }

        scanner.close();
    }

    private void printBanner() {
        System.out.println("================================================================");
        System.out.println("         SMART CAMPUS LOST & FOUND MANAGEMENT SYSTEM            ");
        System.out.println("              College Campus Belongings Portal                  ");
        System.out.println("================================================================");
        System.out.println("  Loaded existing records: " + service.getAllItems().size());
    }

    private void printMainMenu() {
        System.out.println();
        System.out.println("========================= MAIN MENU ============================");
        System.out.println("  1. Report Lost Item");
        System.out.println("  2. Report Found Item");
        System.out.println("  3. View All Lost Items");
        System.out.println("  4. View All Found Items");
        System.out.println("  5. Search Items by Name");
        System.out.println("  6. Search Items by Category");
        System.out.println("  7. Find Matching Lost and Found Items");
        System.out.println("  8. Update Item Status");
        System.out.println("  9. View Item Details by ID");
        System.out.println(" 10. Display Statistics");
        System.out.println(" 11. Exit");
        System.out.println("================================================================");
    }

    private void handleReportLostItem() {
        System.out.println("-------------------- REPORT LOST ITEM --------------------------");
        try {
            String itemName = promptRequired("Item Name (e.g., College ID Card, Black Wallet)");
            String category = promptCategory();
            String description = promptRequired("Description (color, brand, distinguishing marks)");
            String location = promptRequired("Last Seen Location (e.g., Central Library, Block B)");
            String lostDate = promptDateWithDefault("Date Lost (YYYY-MM-DD, press Enter for today)");
            String reporterName = promptRequired("Your Name");
            String contactInfo = promptRequired("Campus Contact (e.g., Roll No / Dept / Campus Email)");

            String itemId = service.generateLostId();
            String reportedDate = LocalDate.now().toString();

            Item lostItem = new LostItem(
                    itemId, itemName, category, description, location,
                    "LOST", reportedDate, lostDate, reporterName, contactInfo
            );
            service.addItem(lostItem);

            System.out.println("\n[SUCCESS] Lost item reported successfully!");
            lostItem.displayDetails();
        } catch (InvalidInputException ex) {
            System.out.println("[ERROR] Could not register lost item: " + ex.getMessage());
        }
    }

    private void handleReportFoundItem() {
        System.out.println("-------------------- REPORT FOUND ITEM -------------------------");
        try {
            String itemName = promptRequired("Item Name (e.g., Water Bottle, Mobile Phone)");
            String category = promptCategory();
            String description = promptRequired("Description (color, brand, distinguishing marks)");
            String location = promptRequired("Location Found (e.g., Canteen, Auditorium)");
            String foundDate = promptDateWithDefault("Date Found (YYYY-MM-DD, press Enter for today)");
            String finderName = promptRequired("Finder Name");
            String contactInfo = promptRequired("Campus Contact (e.g., Roll No / Dept / Campus Email)");
            String depositedAt = promptRequired("Deposited / Available At (e.g., Main Security Desk)");

            String itemId = service.generateFoundId();
            String reportedDate = LocalDate.now().toString();

            Item foundItem = new FoundItem(
                    itemId, itemName, category, description, location,
                    "FOUND", reportedDate, foundDate, finderName, contactInfo, depositedAt
            );
            service.addItem(foundItem);

            System.out.println("\n[SUCCESS] Found item reported successfully!");
            foundItem.displayDetails();
        } catch (InvalidInputException ex) {
            System.out.println("[ERROR] Could not register found item: " + ex.getMessage());
        }
    }

    private void handleViewAllLostItems() {
        System.out.println("---------------------- ALL LOST ITEMS --------------------------");
        ArrayList<Item> lostItems = service.getAllLostItems();
        displayItemTable(lostItems, "No lost items have been reported yet.");
    }

    private void handleViewAllFoundItems() {
        System.out.println("--------------------- ALL FOUND ITEMS --------------------------");
        ArrayList<Item> foundItems = service.getAllFoundItems();
        displayItemTable(foundItems, "No found items have been reported yet.");
    }

    private void handleSearchByName() {
        System.out.println("-------------------- SEARCH ITEMS BY NAME ----------------------");
        try {
            String name = promptRequired("Enter item name or keyword");
            ArrayList<Item> results = searchable.searchByName(name);
            displayItemTable(results, "No items matched the name/keyword: '" + name + "'.");
        } catch (InvalidInputException ex) {
            System.out.println("[ERROR] " + ex.getMessage());
        }
    }

    private void handleSearchByCategory() {
        System.out.println("------------------ SEARCH ITEMS BY CATEGORY --------------------");
        try {
            printCategoryOptions();
            System.out.print("Enter category number (1-" + InputValidator.STANDARD_CATEGORIES.size()
                    + ") or category keyword: ");
            System.out.flush();
            String raw = InputValidator.validateNonEmpty(readLineSafe(), "Category");
            String query;
            if (raw.matches("\\d+")) {
                query = InputValidator.validateCategoryChoice(raw);
            } else {
                query = raw;
            }
            ArrayList<Item> results = searchable.searchByCategory(query);
            displayItemTable(results, "No items found in category: '" + query + "'.");
        } catch (InvalidInputException ex) {
            System.out.println("[ERROR] " + ex.getMessage());
        }
    }

    private void handleFindMatchingItems() {
        System.out.println("-------------- FIND MATCHING LOST & FOUND ITEMS ----------------");
        ArrayList<Item> currentItems = service.getAllItems();
        if (currentItems.isEmpty()) {
            System.out.println("[INFO] No records available to match.");
            return;
        }

        MatchingService matchingService = new MatchingService(currentItems);
        Thread matcherThread = new Thread(matchingService, "Campus-Matching-Thread");
        System.out.println("[INFO] Starting background thread (" + matcherThread.getName() + ")...");
        matcherThread.start();

        try {
            matcherThread.join();
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            System.out.println("[ERROR] Matching thread was interrupted.");
            return;
        }

        ArrayList<MatchResult> matches = matchingService.getMatchResults();
        if (matches.isEmpty()) {
            System.out.println("[INFO] No strong lost-and-found matches identified at this time.");
            return;
        }

        System.out.println("[SUCCESS] Found " + matches.size() + " possible match(es):");
        System.out.println("----------------------------------------------------------------");
        int count = 1;
        for (MatchResult match : matches) {
            LostItem lost = match.getLostItem();
            FoundItem found = match.getFoundItem();
            System.out.printf("Match #%d | Confidence: %.1f%%%n", count++, match.getConfidenceScore());
            System.out.printf("  Lost  [%s]: %s | Category: %s | Location: %s | Status: %s%n",
                    lost.getItemId(), lost.getItemName(), lost.getCategory(), lost.getLocation(), lost.getStatus());
            System.out.printf("  Found [%s]: %s | Category: %s | Location: %s | Status: %s%n",
                    found.getItemId(), found.getItemName(), found.getCategory(), found.getLocation(), found.getStatus());
            System.out.println("  Reason: " + match.getMatchReason());
            System.out.println("----------------------------------------------------------------");
        }
        System.out.println("Tip: Use Option 8 (Update Item Status) to mark confirmed items as MATCHED or RETURNED.");
    }

    private void handleUpdateItemStatus() {
        System.out.println("--------------------- UPDATE ITEM STATUS -----------------------");
        try {
            String itemId = promptRequired("Enter Item ID (e.g., LST-1001 or FND-1001)");
            Item existing = searchable.searchById(itemId);
            System.out.println("Current Record:");
            existing.displayDetails();

            printStatusOptions();
            String statusInput = promptRequired("Select new status (1-" + InputValidator.VALID_STATUSES.size()
                    + " or status name)");
            Item updated = service.updateItemStatus(itemId, statusInput);
            System.out.println("\n[SUCCESS] Status updated to '" + updated.getStatus() + "' for ID " + updated.getItemId() + ".");
        } catch (InvalidInputException | ItemNotFoundException ex) {
            System.out.println("[ERROR] " + ex.getMessage());
        }
    }

    private void handleViewItemById() {
        System.out.println("-------------------- VIEW ITEM DETAILS BY ID -------------------");
        try {
            String itemId = promptRequired("Enter Item ID (e.g., LST-1001 or FND-1001)");
            Item item = searchable.searchById(itemId);
            // Runtime polymorphism: invokes overridden displayDetails() on LostItem or FoundItem
            item.displayDetails();
        } catch (InvalidInputException | ItemNotFoundException ex) {
            System.out.println("[ERROR] " + ex.getMessage());
        }
    }

    private void displayItemTable(ArrayList<Item> list, String emptyMessage) {
        if (list == null || list.isEmpty()) {
            System.out.println("[INFO] " + emptyMessage);
            return;
        }
        String divider = "-----------------------------------------------------------------------------------------------";
        System.out.println(divider);
        System.out.printf("%-10s | %-6s | %-20s | %-16s | %-18s | %-10s%n",
                "Item ID", "Type", "Item Name", "Category", "Location", "Status");
        System.out.println(divider);
        for (Item item : list) {
            System.out.println(item.toString());
        }
        System.out.println(divider);
        System.out.println("Total Displayed: " + list.size());
    }

    private String promptRequired(String label) throws InvalidInputException {
        System.out.print(label + ": ");
        System.out.flush();
        return InputValidator.validateNonEmpty(readLineSafe(), label);
    }

    private String promptDateWithDefault(String label) throws InvalidInputException {
        System.out.print(label + ": ");
        System.out.flush();
        return InputValidator.validateDateOrDefault(readLineSafe());
    }

    private String promptCategory() throws InvalidInputException {
        printCategoryOptions();
        System.out.print("Select Category (1-" + InputValidator.STANDARD_CATEGORIES.size() + "): ");
        System.out.flush();
        return InputValidator.validateCategoryChoice(readLineSafe());
    }

    private void printCategoryOptions() {
        System.out.println("  Available Categories:");
        for (int i = 0; i < InputValidator.STANDARD_CATEGORIES.size(); i++) {
            System.out.println("    " + (i + 1) + ". " + InputValidator.STANDARD_CATEGORIES.get(i));
        }
    }

    private void printStatusOptions() {
        System.out.println("  Valid Status Values:");
        for (int i = 0; i < InputValidator.VALID_STATUSES.size(); i++) {
            System.out.println("    " + (i + 1) + ". " + InputValidator.VALID_STATUSES.get(i));
        }
    }

    private String readLineSafe() {
        if (scanner.hasNextLine()) {
            return scanner.nextLine();
        }
        return "";
    }
}
