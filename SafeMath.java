public class SafeMath {

    // Detect addition overflow
    public static long add(int a, int b) {
        long result = (long) a + b;

        if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
            throw new ArithmeticException(
                "Addition overflow: " + a + " + " + b + " = " + result
            );
        }

        return result;
    }

    // Detect multiplication overflow
    public static long multiply(int a, int b) {
        long result = (long) a * b;

        if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
            throw new ArithmeticException(
                "Multiplication overflow: " + a + " * " + b + " = " + result
            );
        }

        return result;
    }

    // Detect narrowing conversion loss
    public static byte toByte(int value) {
        if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE) {
            throw new ArithmeticException(
                "Byte truncation: " + value +
                " cannot be stored in a byte"
            );
        }

        return (byte) value;
    }

    public static void main(String[] args) {

        // Test 1
        try {
            System.out.println(add(Integer.MAX_VALUE, 1));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        // Test 2
        try {
            System.out.println(multiply(100000, 100000));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        // Test 3
        try {
            System.out.println(toByte(200));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}