package DSA;

import java.util.Scanner;

public class countandsum {
    public static void main(String[] args) {
        System.out.println("enter a number");
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        //count no.
        int num = 0;

        while(n>0){
            //count the no.

            n/=10;
            num++;
            //sum the no.
           // num+=n%10;
           // n/=10;

        }
        System.out.println("number of digit " +n+ "="+num );
    }
}
