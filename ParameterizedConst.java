import java.util.Scanner;
public class ParameterizedConst {
    ParameterizedConst(int x,int n){
        double sum = 1;
        int power = x;
        for(int i=1 ;i<=n;i++){
            sum += 1.0 / power;
            power*=x;
        }
        System.out.println(sum);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter x:");
        int x = sc.nextInt();
        System.out.print("enter n:");
        int n = sc.nextInt();
        new ParameterizedConst(x, n);
        sc.close();
    }

}
