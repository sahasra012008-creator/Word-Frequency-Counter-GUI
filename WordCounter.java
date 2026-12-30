import java.util.*;

/** Text analysis using the Java Collections Framework. */
public class WordCounter {
    private final HashMap<String, Integer> wordFrequency = new HashMap<>();
    private int totalWords;

    public void analyzeText(String text) {
        wordFrequency.clear();
        totalWords = 0;
        for (String word : text.toLowerCase(Locale.ROOT).split("[^a-z0-9]+")) {
            if (word.isEmpty()) continue;
            totalWords++;
            wordFrequency.put(word, wordFrequency.getOrDefault(word, 0) + 1);
        }
    }

    public int totalWords() { return totalWords; }

    public int uniqueWords() { return wordFrequency.size(); }

    public int count(String word) {
        return wordFrequency.getOrDefault(word.trim().toLowerCase(Locale.ROOT), 0);
    }

    public List<Map.Entry<String, Integer>> alphabetical() {
        List<Map.Entry<String, Integer>> list = new ArrayList<>(wordFrequency.entrySet());
        list.sort(Map.Entry.comparingByKey());
        return list;
    }

    public List<Map.Entry<String, Integer>> byFrequency() {
        List<Map.Entry<String, Integer>> list = alphabetical();
        list.sort(Comparator.comparingInt((Map.Entry<String, Integer> e) -> e.getValue()).reversed());
        return list;
    }

    /** All words that share the highest (or lowest) count. */
    public String extreme(boolean most) {
        if (wordFrequency.isEmpty()) return "-";
        int target = most ? Collections.max(wordFrequency.values()) : Collections.min(wordFrequency.values());
        List<String> words = new ArrayList<>();
        for (Map.Entry<String, Integer> e : alphabetical())
            if (e.getValue() == target) words.add(e.getKey());
        return String.join(", ", words) + " (" + target + ")";
    }
}
