import java.util.Arrays;

public class WorkerPool {

    public static void initWorkerIds(String[] workerIds,
                                     String prefix) {

        if (workerIds == null || prefix == null) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }

        if (workerIds.length >= 10_000) {

            Arrays.parallelSetAll(
                    workerIds,
                    i -> String.format("%s-%03d", prefix, i));

        } else {

            Arrays.setAll(
                    workerIds,
                    i -> String.format("%s-%03d", prefix, i));
        }
    }

    public static void main(String[] args) {

        String[] workerIds = new String[5];

        initWorkerIds(workerIds, "worker");

        System.out.println(Arrays.toString(workerIds));
    }
}