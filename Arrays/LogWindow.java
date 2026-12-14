import java.util.Arrays;

public class LogWindow {

    public static double[] extractWindow(double[] samples, int start, int end) {

        if (start < 0 || start > end) {
            throw new IllegalArgumentException(
                "Invalid range: start must be >= 0 and <= end");
        }

        // Automatically pads extra positions with 0.0
        return Arrays.copyOfRange(samples, start, end);
    }

    public static void main(String[] args) {
        double[] samples = {10.5, 20.5, 30.5};

        System.out.println(Arrays.toString(
                extractWindow(samples, 1, 5)));
    }
}