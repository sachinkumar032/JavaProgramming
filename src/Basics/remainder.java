package Basics;
import java.util.Scanner;

public class remainder {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the dividend:");
        int num1=sc.nextInt();
        System.out.println("enter the divisor:");
        int num2=sc.nextInt();

        int num3=num1%num2;
        System.out.println(" The remainder when "+num1+" is divided by "+num2+" is "+num3);

    }
}
// modulus if a<b so answer is always a
//modulus if a%-b=a%b