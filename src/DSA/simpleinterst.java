package DSA;
import java.util.Scanner;
public class simpleinterst {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the principal :");
        int principal=sc.nextInt();

        System.out.println("enter the rate :");
        int rate=sc.nextInt();

        System.out.println("enter the time:");
       int time=sc.nextInt();

        int si=principal*rate*time/100;
        System.out.println("simple interest is "+si);

    }

}
