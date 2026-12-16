import java.util.Scanner;

public class Hike {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String hike = sc.next(); // read the path

        int seaLevel = 0;
        int valley = 0;

        for (int i = 0; i < n; i++) {
            if (hike.charAt(i) == 'U') {
                seaLevel++;

                // came up to sea level from a valley
                if (seaLevel == 0) {
                    valley++;
                }
            } else if (hike.charAt(i) == 'D') {
                seaLevel--;
            }
        }
        sc.close();
        System.out.println(valley);
    }
}