package conditionals;
import java.util.Scanner;

public class divisible5and3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter number");

        int n=sc.nextInt();

        if (n%5==0&&n%3==0){
            System.out.println(" this number is divisible by 3 & 5:");

        }
        else{
            System.out.println(n+" is not divisible by 3 & 5:");
        }
    }
}
