import java.util.Arrays;

public class EventQueue {

    public static Event[] growQueue(
            Event[] current,
            int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException(
                    "newCapacity must be >= current length");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] queue = {
                new Event("E1"),
                new Event("E2")
        };

        Event[] expanded =
                growQueue(queue, 5);

        System.out.println(expanded.length);
        System.out.println(expanded[0].name);
        System.out.println(expanded[3]);
    }
}