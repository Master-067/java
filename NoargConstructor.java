import java.util.Scanner;
public class NoargConstructor {
    NoargConstructor(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x:");
        int x = sc.nextInt();
        System.out.print("enter n:");
        int n = sc.nextInt();

        int power = 1;
        for(int i = 1 ; i<=n ;i++){
            power*=x;
            System.out.println(power);
        sc.close();
        }
    }
    public static void main(String[] args){
        new NoargConstructor();
    }
}
