package conditionals;
import java.util.Scanner;

public class absolutevalue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int n = sc.nextInt();
         if(n<0){
             n=n*(-1);


        // if (n<0) {
            // System.out.println("absolute value of "+n+ "  is:"+-n);
       // } else {
            //System.out.println("absolute value of "+n+" is:"+n );*/
        }
        System.out.println("absolute value is:"+n);

    }
 }

