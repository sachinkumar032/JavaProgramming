package codewithharry;
import java.util.Scanner ;
public class takinginput {
    public static void main(String[] args) {
        System.out.println( "taking input from the user ");
       // System.out.println("taking first value:");
     Scanner sc = new Scanner(System.in);//system.in mean read from the keyboard yani ki keyword se lo value
     /*   System.out.println("taking 1 no:");//new scanner mean mai ak nya class bnana chahta hu with the help of scanner
        int a= sc.nextInt();
        System.out.println("taking 2 no:");
        int b= sc.nextInt();
        int sum =a+b ;
        System.out.println("total no sum is :");
        System.out.println(sum);
   /*  this is for the print sum value in this code to write down
agar mujhe float wali value add krna hoga to mai aram se add kar skta hu with the help of new scanner
        like we just use to solve the equation and that shit just use float value in int term.

      */




      /*  Scanner sc = new Scanner(System.in);//system.in mean read from the keyboard yani ki keyword se lo value
        System.out.println("taking 1 no:");//new scanner mean mai ak nya class bnana chahta hu with the help of scanner
       float a= sc.nextFloat();//nextfloat is used for decimal value to find out
        System.out.println("taking 2 no:");
       float  b= sc.nextFloat();
        float sum =a+b ;
        System.out.println("total no sum is :");
        System.out.println(sum);
        */





        //*>*<* now for boolean term we just use "sc.hasnextint term
        boolean b1 = sc.hasNextInt();
        System.out.println(b1);



    }


}
