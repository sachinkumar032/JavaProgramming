package codewithharry;

import java.util.Scanner;

public class cbseboardresultcalculator {
    public static void main(String[] args) {
        System.out.println("taking a student no.");
        Scanner sc= new Scanner (System.in);
        System.out.println(" maths no:");
        float a= sc.nextFloat();
        System.out.println(" science no:");
        float b= sc.nextFloat();
        System.out.println(" english no:");
        float c= sc.nextFloat();
        System.out.println(" s.s.t no:");
        float d= sc.nextFloat();
        System.out.println(" hindi no:");
        float e= sc.nextFloat();
        float sum= (a+b+c+d+e)/5;
        System.out.println("total pecentage of student" );
        System.out.println(sum);
    }
}
