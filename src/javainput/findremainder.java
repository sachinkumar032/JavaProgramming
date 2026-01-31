package javainput;
import java.util.Scanner;
public class findremainder {
    public static void main(String[] args) {
        //take two integer input a, b : a>b ,and find the remainder when a is divided by b.
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number");
       long a=1;
        long b=1;
        long n=sc.nextInt();
        /*System.out.println( "stop series ");
        long stop =sc.nextInt();*/
        System.out.println(" fibonacci series is:");

        for (int i = 6; i <= n; i++) {

           // for (int j = 0; j <= stop; j++) {
                //if(i==stop){
                  //  break;
                //}
                System.out.print(a + " ");
                long temp = a + b;
                a = b;
                b= temp;
               // break;

            }



        System.out.println();


    }
}

