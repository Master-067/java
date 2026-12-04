public class Billing {

    // Converts "199.99" -> 19999 paise
    public static long toPaise(String rupees) {
        String[] parts = rupees.split("\\.");

        long whole = Long.parseLong(parts[0]);
        long paise = 0;

        if (parts.length > 1) {
            String frac = parts[1];

            if (frac.length() == 1) {
                frac += "0";
            } else if (frac.length() > 2) {
                frac = frac.substring(0, 2);
            }

            paise = Long.parseLong(frac);
        }

        return whole * 100 + paise;
    }

    // Applies discount and rounds to nearest paisa
    public static long applyDiscount(long paise, int percent) {
        long numerator = paise * (100 - percent);

        // Round to nearest paisa
        return (numerator + 50) / 100;
    }

    // Adds GST and rounds to nearest paisa
    public static long addGst(long paise, int rate) {
        long numerator = paise * (100 + rate);

        // Round to nearest paisa
        return (numerator + 50) / 100;
    }

    // Converts paise to "Rs. 199.99"
    public static String format(long paise) {
        long rupees = paise / 100;
        long paisaPart = paise % 100;

        return String.format("Rs. %d.%02d", rupees, paisaPart);
    }

    public static void main(String[] args) {

        // Exact 0.1 + 0.2
        long a = toPaise("0.10");
        long b = toPaise("0.20");
        long sum = a + b;

        System.out.println("0.10 + 0.20 = " + format(sum));

        // Three items
        long item1 = toPaise("199.99");
        long item2 = toPaise("150.50");
        long item3 = toPaise("49.75");

        long subtotal = item1 + item2 + item3;
        System.out.println("Subtotal = " + format(subtotal));

        long afterDiscount = applyDiscount(subtotal, 12);
        System.out.println("After 12% Discount = "
                + format(afterDiscount));

        long finalAmount = addGst(afterDiscount, 18);
        System.out.println("After 18% GST = "
                + format(finalAmount));
    }
}