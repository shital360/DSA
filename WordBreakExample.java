import java.util.*;

public class WordBreakExample {

    public static List<String> wordBreak(String userQuery, List<String> marketingKeywordsDictionary) {
        Set<String> wordSet = new HashSet<>(marketingKeywordsDictionary);
        List<String> results = new ArrayList<>();

        backtrack(userQuery, wordSet, 0, new ArrayList<>(), results);
        return results;
    }

    private static void backtrack(String userQuery, Set<String> wordSet, int start, List<String> currentSentence, List<String> results) {
        
        if (start == userQuery.length()) {
            results.add(String.join(" ", currentSentence));
            return;
        }

        for (int end = start + 1; end <= userQuery.length(); end++) {
            String word = userQuery.substring(start, end);

            if (wordSet.contains(word)) {
                currentSentence.add(word);
                backtrack(userQuery, wordSet, end, currentSentence, results);
                currentSentence.remove(currentSentence.size() - 1);
            }
        }
    }

    public static void main(String[] args) {

        // Example 3 - No Valid Segmentation
        String userQuery = "everesthikingtrail";
        List<String> marketingKeywordsDictionary = Arrays.asList("everest", "hiking", "trek");

        List<String> output = wordBreak(userQuery, marketingKeywordsDictionary);

        System.out.println("Output: " + output);
        // Expected: []
    }
}