import java.util.Scanner;
public class Array {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        System.out.println("enter 5 numbers: ");

        //get input
        for(int i = 0 ; i < 5; i++){
            arr[i] = sc.nextInt();
        }
        
        // input --> 5 output ---> 5 inputs
        System.out.println("\nOUTPUT :");
        for(int i = 0 ; i < 5 ; i++){
            System.out.println(arr[i]);
        }

        // output ---> 5 inputs + other array elements 
        for(int i = 0 ; i < arr.length ; i++){
            System.out.println(arr[i]);
        }
        sc.close();
    }
    
}
