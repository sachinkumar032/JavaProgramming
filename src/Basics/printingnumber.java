package Basics;
import java.util.Scanner;
public class printingnumber {
    public static void main(String[] args) {
    //    System.out.println("4+3");//in " " comma no. were considered as text but without comma no. were directly gives the result.
      //  System.out.println(4+3);
        System.out.println("Eenter your subject marks");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Maths marks");
        float a = sc.nextFloat();
        System.out.println("Enter your Scince marks");
        float b = sc.nextFloat();
        System.out.println("Enter your SSt marks");
        float c = sc.nextFloat();
        System.out.println("Enter your Hindi marks");
        float d = sc.nextFloat();
        System.out.println("Enter your English marks");
        float e = sc.nextFloat();
        float sum = a+b+c+d+e;
        System.out.println("Your total marks is"+sum);
        float sus =sum/5;
        System.out.println("Your total Percentage is"+sus);


    }
}
