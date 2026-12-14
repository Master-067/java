import java.util.Arrays;

public class PacketDiff {

    public static int firstDiffIndex(byte[] primary,
                                     byte[] replica) {

        int mismatch = Arrays.mismatch(primary, replica);

        return mismatch == -1 ? -1 : mismatch;
    }

    public static void main(String[] args) {

        byte[] a = {1, 2, 3, 4};
        byte[] b = {1, 2, 7, 4};

        System.out.println(firstDiffIndex(a, b));
    }
}