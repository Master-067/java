import java.util.*;

public class Leaderboard {

    public static String[] rankPlayers(String[] players, int[] scores) {

        if (players.length != scores.length) {
            throw new IllegalArgumentException("Length mismatch");
        }

        Integer[] indexes = new Integer[players.length];

        for (int i = 0; i < indexes.length; i++) {
            indexes[i] = i;
        }

        Arrays.sort(indexes, (a, b) -> {

            // Descending score
            if (scores[a] != scores[b]) {
                return Integer.compare(scores[b], scores[a]);
            }

            // Case-insensitive alphabetical order
            return players[a].compareToIgnoreCase(players[b]);
        });

        String[] ranked = new String[players.length];

        for (int i = 0; i < indexes.length; i++) {
            ranked[i] = players[indexes[i]];
        }

        return ranked;
    }

    public static void main(String[] args) {

        String[] players = {
                "zack",
                "Alice",
                "bob",
                "Charlie"
        };

        int[] scores = {
                100,
                200,
                200,
                100
        };

        System.out.println(
                Arrays.toString(rankPlayers(players, scores)));
    }
}