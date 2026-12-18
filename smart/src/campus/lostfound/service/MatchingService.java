package campus.lostfound.service;

import campus.lostfound.model.FoundItem;
import campus.lostfound.model.Item;
import campus.lostfound.model.LostItem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Background matching engine implementing Runnable to compare LostItem and FoundItem
 * records by name, category, and description in a separate thread.
 */
public class MatchingService implements Runnable {

    private static final double MATCH_THRESHOLD = 40.0;

    private static final Set<String> STOP_WORDS = new HashSet<>(Arrays.asList(
            "a", "an", "the", "in", "on", "at", "near", "with", "and", "or",
            "of", "for", "to", "is", "was", "it", "my", "by", "from"
    ));

    private final List<Item> allItems;
    private final ArrayList<MatchResult> matchResults;

    public MatchingService(List<Item> allItems) {
        this.allItems = new ArrayList<>(allItems);
        this.matchResults = new ArrayList<>();
    }

    @Override
    public void run() {
        matchResults.clear();

        ArrayList<LostItem> lostItems = new ArrayList<>();
        ArrayList<FoundItem> foundItems = new ArrayList<>();

        for (Item item : allItems) {
            if (isResolvedStatus(item.getStatus())) {
                continue;
            }
            if (item instanceof LostItem) {
                lostItems.add((LostItem) item);
            } else if (item instanceof FoundItem) {
                foundItems.add((FoundItem) item);
            }
        }

        for (LostItem lost : lostItems) {
            for (FoundItem found : foundItems) {
                MatchResult result = evaluatePair(lost, found);
                if (result.getConfidenceScore() >= MATCH_THRESHOLD) {
                    matchResults.add(result);
                }
            }
        }

        Collections.sort(matchResults, new Comparator<MatchResult>() {
            @Override
            public int compare(MatchResult a, MatchResult b) {
                return b.getConfidenceScore().compareTo(a.getConfidenceScore());
            }
        });
    }

    public synchronized ArrayList<MatchResult> getMatchResults() {
        return new ArrayList<>(matchResults);
    }

    private boolean isResolvedStatus(String status) {
        if (status == null) {
            return false;
        }
        String normalized = status.trim().toUpperCase();
        return "CLAIMED".equals(normalized)
                || "RETURNED".equals(normalized)
                || "CLOSED".equals(normalized);
    }

    private MatchResult evaluatePair(LostItem lost, FoundItem found) {
        double score = 0.0;
        ArrayList<String> reasons = new ArrayList<>();

        // 1. Category comparison (up to 35 points)
        if (lost.getCategory().equalsIgnoreCase(found.getCategory())) {
            score += 35.0;
            reasons.add("Same category (" + lost.getCategory() + ")");
        }

        // 2. Item name comparison (up to 40 points)
        String lostName = lost.getItemName().trim().toLowerCase();
        String foundName = found.getItemName().trim().toLowerCase();
        if (lostName.equals(foundName)) {
            score += 40.0;
            reasons.add("Exact item name match");
        } else if (lostName.contains(foundName) || foundName.contains(lostName)) {
            score += 30.0;
            reasons.add("Partial item name match");
        } else {
            double nameOverlap = computeTokenSimilarity(lostName, foundName);
            if (nameOverlap > 0.0) {
                double namePoints = Math.min(30.0, nameOverlap * 35.0);
                score += namePoints;
                reasons.add("Similar name keywords");
            }
        }

        // 3. Description and location comparison (up to 25 points)
        String lostText = lost.getDescription() + " " + lost.getLocation();
        String foundText = found.getDescription() + " " + found.getLocation();
        double descOverlap = computeTokenSimilarity(lostText, foundText);
        if (descOverlap > 0.0) {
            double descPoints = Math.min(25.0, descOverlap * 40.0);
            score += descPoints;
            reasons.add("Matching description/location keywords");
        }

        double cappedScore = Math.min(100.0, score);
        String reasonSummary = reasons.isEmpty() ? "Low similarity" : String.join("; ", reasons);
        return new MatchResult(lost, found, Double.valueOf(cappedScore), reasonSummary);
    }

    private double computeTokenSimilarity(String first, String second) {
        Set<String> tokensA = tokenize(first);
        Set<String> tokensB = tokenize(second);

        if (tokensA.isEmpty() || tokensB.isEmpty()) {
            return 0.0;
        }

        int common = 0;
        for (String token : tokensA) {
            if (tokensB.contains(token)) {
                common++;
            }
        }

        if (common == 0) {
            return 0.0;
        }

        int unionSize = tokensA.size() + tokensB.size() - common;
        return (double) common / unionSize;
    }

    private Set<String> tokenize(String text) {
        Set<String> tokens = new HashSet<>();
        if (text == null) {
            return tokens;
        }
        String[] rawTokens = text.toLowerCase().replaceAll("[^a-z0-9\\s]", " ").split("\\s+");
        for (String token : rawTokens) {
            if (token.length() >= 2 && !STOP_WORDS.contains(token)) {
                tokens.add(token);
            }
        }
        return tokens;
    }

    /**
     * Represents a candidate match between one LostItem and one FoundItem.
     */
    public static class MatchResult {
        private final LostItem lostItem;
        private final FoundItem foundItem;
        private final Double confidenceScore;
        private final String matchReason;

        public MatchResult(LostItem lostItem, FoundItem foundItem,
                           Double confidenceScore, String matchReason) {
            this.lostItem = lostItem;
            this.foundItem = foundItem;
            this.confidenceScore = confidenceScore;
            this.matchReason = matchReason;
        }

        public LostItem getLostItem() {
            return lostItem;
        }

        public FoundItem getFoundItem() {
            return foundItem;
        }

        public Double getConfidenceScore() {
            return confidenceScore;
        }

        public String getMatchReason() {
            return matchReason;
        }
    }
}
