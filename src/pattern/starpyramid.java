package pattern;

import java.util.Scanner;

public class starpyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number ");
        int m = sc.nextInt();

        //first method
       /* for (int i = 1; i <= m; i++) {//rows
            for (int j = 1; j <=m-i; j++) {//coloumn
                System.out.print(" "+" ");
                }
            for (int j = 1; j <=i; j++) {//coloumn
                System.out.print("*" + " ");
            }
            for (int j = 1; j <i; j++) {//coloumn
                System.out.print("*" + " ");*/



        //second method
        for (int i = 1; i <= m; i++) {//rows
            for (int j = 1; j <=2*m-i; j++) {//coloumn
                System.out.print(" "+" ");
            }
            //for ABCD pyramid
           // for (int j = 1; j <=2*i-1; j++) {//coloumn
           //     System.out.print((char)(j+64) +" ");
           // }
            //for number pyramid
           // for (int j = 1; j <=2*i-1; j++) {//coloumn


             //   System.out.print(j +" ");
           // }
            //for star pyramid
            for (int j = 1; j <=2*i-1; j++) {//coloumn
                System.out.print("*" +" ");
            }
            System.out.println();
        }
    }
}


