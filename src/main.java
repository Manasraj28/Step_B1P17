import java.util.*;

public class main {
    // Map to store username -> userId
    private Map<String, String> usernameMap;
    // Map to store username -> attempt count
    private Map<String, Integer> attemptCounts;

    public UsernameChecker() {
        this.usernameMap = new HashMap<>();
        this.attemptCounts = new HashMap<>();
    }

    // O(1) lookup
    public boolean checkAvailability(String username) {
        attemptCounts.put(username, attemptCounts.getOrDefault(username, 0) + 1);
        return !usernameMap.containsKey(username);
    }

    public void registerUser(String username, String userId) {
        usernameMap.put(username, userId);
    }

    // Suggest similar usernames
    public List<String> suggestAlternatives(String username) {
        List<String> suggestions = new ArrayList<>();
        if (checkAvailability(username)) {
            suggestions.add(username);
            return suggestions;
        }

        // Simple suggestion strategy: append numbers
        for (int i = 1; i <= 3; i++) {
            String suggestion = username + i;
            if (checkAvailability(suggestion)) {
                suggestions.add(suggestion);
            }
        }
        return suggestions;
    }

    public String getMostAttempted() {
        return attemptCounts.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }
}