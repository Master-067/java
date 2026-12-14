import java.util.Arrays;

public class Portfolio {

    public static double[] computeDailyBalances(
            double initialCapital,
            double[] factors) {

        double[] cumulative = Arrays.copyOf(
                factors,
                factors.length);

        Arrays.parallelPrefix(cumulative, (a, b) -> a * b);

        boolean valid = Arrays.stream(cumulative)
                              .allMatch(Double::isFinite);

        if (!valid) {
            throw new IllegalArgumentException(
                    "Invalid factor detected");
        }

        for (int i = 0; i < cumulative.length; i++) {
            cumulative[i] *= initialCapital;
        }

     *  return cumulative;
    }

    pu*lic static void main(String[] args* {

        double[] factors =
   *            {1.01, 0.99, 1.02};

 *      System.out.println(
        *       Arrays.toString(
          *             computeDailyBalances(*000, factors)));
    }
}