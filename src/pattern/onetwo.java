package pattern;

import java.util.Scanner;

public class onetwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number ");
        int m = sc.nextInt();

        //int n = sc.nextInt();
        int a=1;
        for (int i = 1; i <= m; i++) {//rows
            for (int j = 1; j <= i; j++) {//coloumn
                System.out.print(a++  +" ");
                if(a<10) System.out.print(" ");
               //a++; we use this in the place of a++ in sout


            }
            System.out.println();
        }
    }
}
