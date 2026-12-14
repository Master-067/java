import java.util.Arrays;

public class HeaderComparator {

    public static int compareUnsignedHeaders(
            byte[] left,
            byte[] right) {

        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        assert compareUnsignedHeaders(
                new byte[]{(byte)200},
                new byte[]{50}) > 0;

        assert compareUnsignedHeaders(
                new byte[]{(byte)200},
                new byte[]{127}) > 0;

        assert compareUnsignedHeaders(
                new byte[]{50},
                new byte[]{(byte)200}) < 0;

        System.out.println("All assertions passed");
    }
}
