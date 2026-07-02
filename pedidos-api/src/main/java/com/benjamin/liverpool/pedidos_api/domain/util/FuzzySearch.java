package com.benjamin.liverpool.pedidos_api.domain.util;

import java.text.Normalizer;
import java.util.regex.Pattern;

public final class FuzzySearch {

    private static final Pattern DIACRITICS = Pattern.compile("\\p{M}");
    private static final Pattern PUNCTUATION = Pattern.compile("[,.;:]");
    private static final Pattern EXTRA_SPACES = Pattern.compile("\\s+");

    private FuzzySearch() {
    }

    public static boolean matches(String candidate, String query) {
        String normalizedQuery = normalize(query);
        if (normalizedQuery.isEmpty()) {
            return false;
        }

        String normalizedCandidate = normalize(candidate);
        if (normalizedCandidate.contains(normalizedQuery)) {
            return true;
        }

        int maxDistance = maxDistanceFor(normalizedQuery.length());
        for (String token : normalizedCandidate.split(" ")) {
            if (isCloseEnough(token, normalizedQuery, maxDistance)) {
                return true;
            }
        }
        return false;
    }

    static String normalize(String input) {
        if (input == null) {
            return "";
        }
        String withoutDiacritics = DIACRITICS.matcher(
                Normalizer.normalize(input, Normalizer.Form.NFD)
        ).replaceAll("");

        String withoutPunctuation = PUNCTUATION.matcher(withoutDiacritics.toLowerCase())
                .replaceAll("");

        return EXTRA_SPACES.matcher(withoutPunctuation).replaceAll(" ").trim();
    }

    private static int maxDistanceFor(int queryLength) {
        if (queryLength <= 5) {
            return 0;
        }
        if (queryLength <= 8) {
            return 1;
        }
        return 2;
    }

    private static boolean isCloseEnough(String token, String query, int maxDistance) {
        if (token.isEmpty()) {
            return false;
        }
        int prefixLength = Math.min(token.length(), query.length());
        String tokenPrefix = token.substring(0, prefixLength);
        String queryPrefix = query.substring(0, prefixLength);

        return levenshtein(tokenPrefix, queryPrefix) <= maxDistance
                || levenshtein(token, query) <= maxDistance;
    }

    private static int levenshtein(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];
        for (int i = 0; i <= a.length(); i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= b.length(); j++) {
            dp[0][j] = j;
        }
        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                int cost = a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1;
                dp[i][j] = Math.min(
                        Math.min(dp[i - 1][j] + 1, dp[i][j - 1] + 1),
                        dp[i - 1][j - 1] + cost
                );
            }
        }
        return dp[a.length()][b.length()];
    }
}
