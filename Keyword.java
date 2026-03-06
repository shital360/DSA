import java.util.*;

public class Keyword{

    static String userQuery;
    static Set<String> wordSet;
    static Map<Integer, List<String>> memo;

    public static List<String> keyword(String query, List<String> marketingKeywordsDictionary) {
        userQuery = query;
        wordSet = new HashSet<>(marketingKeywordsDictionary);
        memo = new HashMap<>();

        return dfs(0);
    }

    private static List<String> dfs(int start) {
        if (memo.containsKey(start)) {
            return memo.get(start);
        }

        List<String> result = new ArrayList<>();

        if (start == userQuery.length()) {
            result.add("");
            return result;
        }

        for (int end = start + 1; end <= userQuery.length(); end++) {
            String word = userQuery.substring(start, end);

            if (wordSet.contains(word)) {
                List<String> sub = dfs(end);
                for (String s : sub) {
                    if (s.equals("")) {
                        result.add(word);
                    } else {
                        result.add(word + " " + s);
                    }
                }
            }
        }

        memo.put(start, result);
        return result;
    }

    // -------- Example 2 --------
    public static void main(String[] args) {
        String userQuery = "visitkathmandunepal";
        List<String> marketingKeywordsDictionary = Arrays.asList(
                "visit", "kathmandu", "nepal", "visitkathmandu", "kathmandunepal"
        );

        List<String> output = keyword(userQuery, marketingKeywordsDictionary);
        System.out.println(output.size() == 0 ? 0 : output);
    }
}
