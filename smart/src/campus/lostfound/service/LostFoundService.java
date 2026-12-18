package campus.lostfound.service;

import campus.lostfound.exception.InvalidInputException;
import campus.lostfound.exception.ItemNotFoundException;
import campus.lostfound.interfaces.Searchable;
import campus.lostfound.model.FoundItem;
import campus.lostfound.model.Item;
import campus.lostfound.model.LostItem;
import campus.lostfound.util.InputValidator;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Core service managing lost and found item records, search operations,
 * statistics, and file-based object serialization persistence.
 */
public class LostFoundService implements Searchable {

    private static final String DEFAULT_DATA_FILE = "data" + File.separator + "lost_found_records.dat";

    private ArrayList<Item> items;
    private int lostSequence;
    private int foundSequence;
    private final String dataFilePath;

    public LostFoundService() {
        this(DEFAULT_DATA_FILE);
    }

    public LostFoundService(String dataFilePath) {
        this.dataFilePath = dataFilePath;
        this.items = new ArrayList<>();
        this.lostSequence = 1000;
        this.foundSequence = 1000;
        loadFromFile();
    }

    public synchronized String generateLostId() {
        lostSequence++;
        return "LST-" + lostSequence;
    }

    public synchronized String generateFoundId() {
        foundSequence++;
        return "FND-" + foundSequence;
    }

    public synchronized void addItem(Item item) {
        items.add(item);
        saveToFile();
    }

    public synchronized ArrayList<Item> getAllItems() {
        return new ArrayList<>(items);
    }

    public synchronized ArrayList<Item> getAllLostItems() {
        ArrayList<Item> lostItems = new ArrayList<>();
        for (Item item : items) {
            if (item instanceof LostItem) {
                lostItems.add(item);
            }
        }
        return lostItems;
    }

    public synchronized ArrayList<Item> getAllFoundItems() {
        ArrayList<Item> foundItems = new ArrayList<>();
        for (Item item : items) {
            if (item instanceof FoundItem) {
                foundItems.add(item);
            }
        }
        return foundItems;
    }

    @Override
    public synchronized ArrayList<Item> searchByName(String name) throws InvalidInputException {
        String query = InputValidator.validateNonEmpty(name, "Search name").toLowerCase();
        ArrayList<Item> results = new ArrayList<>();
        for (Item item : items) {
            if (item.getItemName().toLowerCase().contains(query)
                    || item.getDescription().toLowerCase().contains(query)) {
                results.add(item);
            }
        }
        return results;
    }

    @Override
    public synchronized ArrayList<Item> searchByCategory(String category) throws InvalidInputException {
        String query = InputValidator.validateNonEmpty(category, "Search category").toLowerCase();
        ArrayList<Item> results = new ArrayList<>();
        for (Item item : items) {
            if (item.getCategory().toLowerCase().contains(query)) {
                results.add(item);
            }
        }
        return results;
    }

    @Override
    public synchronized Item searchById(String itemId) throws InvalidInputException, ItemNotFoundException {
        String validId = InputValidator.validateItemId(itemId);
        for (Item item : items) {
            if (item.getItemId().equalsIgnoreCase(validId)) {
                return item;
            }
        }
        throw new ItemNotFoundException("No record found with Item ID: " + validId);
    }

    /**
     * Updates the status of an item identified by ID and persists the change to disk.
     *
     * @return the updated Item record
     */
    public synchronized Item updateItemStatus(String itemId, String newStatus)
            throws InvalidInputException, ItemNotFoundException {
        Item item = searchById(itemId);
        String validStatus = InputValidator.validateStatus(newStatus);
        item.setStatus(validStatus);
        saveToFile();
        return item;
    }

    public synchronized void displayStatistics() {
        Integer totalItems = Integer.valueOf(items.size());
        Integer lostCount = Integer.valueOf(0);
        Integer foundCount = Integer.valueOf(0);
        Integer resolvedCount = Integer.valueOf(0);
        Integer pendingCount = Integer.valueOf(0);

        Map<String, Integer> categoryCounts = new LinkedHashMap<>();
        for (String cat : InputValidator.STANDARD_CATEGORIES) {
            categoryCounts.put(cat, Integer.valueOf(0));
        }

        for (Item item : items) {
            if (item instanceof LostItem) {
                lostCount = Integer.valueOf(lostCount + 1);
            } else if (item instanceof FoundItem) {
                foundCount = Integer.valueOf(foundCount + 1);
            }

            String status = item.getStatus().toUpperCase();
            if ("CLAIMED".equals(status) || "RETURNED".equals(status) || "CLOSED".equals(status)) {
                resolvedCount = Integer.valueOf(resolvedCount + 1);
            } else {
                pendingCount = Integer.valueOf(pendingCount + 1);
            }

            String category = item.getCategory();
            Integer currentCatCount = categoryCounts.get(category);
            if (currentCatCount == null) {
                categoryCounts.put(category, Integer.valueOf(1));
            } else {
                categoryCounts.put(category, Integer.valueOf(currentCatCount + 1));
            }
        }

        Double resolutionRate = Double.valueOf(0.0);
        if (totalItems > 0) {
            resolutionRate = Double.valueOf((resolvedCount * 100.0) / totalItems);
        }

        System.out.println("================================================================");
        System.out.println("                   CAMPUS LOST & FOUND STATISTICS               ");
        System.out.println("================================================================");
        System.out.println("  Total Records Registered : " + totalItems);
        System.out.println("  Total Lost Items         : " + lostCount);
        System.out.println("  Total Found Items        : " + foundCount);
        System.out.println("  Active / Pending Items   : " + pendingCount);
        System.out.println("  Resolved Items           : " + resolvedCount);
        System.out.printf("  Resolution Rate          : %.2f%%%n", resolutionRate);
        System.out.println("----------------------------------------------------------------");
        System.out.println("  Breakdown by Category:");
        for (Map.Entry<String, Integer> entry : categoryCounts.entrySet()) {
            System.out.printf("    %-22s : %d%n", entry.getKey(), entry.getValue());
        }
        System.out.println("================================================================");
    }

    public synchronized void saveToFile() {
        File file = new File(dataFilePath);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(items);
        } catch (IOException ex) {
            System.out.println("[WARNING] Unable to save records to disk: " + ex.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public synchronized void loadFromFile() {
        File file = new File(dataFilePath);
        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object loaded = ois.readObject();
            if (loaded instanceof ArrayList<?>) {
                this.items = (ArrayList<Item>) loaded;
                rebuildSequenceCounters();
            }
        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("[WARNING] Could not load previous records (" + ex.getMessage() + "). Starting fresh.");
            this.items = new ArrayList<>();
        }
    }

    private void rebuildSequenceCounters() {
        int maxLost = 1000;
        int maxFound = 1000;

        for (Item item : items) {
            String id = item.getItemId();
            if (id != null && id.contains("-")) {
                String[] parts = id.split("-");
                if (parts.length == 2) {
                    try {
                        int num = Integer.parseInt(parts[1]);
                        if ("LST".equalsIgnoreCase(parts[0]) && num > maxLost) {
                            maxLost = num;
                        } else if ("FND".equalsIgnoreCase(parts[0]) && num > maxFound) {
                            maxFound = num;
                        }
                    } catch (NumberFormatException ignored) {
                        // Skip malformed historical ID
                    }
                }
            }
        }

        this.lostSequence = maxLost;
        this.foundSequence = maxFound;
    }
}
