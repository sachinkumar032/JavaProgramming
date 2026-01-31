package DSA;
import java.util.Scanner;
public class conditionals {
    public static void main(String[] args) {
        System.out.println("enter the number");
        Scanner sc=new Scanner(System.in);
     int n=sc.nextInt();
        if(n%2==0){

            System.out.println("even no.");
        }
        else
        {
            System.out.println("odd no");
        }
    }

}
