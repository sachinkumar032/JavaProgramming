package Basics;
import java.util.Scanner;

public class squarethenumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number:");
        int num1=sc.nextInt();
        int num2=num1*num1;
        System.out.println("square of " +num1+ " is:"+num2);
    }
}
