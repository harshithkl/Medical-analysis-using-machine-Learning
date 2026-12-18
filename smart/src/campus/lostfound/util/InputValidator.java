package campus.lostfound.util;

import campus.lostfound.exception.InvalidInputException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;

/**
 * Utility class providing centralized validation and parsing for console inputs.
 * Demonstrates wrapper classes (Integer) and custom exception handling.
 */
public final class InputValidator {

    public static final List<String> STANDARD_CATEGORIES = Arrays.asList(
            "College ID Card",
            "Electronics",
            "Books & Stationery",
            "Wallet",
            "Keys",
            "Water Bottle",
            "Bag",
            "Other"
    );

    public static final List<String> VALID_STATUSES = Arrays.asList(
            "LOST",
            "FOUND",
            "MATCHED",
            "CLAIMED",
            "RETURNED",
            "CLOSED"
    );

    private InputValidator() {
        // Prevent instantiation of utility class
    }

    public static String validateNonEmpty(String input, String fieldName) throws InvalidInputException {
        if (input == null || input.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty. Please provide a valid value.");
        }
        return input.trim();
    }

    public static Integer parseMenuChoice(String rawInput, int min, int max) throws InvalidInputException {
        String trimmed = validateNonEmpty(rawInput, "Menu choice");
        try {
            Integer choice = Integer.valueOf(Integer.parseInt(trimmed));
            if (choice < min || choice > max) {
                throw new InvalidInputException(
                        "Invalid menu choice: " + choice + ". Please enter a number between " + min + " and " + max + ".");
            }
            return choice;
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(
                    "Invalid numeric input '" + trimmed + "'. Please enter a valid integer between " + min + " and " + max + ".",
                    ex);
        }
    }

    public static String validateItemId(String rawId) throws InvalidInputException {
        String normalized = validateNonEmpty(rawId, "Item ID").toUpperCase();
        if (!normalized.matches("^(LST|FND)-\\d{4,}$")) {
            throw new InvalidInputException(
                    "Invalid Item ID format '" + normalized + "'. Expected format: LST-1001 or FND-1001.");
        }
        return normalized;
    }

    public static String validateCategoryChoice(String rawInput) throws InvalidInputException {
        String trimmed = validateNonEmpty(rawInput, "Category");
        try {
            Integer index = Integer.valueOf(Integer.parseInt(trimmed));
            if (index >= 1 && index <= STANDARD_CATEGORIES.size()) {
                return STANDARD_CATEGORIES.get(index - 1);
            }
            throw new InvalidInputException(
                    "Category number must be between 1 and " + STANDARD_CATEGORIES.size() + ".");
        } catch (NumberFormatException ex) {
            // Allow matching standard category name directly if typed as text
            for (String category : STANDARD_CATEGORIES) {
                if (category.equalsIgnoreCase(trimmed)) {
                    return category;
                }
            }
            throw new InvalidInputException(
                    "Invalid category '" + trimmed + "'. Enter a number (1-" + STANDARD_CATEGORIES.size()
                            + ") or a valid category name.", ex);
        }
    }

    public static String validateStatus(String rawStatus) throws InvalidInputException {
        String trimmed = validateNonEmpty(rawStatus, "Status");
        try {
            Integer index = Integer.valueOf(Integer.parseInt(trimmed));
            if (index >= 1 && index <= VALID_STATUSES.size()) {
                return VALID_STATUSES.get(index - 1);
            }
            throw new InvalidInputException(
                    "Status number must be between 1 and " + VALID_STATUSES.size() + ".");
        } catch (NumberFormatException ex) {
            String normalized = trimmed.toUpperCase();
            if (VALID_STATUSES.contains(normalized)) {
                return normalized;
            }
            throw new InvalidInputException(
                    "Invalid status '" + trimmed + "'. Allowed values: " + String.join(", ", VALID_STATUSES) + ".",
                    ex);
        }
    }

    /**
     * Validates a date string in ISO format (YYYY-MM-DD), or returns today's date when blank.
     */
    public static String validateDateOrDefault(String rawDate) throws InvalidInputException {
        if (rawDate == null || rawDate.trim().isEmpty()) {
            return LocalDate.now().toString();
        }
        String trimmed = rawDate.trim();
        try {
            LocalDate parsed = LocalDate.parse(trimmed);
            return parsed.toString();
        } catch (DateTimeParseException ex) {
            throw new InvalidInputException(
                    "Invalid date '" + trimmed + "'. Please use YYYY-MM-DD format (e.g., 2026-12-02) or press Enter for today.",
                    ex);
        }
    }
}
