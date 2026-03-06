import java.util.*;

public class KeywordSegmentation {

    public static List<String> segmentKeywords(String query, List<String> dict) {
        Set<String> set = new HashSet<>(dict);
        Map<String, List<String>> memo = new HashMap<>();
        return dfs(query, set, memo);
    }

    private static List<String> dfs(String query, Set<String> dict, Map<String, List<String>> memo) {
        if (memo.containsKey(query)) return memo.get(query);

        List<String> result = new ArrayList<>();
        if (query.length() == 0) {
            result.add("");
            return result;
        }

        for (String word : dict) {
            if (query.startsWith(word)) {
                List<String> sub = dfs(query.substring(word.length()), dict, memo);
                for (String s : sub) {
                    result.add(word + (s.isEmpty() ? "" : " " + s));
                }
            }
        }

        memo.put(query, result);
        return result;
    }

    public static void main(String[] args) {
        String query = "nepaltrekkingguide";
        List<String> dict = Arrays.asList("nepal", "trekking", "guide", "nepaltrekking");

        List<String> output = segmentKeywords(query, dict);
        System.out.println(output.size() == 0 ? 0 : output);
    }
}
