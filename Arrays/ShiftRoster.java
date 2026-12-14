import java.util.*;

public class ShiftRoster {

    public static List<String> resetShiftRoster(
            String[] roster,
            String defaultRole) {

        Arrays.fill(roster, defaultRole);

        return Arrays.asList(roster);
    }
    public static void main(String[] args) {

        String[] roster =
                {"A", "B", "C"};

        List<String> view =
                resetShiftRoster(
                        roster,
                        "OPEN");

        // update through list
        view.set(1, "NIGHT");

        System.out.println(roster[1]);

        try {
            view.add("EXTRA");
        } catch (UnsupportedOperationException e) {
            System.out.println(
                    "Structural modification not allowed");
        }
    }
}