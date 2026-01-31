
package loops;

import java.util.Scanner;

public class reverseno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int n = sc.nextInt();

        int r = 0;




        while (n != 0) {
            int ld = n % 10;
            r = r * 10;
            r += ld;
            n /= 10;
        }
        System.out.println("reverse no. is " + r);

    }




}






