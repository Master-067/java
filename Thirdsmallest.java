import java.util.Scanner;

public class Thirdsmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];

        System.out.println("Enter 5 numbers:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int smallest = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        int third = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < smallest) {
                third = second;
                second = smallest;
                smallest = arr[i];
            } else if (arr[i] < second) {
                third = second;
                second = arr[i];
            } else if (arr[i] < third) {
                third = arr[i];
            }
        }

        System.out.println("3rd Smallest = " + third);

        sc.close();
    }
}

