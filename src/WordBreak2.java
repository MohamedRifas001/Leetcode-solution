import java.util.*;
class WordBreak2 {
    private Set<String> dict;
    private int maxLen;
    private Map<Integer, List<String>> memo;
    public List<String> wordBreak(String s, List<String> wordDict) {
        this.dict = new HashSet<>(wordDict);
        this.memo = new HashMap<>();
        this.maxLen = 0;
        for (String word : wordDict) {
            maxLen = Math.max(maxLen, word.length());
        }
        return dfs(s, 0);
    }
    private List<String> dfs(String s, int start) {
        if (memo.containsKey(start)) {
            return memo.get(start);
        }
        List<String> sentences = new ArrayList<>();
        if (start == s.length()) {
            sentences.add("");
            return sentences;
        }
        int endLimit = Math.min(s.length(), start + maxLen);
        for (int end = start + 1; end <= endLimit; end++) {
            String word = s.substring(start, end);
            if (dict.contains(word)) {
                List<String> suffixSentences = dfs(s, end);
                for (String suffix : suffixSentences) {
                    if (suffix.isEmpty()) {
                        sentences.add(word);
                    } else {
                        sentences.add(word + " " + suffix);
                    }
                }
            }
        }
        memo.put(start, sentences);
        return sentences;
    }
}