import java.util.Scanner;

public class Rankcuts {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] ranks = new int[n];
        for (int i = 0; i < n; i++) {
            ranks[i] = sc.nextInt();
        }
        int minRank = ranks[0];
        int count = 0;
        for (int i = 1; i < n; i++) {
            if (ranks[i] < minRank) {
                count++;
                minRank = ranks[i];
            }
        }
        System.out.println("OUTPUT :"+count);
        sc.close();
    }
}
